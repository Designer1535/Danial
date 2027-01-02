package com.example.data.local

import android.content.Context
import com.example.data.course.ExamSkill
import com.example.data.course.MockExamAttemptSummary
import com.example.data.course.MockExamCatalog
import com.example.data.course.MockExamLevel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import org.json.JSONObject

data class MockExamRecord(
    val examId: String,
    val bestOverallPct: Int = 0,
    val bestListeningPct: Int = 0,
    val bestReadingPct: Int = 0,
    val bestWritingPct: Int = 0,
    val bestSpeakingPct: Int = 0,
    val passed: Boolean = false,
    val attempts: Int = 0,
    val lastTakenAt: Long = 0L
) {
    fun bestForSkill(skill: ExamSkill): Int = when (skill) {
        ExamSkill.LISTENING -> bestListeningPct
        ExamSkill.READING -> bestReadingPct
        ExamSkill.WRITING -> bestWritingPct
        ExamSkill.SPEAKING -> bestSpeakingPct
    }
}

class MockExamProgressStore(context: Context) {
    private val prefs = context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    private val _records = MutableStateFlow(loadAll())
    val records: StateFlow<Map<String, MockExamRecord>> = _records.asStateFlow()

    private fun loadAll(): Map<String, MockExamRecord> {
        val raw = prefs.getString(KEY_DATA, null) ?: return emptyMap()
        return runCatching {
            val root = JSONObject(raw)
            val map = mutableMapOf<String, MockExamRecord>()
            val keys = root.keys()
            while (keys.hasNext()) {
                val id = keys.next()
                val obj = root.optJSONObject(id) ?: continue
                map[id] = MockExamRecord(
                    examId = id,
                    bestOverallPct = obj.optInt("bestOverall", 0),
                    bestListeningPct = obj.optInt("bestL", 0),
                    bestReadingPct = obj.optInt("bestR", 0),
                    bestWritingPct = obj.optInt("bestW", 0),
                    bestSpeakingPct = obj.optInt("bestS", 0),
                    passed = obj.optBoolean("passed", false),
                    attempts = obj.optInt("attempts", 0),
                    lastTakenAt = obj.optLong("lastTakenAt", 0L)
                )
            }
            map
        }.getOrDefault(emptyMap())
    }

    private fun persist(map: Map<String, MockExamRecord>) {
        val root = JSONObject()
        map.forEach { (id, rec) ->
            val obj = JSONObject().apply {
                put("bestOverall", rec.bestOverallPct)
                put("bestL", rec.bestListeningPct)
                put("bestR", rec.bestReadingPct)
                put("bestW", rec.bestWritingPct)
                put("bestS", rec.bestSpeakingPct)
                put("passed", rec.passed)
                put("attempts", rec.attempts)
                put("lastTakenAt", rec.lastTakenAt)
            }
            root.put(id, obj)
        }
        prefs.edit().putString(KEY_DATA, root.toString()).apply()
    }

    fun recordAttempt(summary: MockExamAttemptSummary) {
        val currentMap = _records.value.toMutableMap()
        val prev = currentMap[summary.examId] ?: MockExamRecord(examId = summary.examId)
        val lPct = summary.skillScores.firstOrNull { it.skill == ExamSkill.LISTENING }?.percent ?: 0
        val rPct = summary.skillScores.firstOrNull { it.skill == ExamSkill.READING }?.percent ?: 0
        val wPct = summary.skillScores.firstOrNull { it.skill == ExamSkill.WRITING }?.percent ?: 0
        val sPct = summary.skillScores.firstOrNull { it.skill == ExamSkill.SPEAKING }?.percent ?: 0

        val updated = prev.copy(
            bestOverallPct = maxOf(prev.bestOverallPct, summary.overallPercent),
            bestListeningPct = maxOf(prev.bestListeningPct, lPct),
            bestReadingPct = maxOf(prev.bestReadingPct, rPct),
            bestWritingPct = maxOf(prev.bestWritingPct, wPct),
            bestSpeakingPct = maxOf(prev.bestSpeakingPct, sPct),
            passed = prev.passed || summary.passedAllSkills,
            attempts = prev.attempts + 1,
            lastTakenAt = System.currentTimeMillis()
        )
        currentMap[summary.examId] = updated
        _records.value = currentMap
        persist(currentMap)
    }

    fun passedCount(level: MockExamLevel, map: Map<String, MockExamRecord> = _records.value): Int {
        val levelIds = MockExamCatalog.allMocks
            .filter { it.level == level }
            .map { it.id }
            .toSet()
        return map.values.count { it.examId in levelIds && it.passed }
    }

    fun replaceAllRecords(items: List<MockExamRecord>) {
        val next = items.associateBy { it.examId }
        _records.value = next
        persist(next)
    }

    companion object {
        private const val PREFS_NAME = "deutsch_danial_mock_exams"
        private const val KEY_DATA = "records_json"
    }
}
