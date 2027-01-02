package com.example.data.local

import android.content.Context
import kotlinx.coroutines.flow.first
import org.json.JSONArray
import org.json.JSONObject

data class BackupRestoreSummary(
    val unitsRestored: Int,
    val reviewsRestored: Int,
    val mockExamsRestored: Int
)

object ProgressBackupHelper {
    private const val BACKUP_VERSION = 1

    suspend fun buildBackupJson(
        context: Context,
        mockExamStore: MockExamProgressStore,
        extrasStore: ExtrasPreferencesStore
    ): String {
        val dao = AppDatabase.getInstance(context.applicationContext).deutschDao()
        val stats = dao.getUserStats() ?: UserStatsEntity()
        val units = dao.observeAllUnitProgress().first()
        val reviews = dao.observeAllReviewItems().first()
        val mocks = mockExamStore.records.value

        val root = JSONObject().apply {
            put("app", "FalconDeutsch")
            put("version", BACKUP_VERSION)
            put("exportedAt", System.currentTimeMillis())

            put("stats", JSONObject().apply {
                put("totalXp", stats.totalXp)
                put("currentStreak", stats.currentStreak)
                put("longestStreak", stats.longestStreak)
                put("lastActiveDate", stats.lastActiveDate)
                put("todayDate", stats.todayDate)
                put("todayXp", stats.todayXp)
                put("dailyGoalXp", stats.dailyGoalXp)
                put("darkModeSetting", stats.darkModeSetting)
            })

            put("units", JSONArray().apply {
                units.forEach { u ->
                    put(JSONObject().apply {
                        put("unitId", u.unitId)
                        put("bestTestScore", u.bestTestScore)
                        put("isUnlocked", u.isUnlocked)
                        put("vocabDone", u.vocabDone)
                        put("grammarDone", u.grammarDone)
                        put("hoerenDone", u.hoerenDone)
                        put("sprechenDone", u.sprechenDone)
                        put("lesenDone", u.lesenDone)
                        put("schreibenDone", u.schreibenDone)
                        put("testDone", u.testDone)
                        put("learnDone", u.learnDone)
                        put("practiceDone", u.practiceDone)
                        put("lastWeakTagsCsv", u.lastWeakTagsCsv)
                        put("testAttemptCount", u.testAttemptCount)
                        put("lastStudiedAt", u.lastStudiedAt)
                    })
                }
            })

            put("reviewItems", JSONArray().apply {
                reviews.forEach { r ->
                    put(JSONObject().apply {
                        put("itemKey", r.itemKey)
                        put("unitId", r.unitId)
                        put("category", r.category)
                        put("prompt", r.prompt)
                        put("hintRomanUrdu", r.hintRomanUrdu)
                        put("correctAnswer", r.correctAnswer)
                        put("userLastWrongAnswer", r.userLastWrongAnswer)
                        put("explanationRomanUrdu", r.explanationRomanUrdu)
                        put("box", r.box)
                        put("wrongCount", r.wrongCount)
                        put("nextReviewAt", r.nextReviewAt)
                        put("lastAttemptAt", r.lastAttemptAt)
                    })
                }
            })

            put("mockExams", JSONObject().apply {
                mocks.forEach { (id, rec) ->
                    put(id, JSONObject().apply {
                        put("bestOverall", rec.bestOverallPct)
                        put("bestL", rec.bestListeningPct)
                        put("bestR", rec.bestReadingPct)
                        put("bestW", rec.bestWritingPct)
                        put("bestS", rec.bestSpeakingPct)
                        put("passed", rec.passed)
                        put("attempts", rec.attempts)
                        put("lastTakenAt", rec.lastTakenAt)
                    })
                }
            })

            put("extras", extrasStore.toJson())
        }
        return root.toString(2)
    }

    suspend fun restoreFromBackupJson(
        context: Context,
        rawJson: String,
        mockExamStore: MockExamProgressStore,
        extrasStore: ExtrasPreferencesStore
    ): Result<BackupRestoreSummary> = runCatching {
        val root = JSONObject(rawJson)
        val appTag = root.optString("app", "")
        require(appTag == "FalconDeutsch" || appTag == "DeutschDanial" || root.has("stats")) {
            "This file is not a valid Falcon Deutsch backup."
        }

        val dao = AppDatabase.getInstance(context.applicationContext).deutschDao()

        root.optJSONObject("stats")?.let { s ->
            dao.upsertUserStats(
                UserStatsEntity(
                    id = 1,
                    totalXp = s.optInt("totalXp", 0).coerceAtLeast(0),
                    currentStreak = s.optInt("currentStreak", 0).coerceAtLeast(0),
                    longestStreak = s.optInt("longestStreak", 0).coerceAtLeast(0),
                    lastActiveDate = s.optString("lastActiveDate", ""),
                    todayDate = s.optString("todayDate", ""),
                    todayXp = s.optInt("todayXp", 0).coerceAtLeast(0),
                    dailyGoalXp = s.optInt("dailyGoalXp", 50).coerceIn(10, 500),
                    darkModeSetting = s.optString("darkModeSetting", "SYSTEM")
                        .takeIf { it in setOf("SYSTEM", "LIGHT", "DARK") } ?: "SYSTEM"
                )
            )
        }

        var unitsCount = 0
        root.optJSONArray("units")?.let { arr ->
            for (i in 0 until arr.length()) {
                val obj = arr.optJSONObject(i) ?: continue
                val unitId = obj.optString("unitId", "")
                if (unitId.isBlank()) continue
                dao.upsertUnitProgress(
                    UnitProgressEntity(
                        unitId = unitId,
                        bestTestScore = obj.optInt("bestTestScore", 0).coerceIn(0, 100),
                        isUnlocked = obj.optBoolean("isUnlocked", false),
                        vocabDone = obj.optBoolean("vocabDone", false),
                        grammarDone = obj.optBoolean("grammarDone", false),
                        hoerenDone = obj.optBoolean("hoerenDone", false),
                        sprechenDone = obj.optBoolean("sprechenDone", false),
                        lesenDone = obj.optBoolean("lesenDone", false),
                        schreibenDone = obj.optBoolean("schreibenDone", false),
                        testDone = obj.optBoolean("testDone", false),
                        learnDone = obj.optBoolean("learnDone", false),
                        practiceDone = obj.optBoolean("practiceDone", false),
                        lastWeakTagsCsv = obj.optString("lastWeakTagsCsv", ""),
                        testAttemptCount = obj.optInt("testAttemptCount", 0).coerceAtLeast(0),
                        lastStudiedAt = obj.optLong("lastStudiedAt", 0L)
                    )
                )
                unitsCount++
            }
        }

        var reviewsCount = 0
        root.optJSONArray("reviewItems")?.let { arr ->
            for (i in 0 until arr.length()) {
                val obj = arr.optJSONObject(i) ?: continue
                val itemKey = obj.optString("itemKey", "")
                if (itemKey.isBlank()) continue
                dao.upsertReviewItem(
                    ReviewItemEntity(
                        itemKey = itemKey,
                        unitId = obj.optString("unitId", ""),
                        category = obj.optString("category", ""),
                        prompt = obj.optString("prompt", ""),
                        hintRomanUrdu = obj.optString("hintRomanUrdu", ""),
                        correctAnswer = obj.optString("correctAnswer", ""),
                        userLastWrongAnswer = obj.optString("userLastWrongAnswer", ""),
                        explanationRomanUrdu = obj.optString("explanationRomanUrdu", ""),
                        box = obj.optInt("box", 1).coerceIn(1, 3),
                        wrongCount = obj.optInt("wrongCount", 1).coerceAtLeast(1),
                        nextReviewAt = obj.optLong("nextReviewAt", 0L),
                        lastAttemptAt = obj.optLong("lastAttemptAt", 0L)
                    )
                )
                reviewsCount++
            }
        }

        var mocksCount = 0
        root.optJSONObject("mockExams")?.let { mocksObj ->
            val keys = mocksObj.keys()
            val restored = mutableListOf<MockExamRecord>()
            while (keys.hasNext()) {
                val id = keys.next()
                val o = mocksObj.optJSONObject(id) ?: continue
                restored.add(
                    MockExamRecord(
                        examId = id,
                        bestOverallPct = o.optInt("bestOverall", 0).coerceIn(0, 100),
                        bestListeningPct = o.optInt("bestL", 0).coerceIn(0, 100),
                        bestReadingPct = o.optInt("bestR", 0).coerceIn(0, 100),
                        bestWritingPct = o.optInt("bestW", 0).coerceIn(0, 100),
                        bestSpeakingPct = o.optInt("bestS", 0).coerceIn(0, 100),
                        passed = o.optBoolean("passed", false),
                        attempts = o.optInt("attempts", 0).coerceAtLeast(0),
                        lastTakenAt = o.optLong("lastTakenAt", 0L)
                    )
                )
                mocksCount++
            }
            mockExamStore.replaceAllRecords(restored)
        }

        root.optJSONObject("extras")?.let { extrasObj ->
            extrasStore.restoreFromJson(extrasObj)
        }

        BackupRestoreSummary(
            unitsRestored = unitsCount,
            reviewsRestored = reviewsCount,
            mockExamsRestored = mocksCount
        )
    }
}
