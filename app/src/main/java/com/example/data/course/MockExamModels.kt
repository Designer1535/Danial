package com.example.data.course

enum class MockExamLevel(val code: String, val title: String) {
    A2("A2", "Goethe A2 Style"),
    B1("B1", "Goethe B1 Style")
}

enum class ExamSkill(
    val shortLabel: String,
    val englishName: String,
    val germanName: String
) {
    LISTENING("L", "Listening", "Hören"),
    READING("R", "Reading", "Lesen"),
    WRITING("W", "Writing", "Schreiben"),
    SPEAKING("S", "Speaking", "Sprechen")
}

enum class MockQuestionType {
    MCQ,
    WRITING_TEXT,
    SPEAKING_MIC
}

data class MockExamQuestion(
    val id: String,
    val skill: ExamSkill,
    val type: MockQuestionType,
    val promptEnglish: String,
    val passageGerman: String? = null,
    val audioGerman: String? = null,
    val speaker: Speaker = Speaker.SARA,
    val options: List<String> = emptyList(),
    val correctIndex: Int = 0,
    val requiredKeywords: List<String> = emptyList(),
    val minWords: Int = 6,
    val targetSpeakGerman: String? = null,
    val sampleAnswerGerman: String? = null,
    val explanationEnglish: String
)

data class MockExamSpec(
    val id: String,
    val level: MockExamLevel,
    val number: Int,
    val title: String,
    val topicSummary: String,
    val durationMinutes: Int,
    val questions: List<MockExamQuestion>
) {
    fun questionsForSkill(skill: ExamSkill): List<MockExamQuestion> =
        questions.filter { it.skill == skill }
}

data class MockExamSkillScore(
    val skill: ExamSkill,
    val earnedPoints: Int,
    val totalPoints: Int
) {
    val percent: Int
        get() = if (totalPoints > 0) (earnedPoints * 100) / totalPoints else 0

    val passed: Boolean
        get() = percent >= MockExamCatalog.PASS_MARK_PER_SKILL
}

data class MockExamMistake(
    val question: MockExamQuestion,
    val userAnswer: String,
    val correctAnswer: String
)

data class MockExamAttemptSummary(
    val examId: String,
    val overallPercent: Int,
    val skillScores: List<MockExamSkillScore>,
    val passedAllSkills: Boolean,
    val mistakes: List<MockExamMistake>
)

object MockExamCatalog {
    const val PASS_MARK_PER_SKILL = 60
    const val REQUIRED_PASSED_FOR_UNLOCK = 3

    val a2Mocks: List<MockExamSpec> by lazy { MockExamsA2Data.all }
    val b1Mocks: List<MockExamSpec> by lazy { MockExamsB1Data.all }
    val allMocks: List<MockExamSpec> by lazy { a2Mocks + b1Mocks }

    fun examById(id: String): MockExamSpec =
        allMocks.firstOrNull { it.id == id } ?: a2Mocks.first()
}
