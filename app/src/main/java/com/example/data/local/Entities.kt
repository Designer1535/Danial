package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "unit_progress")
data class UnitProgressEntity(
    @PrimaryKey val unitId: String,
    val bestTestScore: Int = 0,
    val isUnlocked: Boolean = false,
    val vocabDone: Boolean = false,
    val grammarDone: Boolean = false,
    val hoerenDone: Boolean = false,
    val sprechenDone: Boolean = false,
    val lesenDone: Boolean = false,
    val schreibenDone: Boolean = false,
    val testDone: Boolean = false,
    val learnDone: Boolean = false,
    val practiceDone: Boolean = false,
    val lastWeakTagsCsv: String = "",
    val testAttemptCount: Int = 0,
    val lastStudiedAt: Long = 0L
) {
    val completedStages: Int
        get() = listOf(learnDone, practiceDone, isPassed).count { it }

    val stageCompletionFraction: Float
        get() = completedStages / 3f

    val completedSections: Int
        get() = listOf(
            vocabDone,
            grammarDone,
            hoerenDone,
            sprechenDone,
            lesenDone,
            schreibenDone,
            testDone
        ).count { it }

    val completionFraction: Float
        get() = if (learnDone || practiceDone || testAttemptCount > 0) {
            stageCompletionFraction
        } else {
            completedSections / 7f
        }

    val isPassed: Boolean
        get() = bestTestScore >= 70
}

@Entity(tableName = "review_items")
data class ReviewItemEntity(
    @PrimaryKey val itemKey: String,
    val unitId: String,
    val category: String,
    val prompt: String,
    val hintRomanUrdu: String,
    val correctAnswer: String,
    val userLastWrongAnswer: String,
    val explanationRomanUrdu: String,
    val box: Int = 1,
    val wrongCount: Int = 1,
    val nextReviewAt: Long = 0L,
    val lastAttemptAt: Long = 0L
)

@Entity(tableName = "user_stats")
data class UserStatsEntity(
    @PrimaryKey val id: Int = 1,
    val totalXp: Int = 0,
    val currentStreak: Int = 0,
    val longestStreak: Int = 0,
    val lastActiveDate: String = "",
    val todayDate: String = "",
    val todayXp: Int = 0,
    val dailyGoalXp: Int = 50,
    val darkModeSetting: String = "SYSTEM" // SYSTEM, LIGHT, DARK
)
