package com.example.data.local

import com.example.data.course.CourseCatalog
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

enum class SectionKind {
    VOCAB,
    GRAMMAR,
    HOEREN,
    SPRECHEN,
    LESEN,
    SCHREIBEN,
    TEST
}

class ProgressRepository(private val dao: DeutschDao) {
    val allUnitProgress: Flow<Map<String, UnitProgressEntity>> =
        dao.observeAllUnitProgress().map { list -> list.associateBy { it.unitId } }

    val userStats: Flow<UserStatsEntity> =
        dao.observeUserStats().map { it ?: UserStatsEntity() }

    val allReviewItems: Flow<List<ReviewItemEntity>> =
        dao.observeAllReviewItems()

    suspend fun ensureSeeded() {
        val existingStats = dao.getUserStats()
        if (existingStats == null) {
            dao.upsertUserStats(UserStatsEntity(todayDate = todayKey()))
        }
        val defaults = CourseCatalog.allUnits.map { unit ->
            UnitProgressEntity(
                unitId = unit.id,
                isUnlocked = unit.id == "A1_0" || unit.id == "A1_1" || unit.id == "A2_1"
            )
        }
        dao.insertAllUnitProgressIgnore(defaults)
    }

    suspend fun markLearnCompleted(unitId: String, xpReward: Int = 25) {
        val current = dao.getUnitProgress(unitId) ?: UnitProgressEntity(unitId = unitId, isUnlocked = true)
        val alreadyDone = current.learnDone
        dao.upsertUnitProgress(
            current.copy(
                learnDone = true,
                vocabDone = true,
                grammarDone = true,
                hoerenDone = true,
                lastStudiedAt = System.currentTimeMillis()
            )
        )
        awardXp(if (alreadyDone) 5 else xpReward)
    }

    suspend fun markPracticeCompleted(unitId: String, xpReward: Int = 35) {
        val current = dao.getUnitProgress(unitId) ?: UnitProgressEntity(unitId = unitId, isUnlocked = true)
        val alreadyDone = current.practiceDone
        dao.upsertUnitProgress(
            current.copy(
                learnDone = true,
                practiceDone = true,
                sprechenDone = true,
                lastStudiedAt = System.currentTimeMillis()
            )
        )
        awardXp(if (alreadyDone) 8 else xpReward)
    }

    suspend fun markSectionCompleted(unitId: String, section: SectionKind, xpReward: Int = 20) {
        val current = dao.getUnitProgress(unitId) ?: UnitProgressEntity(
            unitId = unitId,
            isUnlocked = true
        )
        val alreadyDone = when (section) {
            SectionKind.VOCAB -> current.vocabDone
            SectionKind.GRAMMAR -> current.grammarDone
            SectionKind.HOEREN -> current.hoerenDone
            SectionKind.SPRECHEN -> current.sprechenDone
            SectionKind.LESEN -> current.lesenDone
            SectionKind.SCHREIBEN -> current.schreibenDone
            SectionKind.TEST -> current.testDone
        }
        val updated = when (section) {
            SectionKind.VOCAB -> current.copy(vocabDone = true)
            SectionKind.GRAMMAR -> current.copy(grammarDone = true)
            SectionKind.HOEREN -> current.copy(hoerenDone = true)
            SectionKind.SPRECHEN -> current.copy(sprechenDone = true)
            SectionKind.LESEN -> current.copy(lesenDone = true)
            SectionKind.SCHREIBEN -> current.copy(schreibenDone = true)
            SectionKind.TEST -> current.copy(testDone = true)
        }.copy(lastStudiedAt = System.currentTimeMillis())

        dao.upsertUnitProgress(updated)
        awardXp(if (alreadyDone) maxOf(5, xpReward / 4) else xpReward)
    }

    suspend fun recordChapterTestOutcome(
        unitId: String,
        scorePercent: Int,
        weakTags: List<String>
    ): Boolean {
        val current = dao.getUnitProgress(unitId) ?: UnitProgressEntity(
            unitId = unitId,
            isUnlocked = true
        )
        val newBest = maxOf(current.bestTestScore, scorePercent)
        val passed = scorePercent >= 70
        val updated = current.copy(
            bestTestScore = newBest,
            learnDone = true,
            practiceDone = true,
            lesenDone = passed || current.lesenDone,
            schreibenDone = passed || current.schreibenDone,
            testDone = passed || current.testDone,
            lastWeakTagsCsv = if (passed) "" else weakTags.distinct().joinToString(","),
            testAttemptCount = current.testAttemptCount + 1,
            lastStudiedAt = System.currentTimeMillis()
        )
        dao.upsertUnitProgress(updated)

        awardXp(if (passed) 75 else 20)

        var unlockedNext = false
        if (passed) {
            val nextUnitId = CourseCatalog.nextUnitIdAfter(unitId)
            if (nextUnitId != null) {
                val nextProgress = dao.getUnitProgress(nextUnitId)
                    ?: UnitProgressEntity(unitId = nextUnitId, isUnlocked = false)
                if (!nextProgress.isUnlocked) {
                    dao.upsertUnitProgress(nextProgress.copy(isUnlocked = true))
                    unlockedNext = true
                }
            }
        }
        return unlockedNext
    }

    suspend fun recordUnitTestResult(unitId: String, scorePercent: Int): Boolean {
        return recordChapterTestOutcome(unitId, scorePercent, emptyList())
    }

    suspend fun recordWrongAnswer(
        itemKey: String,
        unitId: String,
        category: String,
        prompt: String,
        hintRomanUrdu: String,
        correctAnswer: String,
        userAnswer: String,
        explanationRomanUrdu: String
    ) {
        val now = System.currentTimeMillis()
        val existing = dao.getReviewItem(itemKey)
        val updated = ReviewItemEntity(
            itemKey = itemKey,
            unitId = unitId,
            category = category,
            prompt = prompt,
            hintRomanUrdu = hintRomanUrdu,
            correctAnswer = correctAnswer,
            userLastWrongAnswer = userAnswer,
            explanationRomanUrdu = explanationRomanUrdu,
            box = 1,
            wrongCount = (existing?.wrongCount ?: 0) + 1,
            nextReviewAt = now,
            lastAttemptAt = now
        )
        dao.upsertReviewItem(updated)
    }

    suspend fun gradeReviewItem(itemKey: String, remembered: Boolean) {
        val existing = dao.getReviewItem(itemKey) ?: return
        val now = System.currentTimeMillis()
        if (remembered) {
            val nextBox = existing.box + 1
            if (nextBox >= 4) {
                dao.deleteReviewItem(itemKey)
                awardXp(15)
            } else {
                val intervalMs = when (nextBox) {
                    2 -> 1000L * 60L * 60L * 12L
                    else -> 1000L * 60L * 60L * 24L * 3L
                }
                dao.upsertReviewItem(
                    existing.copy(
                        box = nextBox,
                        nextReviewAt = now + intervalMs,
                        lastAttemptAt = now
                    )
                )
                awardXp(10)
            }
        } else {
            dao.upsertReviewItem(
                existing.copy(
                    box = 1,
                    wrongCount = existing.wrongCount + 1,
                    nextReviewAt = now + 1000L * 60L * 2L,
                    lastAttemptAt = now
                )
            )
            awardXp(3)
        }
    }

    suspend fun setDarkModeSetting(mode: String) {
        val current = dao.getUserStats() ?: UserStatsEntity(todayDate = todayKey())
        dao.upsertUserStats(current.copy(darkModeSetting = mode))
    }

    suspend fun setDailyGoalXp(goal: Int) {
        val current = dao.getUserStats() ?: UserStatsEntity(todayDate = todayKey())
        dao.upsertUserStats(current.copy(dailyGoalXp = goal))
    }

    suspend fun awardBonusXp(amount: Int) {
        if (amount > 0) awardXp(amount)
    }

    suspend fun protectStreakWithFreeze() {
        val current = dao.getUserStats() ?: UserStatsEntity(todayDate = todayKey())
        val today = todayKey()
        val yesterday = yesterdayKey()
        // Setting lastActiveDate to yesterday bridges a missed day so the next XP award continues the streak.
        if (current.lastActiveDate != today && current.lastActiveDate != yesterday && current.currentStreak > 0) {
            dao.upsertUserStats(current.copy(lastActiveDate = yesterday))
        }
    }

    private suspend fun awardXp(amount: Int) {
        val today = todayKey()
        val yesterday = yesterdayKey()
        val current = dao.getUserStats() ?: UserStatsEntity(todayDate = today)

        val newStreak = when (current.lastActiveDate) {
            today -> maxOf(1, current.currentStreak)
            yesterday -> current.currentStreak + 1
            else -> 1
        }
        val newTodayXp = if (current.todayDate == today) current.todayXp + amount else amount

        dao.upsertUserStats(
            current.copy(
                totalXp = current.totalXp + amount,
                currentStreak = newStreak,
                longestStreak = maxOf(current.longestStreak, newStreak),
                lastActiveDate = today,
                todayDate = today,
                todayXp = newTodayXp
            )
        )
    }

    private fun todayKey(): String {
        val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.US)
        return sdf.format(Date())
    }

    private fun yesterdayKey(): String {
        val cal = Calendar.getInstance()
        cal.add(Calendar.DAY_OF_YEAR, -1)
        val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.US)
        return sdf.format(cal.time)
    }
}
