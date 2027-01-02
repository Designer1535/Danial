package com.example.data.local

import android.content.Context
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

data class ExtrasState(
    val freezesAvailable: Int = 2,
    val lastFreezeUsedDate: String = "",
    val lastBonusStreakMilestone: Int = 0,
    val reminderEnabled: Boolean = false,
    val reminderHour: Int = 20,
    val reminderMinute: Int = 0,
    val aiTurnsCompleted: Int = 0
)

data class AchievementBadge(
    val id: String,
    val title: String,
    val description: String,
    val progressLabel: String,
    val unlocked: Boolean
)

class ExtrasPreferencesStore(context: Context) {
    private val prefs = context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    private val _state = MutableStateFlow(load())
    val state: StateFlow<ExtrasState> = _state.asStateFlow()

    private fun load(): ExtrasState = ExtrasState(
        freezesAvailable = prefs.getInt(KEY_FREEZES, 2).coerceIn(0, MAX_FREEZES),
        lastFreezeUsedDate = prefs.getString(KEY_LAST_FREEZE_DATE, "").orEmpty(),
        lastBonusStreakMilestone = prefs.getInt(KEY_LAST_BONUS_MILESTONE, 0),
        reminderEnabled = prefs.getBoolean(KEY_REMINDER_ENABLED, false),
        reminderHour = prefs.getInt(KEY_REMINDER_HOUR, 20).coerceIn(0, 23),
        reminderMinute = prefs.getInt(KEY_REMINDER_MINUTE, 0).coerceIn(0, 59),
        aiTurnsCompleted = prefs.getInt(KEY_AI_TURNS, 0).coerceAtLeast(0)
    )

    private fun save(next: ExtrasState) {
        _state.value = next
        prefs.edit()
            .putInt(KEY_FREEZES, next.freezesAvailable.coerceIn(0, MAX_FREEZES))
            .putString(KEY_LAST_FREEZE_DATE, next.lastFreezeUsedDate)
            .putInt(KEY_LAST_BONUS_MILESTONE, next.lastBonusStreakMilestone)
            .putBoolean(KEY_REMINDER_ENABLED, next.reminderEnabled)
            .putInt(KEY_REMINDER_HOUR, next.reminderHour.coerceIn(0, 23))
            .putInt(KEY_REMINDER_MINUTE, next.reminderMinute.coerceIn(0, 59))
            .putInt(KEY_AI_TURNS, next.aiTurnsCompleted.coerceAtLeast(0))
            .apply()
    }

    fun consumeFreezeForToday(today: String = todayDateKey()): Boolean {
        val current = _state.value
        if (current.freezesAvailable <= 0) return false
        if (current.lastFreezeUsedDate == today) return false
        save(
            current.copy(
                freezesAvailable = current.freezesAvailable - 1,
                lastFreezeUsedDate = today
            )
        )
        return true
    }

    fun grantBonusFreezeIfEligible(currentStreak: Int): Boolean {
        if (currentStreak < 7) return false
        val milestone = (currentStreak / 7) * 7
        val current = _state.value
        if (milestone <= current.lastBonusStreakMilestone) return false
        val updatedCount = (current.freezesAvailable + 1).coerceAtMost(MAX_FREEZES)
        save(
            current.copy(
                freezesAvailable = updatedCount,
                lastBonusStreakMilestone = milestone
            )
        )
        return updatedCount > current.freezesAvailable
    }

    fun setReminder(enabled: Boolean, hour: Int, minute: Int) {
        save(
            _state.value.copy(
                reminderEnabled = enabled,
                reminderHour = hour.coerceIn(0, 23),
                reminderMinute = minute.coerceIn(0, 59)
            )
        )
    }

    fun incrementAiTurns() {
        val current = _state.value
        save(current.copy(aiTurnsCompleted = current.aiTurnsCompleted + 1))
    }

    fun toJson(): JSONObject = _state.value.let { s ->
        JSONObject().apply {
            put("freezesAvailable", s.freezesAvailable)
            put("lastFreezeUsedDate", s.lastFreezeUsedDate)
            put("lastBonusStreakMilestone", s.lastBonusStreakMilestone)
            put("reminderEnabled", s.reminderEnabled)
            put("reminderHour", s.reminderHour)
            put("reminderMinute", s.reminderMinute)
            put("aiTurnsCompleted", s.aiTurnsCompleted)
        }
    }

    fun restoreFromJson(obj: JSONObject) {
        val current = _state.value
        save(
            ExtrasState(
                freezesAvailable = obj.optInt("freezesAvailable", current.freezesAvailable).coerceIn(0, MAX_FREEZES),
                lastFreezeUsedDate = obj.optString("lastFreezeUsedDate", current.lastFreezeUsedDate),
                lastBonusStreakMilestone = obj.optInt("lastBonusStreakMilestone", current.lastBonusStreakMilestone),
                reminderEnabled = obj.optBoolean("reminderEnabled", current.reminderEnabled),
                reminderHour = obj.optInt("reminderHour", current.reminderHour).coerceIn(0, 23),
                reminderMinute = obj.optInt("reminderMinute", current.reminderMinute).coerceIn(0, 59),
                aiTurnsCompleted = obj.optInt("aiTurnsCompleted", current.aiTurnsCompleted).coerceAtLeast(0)
            )
        )
    }

    companion object {
        const val MAX_FREEZES = 3
        private const val PREFS_NAME = "deutsch_danial_extras"
        private const val KEY_FREEZES = "freezes_available"
        private const val KEY_LAST_FREEZE_DATE = "last_freeze_used_date"
        private const val KEY_LAST_BONUS_MILESTONE = "last_bonus_streak_milestone"
        private const val KEY_REMINDER_ENABLED = "reminder_enabled"
        private const val KEY_REMINDER_HOUR = "reminder_hour"
        private const val KEY_REMINDER_MINUTE = "reminder_minute"
        private const val KEY_AI_TURNS = "ai_turns_completed"

        fun todayDateKey(): String = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())

        fun yesterdayDateKey(): String {
            val cal = Calendar.getInstance()
            cal.add(Calendar.DAY_OF_YEAR, -1)
            return SimpleDateFormat("yyyy-MM-dd", Locale.US).format(cal.time)
        }

        fun formatTime(hour: Int, minute: Int): String =
            String.format(Locale.US, "%02d:%02d", hour.coerceIn(0, 23), minute.coerceIn(0, 59))

        fun computeBadges(
            stats: UserStatsEntity,
            passedUnits: Int,
            passedA2Mocks: Int,
            passedB1Mocks: Int,
            aiTurnsCompleted: Int
        ): List<AchievementBadge> = listOf(
            AchievementBadge(
                id = "first_steps",
                title = "First Steps",
                description = "Earn your first 50 XP",
                progressLabel = "${stats.totalXp.coerceAtMost(50)}/50 XP",
                unlocked = stats.totalXp >= 50
            ),
            AchievementBadge(
                id = "streak_3",
                title = "Streak Starter",
                description = "Reach a 3-day study streak",
                progressLabel = "${stats.longestStreak.coerceAtMost(3)}/3 days",
                unlocked = stats.longestStreak >= 3
            ),
            AchievementBadge(
                id = "streak_7",
                title = "Week Warrior",
                description = "Reach a 7-day study streak",
                progressLabel = "${stats.longestStreak.coerceAtMost(7)}/7 days",
                unlocked = stats.longestStreak >= 7
            ),
            AchievementBadge(
                id = "xp_500",
                title = "XP Climber",
                description = "Collect 500 total XP",
                progressLabel = "${stats.totalXp.coerceAtMost(500)}/500 XP",
                unlocked = stats.totalXp >= 500
            ),
            AchievementBadge(
                id = "exam_ready",
                title = "Exam Ready",
                description = "Pass 1 Goethe mock exam",
                progressLabel = "${(passedA2Mocks + passedB1Mocks).coerceAtMost(1)}/1 passed",
                unlocked = (passedA2Mocks + passedB1Mocks) >= 1
            ),
            AchievementBadge(
                id = "b1_unlocker",
                title = "B1 Unlocker",
                description = "Pass 3 A2 mock exams",
                progressLabel = "${passedA2Mocks.coerceAtMost(3)}/3 A2 mocks",
                unlocked = passedA2Mocks >= 3
            ),
            AchievementBadge(
                id = "b2_unlocker",
                title = "B2 Unlocker",
                description = "Pass 3 B1 mock exams",
                progressLabel = "${passedB1Mocks.coerceAtMost(3)}/3 B1 mocks",
                unlocked = passedB1Mocks >= 3
            ),
            AchievementBadge(
                id = "course_champion",
                title = "Unit Finisher",
                description = "Pass 5 course chapters (70%+)",
                progressLabel = "${passedUnits.coerceAtMost(5)}/5 units",
                unlocked = passedUnits >= 5
            ),
            AchievementBadge(
                id = "ai_speaker",
                title = "AI Chatterbox",
                description = "Complete 5 AI German replies",
                progressLabel = "${aiTurnsCompleted.coerceAtMost(5)}/5 replies",
                unlocked = aiTurnsCompleted >= 5
            ),
            AchievementBadge(
                id = "daily_goal_hero",
                title = "Goal Crusher",
                description = "Hit today's XP goal",
                progressLabel = "${stats.todayXp.coerceAtMost(stats.dailyGoalXp)}/${stats.dailyGoalXp} XP",
                unlocked = stats.todayXp >= stats.dailyGoalXp
            ),
            AchievementBadge(
                id = "streak_14",
                title = "Streak Master",
                description = "Reach a 14-day study streak",
                progressLabel = "${stats.longestStreak.coerceAtMost(14)}/14 days",
                unlocked = stats.longestStreak >= 14
            ),
            AchievementBadge(
                id = "xp_1000",
                title = "Falco Legend",
                description = "Collect 1,000 total XP",
                progressLabel = "${stats.totalXp.coerceAtMost(1000)}/1000 XP",
                unlocked = stats.totalXp >= 1000
            )
        )
    }
}
