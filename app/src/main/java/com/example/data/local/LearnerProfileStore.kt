package com.example.data.local

import android.content.Context
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import org.json.JSONArray
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.UUID

data class LearnerProfile(
    val id: String,
    val name: String,
    val email: String = "",
    val startingLevel: String = "A1", // "A1", "A2", "B1"
    val placementScorePercent: Int? = null,
    val dailyAiDate: String = "",
    val dailyAiUsed: Int = 0,
    val createdAt: Long = System.currentTimeMillis()
)

data class LearnerState(
    val onboardingCompleted: Boolean = false,
    val activeProfileId: String = "",
    val profiles: List<LearnerProfile> = emptyList(),
    val dailyAiLimit: Int = LearnerProfileStore.DEFAULT_DAILY_AI_LIMIT
) {
    val activeProfile: LearnerProfile
        get() = profiles.firstOrNull { it.id == activeProfileId }
            ?: profiles.firstOrNull()
            ?: LearnerProfile(id = "default", name = "Learner", startingLevel = "A1")

    val remainingAiToday: Int
        get() {
            val today = LearnerProfileStore.todayKey()
            val used = if (activeProfile.dailyAiDate == today) activeProfile.dailyAiUsed else 0
            return (dailyAiLimit - used).coerceAtLeast(0)
        }

    val usedAiToday: Int
        get() {
            val today = LearnerProfileStore.todayKey()
            return if (activeProfile.dailyAiDate == today) activeProfile.dailyAiUsed else 0
        }
}

class LearnerProfileStore(context: Context) {
    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    private val _state = MutableStateFlow(loadState())
    val state: StateFlow<LearnerState> = _state.asStateFlow()

    private fun loadState(): LearnerState {
        val completed = prefs.getBoolean(KEY_ONBOARDING_DONE, false)
        val activeId = prefs.getString(KEY_ACTIVE_ID, "").orEmpty()
        val rawProfiles = prefs.getString(KEY_PROFILES_JSON, "").orEmpty()
        val profiles = parseProfiles(rawProfiles)
        val resolvedActiveId = when {
            profiles.any { it.id == activeId } -> activeId
            profiles.isNotEmpty() -> profiles.first().id
            else -> ""
        }
        return LearnerState(
            onboardingCompleted = completed && profiles.isNotEmpty(),
            activeProfileId = resolvedActiveId,
            profiles = profiles,
            dailyAiLimit = DEFAULT_DAILY_AI_LIMIT
        )
    }

    private fun parseProfiles(raw: String): List<LearnerProfile> {
        if (raw.isBlank()) return emptyList()
        return runCatching {
            val arr = JSONArray(raw)
            buildList {
                for (i in 0 until arr.length()) {
                    val obj = arr.getJSONObject(i)
                    val score = if (obj.has("placementScore") && !obj.isNull("placementScore")) {
                        obj.getInt("placementScore")
                    } else null
                    add(
                        LearnerProfile(
                            id = obj.optString("id", UUID.randomUUID().toString()),
                            name = obj.optString("name", "Learner").ifBlank { "Learner" },
                            email = obj.optString("email", ""),
                            startingLevel = obj.optString("startingLevel", "A1").uppercase(Locale.US)
                                .takeIf { it in setOf("A1", "A2", "B1") } ?: "A1",
                            placementScorePercent = score,
                            dailyAiDate = obj.optString("dailyAiDate", ""),
                            dailyAiUsed = obj.optInt("dailyAiUsed", 0).coerceAtLeast(0),
                            createdAt = obj.optLong("createdAt", System.currentTimeMillis())
                        )
                    )
                }
            }
        }.getOrDefault(emptyList())
    }

    private fun persist(newState: LearnerState) {
        val arr = JSONArray()
        newState.profiles.forEach { p ->
            val obj = JSONObject().apply {
                put("id", p.id)
                put("name", p.name)
                if (p.email.isNotBlank()) put("email", p.email)
                put("startingLevel", p.startingLevel)
                if (p.placementScorePercent != null) put("placementScore", p.placementScorePercent)
                put("dailyAiDate", p.dailyAiDate)
                put("dailyAiUsed", p.dailyAiUsed)
                put("createdAt", p.createdAt)
            }
            arr.put(obj)
        }
        prefs.edit()
            .putBoolean(KEY_ONBOARDING_DONE, newState.onboardingCompleted)
            .putString(KEY_ACTIVE_ID, newState.activeProfileId)
            .putString(KEY_PROFILES_JSON, arr.toString())
            .apply()
        _state.value = newState
    }

    fun completeOnboarding(name: String, startingLevel: String, placementScorePercent: Int? = null) {
        val cleanName = name.trim().ifBlank { "Learner" }.take(30)
        val cleanLevel = startingLevel.uppercase(Locale.US).takeIf { it in setOf("A1", "A2", "B1") } ?: "A1"
        val profile = LearnerProfile(
            id = "learner_${UUID.randomUUID().toString().take(8)}",
            name = cleanName,
            startingLevel = cleanLevel,
            placementScorePercent = placementScorePercent
        )
        val current = _state.value
        val updatedList = current.profiles + profile
        persist(
            current.copy(
                onboardingCompleted = true,
                activeProfileId = profile.id,
                profiles = updatedList
            )
        )
    }

    fun updateActiveName(newName: String) {
        val clean = newName.trim().ifBlank { return }.take(30)
        val current = _state.value
        val updated = current.profiles.map { p ->
            if (p.id == current.activeProfileId) p.copy(name = clean) else p
        }
        persist(current.copy(profiles = updated))
    }

    fun updateStartingLevel(level: String) {
        val cleanLevel = level.uppercase(Locale.US).takeIf { it in setOf("A1", "A2", "B1") } ?: return
        val current = _state.value
        val updated = current.profiles.map { p ->
            if (p.id == current.activeProfileId) p.copy(startingLevel = cleanLevel) else p
        }
        persist(current.copy(profiles = updated))
    }

    fun switchProfile(profileId: String) {
        val current = _state.value
        if (current.profiles.none { it.id == profileId }) return
        persist(current.copy(activeProfileId = profileId))
    }

    fun addLearnerProfile(name: String, startingLevel: String, email: String = "") {
        val cleanName = name.trim().ifBlank { "Learner" }.take(30)
        val cleanEmail = email.trim().lowercase(Locale.US).take(64)
        val cleanLevel = startingLevel.uppercase(Locale.US).takeIf { it in setOf("A1", "A2", "B1") } ?: "A1"
        val profile = LearnerProfile(
            id = "learner_${UUID.randomUUID().toString().take(8)}",
            name = cleanName,
            email = cleanEmail,
            startingLevel = cleanLevel
        )
        val current = _state.value
        persist(
            current.copy(
                onboardingCompleted = true,
                activeProfileId = profile.id,
                profiles = current.profiles + profile
            )
        )
    }

    /**
     * Local-only sign-in by email label (case-insensitive) when cloud auth is unavailable.
     * Returns true if an existing local profile matched and became active.
     */
    fun signInLocalByEmail(email: String): Boolean {
        val clean = email.trim().lowercase(Locale.US)
        if (clean.isBlank()) return false
        val current = _state.value
        val match = current.profiles.firstOrNull { it.email.equals(clean, ignoreCase = true) }
            ?: return false
        persist(current.copy(activeProfileId = match.id))
        return true
    }

    fun updateActiveEmail(email: String) {
        val clean = email.trim().lowercase(Locale.US).take(64)
        val current = _state.value
        val updated = current.profiles.map { p ->
            if (p.id == current.activeProfileId) p.copy(email = clean) else p
        }
        persist(current.copy(profiles = updated))
    }

    fun canUseAiToday(): Boolean = _state.value.remainingAiToday > 0

    fun recordAiTurnUsed(): Boolean {
        val current = _state.value
        val today = todayKey()
        val active = current.activeProfile
        val currentUsed = if (active.dailyAiDate == today) active.dailyAiUsed else 0
        if (currentUsed >= current.dailyAiLimit) return false
        val updatedProfiles = if (current.profiles.isEmpty()) {
            listOf(active.copy(dailyAiDate = today, dailyAiUsed = currentUsed + 1))
        } else {
            current.profiles.map { p ->
                if (p.id == current.activeProfileId) {
                    p.copy(dailyAiDate = today, dailyAiUsed = currentUsed + 1)
                } else p
            }
        }
        persist(
            current.copy(
                activeProfileId = if (current.profiles.isEmpty()) active.id else current.activeProfileId,
                profiles = updatedProfiles
            )
        )
        return true
    }

    companion object {
        private const val PREFS_NAME = "falcon_deutsch_learners"
        private const val KEY_ONBOARDING_DONE = "onboarding_completed"
        private const val KEY_ACTIVE_ID = "active_profile_id"
        private const val KEY_PROFILES_JSON = "profiles_json"
        const val DEFAULT_DAILY_AI_LIMIT = 20

        fun todayKey(): String {
            return SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())
        }
    }
}
