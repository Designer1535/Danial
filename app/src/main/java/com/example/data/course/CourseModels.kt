package com.example.data.course

enum class CefrLevel(val code: String, val labelRomanUrdu: String) {
    A1("A1", "A1 Quick Revision"),
    A2("A2", "A2 Bunyadi German"),
    B1("B1", "Goethe B1 Manzil"),
    B2("B2", "Goethe B2 Maharat")
}

enum class Speaker(
    val displayName: String,
    val roleRomanUrdu: String,
    val pitch: Float,
    val rateFactor: Float
) {
    SARA("Sara", "Teacher", 1.14f, 0.96f),
    ALI("Ali", "Student in Berlin", 0.96f, 1.02f),
    HERR_WEBER("Herr Weber", "Boss / Manager", 0.80f, 0.92f)
}

enum class WordGender(val article: String) {
    DER("der"),
    DIE("die"),
    DAS("das"),
    NONE("")
}

data class UnitSummary(
    val id: String,
    val code: String,
    val level: CefrLevel,
    val titleGerman: String,
    val subtitleRomanUrdu: String,
    val grammarFocus: String,
    val estimatedMinutes: Int,
    val isBuiltInCurrentPhase: Boolean,
    val plannedPhaseLabel: String = ""
)

data class VocabWord(
    val id: String,
    val german: String,
    val gender: WordGender = WordGender.NONE,
    val plural: String = "",
    val romanUrduMeaning: String,
    val partOfSpeech: String,
    val exampleGerman: String,
    val exampleRomanUrdu: String,
    val tipRomanUrdu: String = ""
) {
    val displayWithArticle: String
        get() = if (gender == WordGender.NONE) german else "${gender.article} $german"
}

data class GrammarExample(
    val german: String,
    val highlightPart: String,
    val romanUrdu: String
)

data class GrammarCard(
    val id: String,
    val title: String,
    val summaryRomanUrdu: String,
    val ruleFormula: String,
    val tableRows: List<Pair<String, String>>,
    val examples: List<GrammarExample>,
    val commonMistakeRomanUrdu: String,
    val teacherNoteRomanUrdu: String
)

data class DialogueLine(
    val speaker: Speaker,
    val german: String,
    val romanUrdu: String
)

data class QuizQuestion(
    val id: String,
    val sectionLabel: String,
    val promptRomanUrdu: String,
    val germanContext: String = "",
    val options: List<String>,
    val correctIndex: Int,
    val explanationRomanUrdu: String,
    val audioTextGerman: String? = null
)

data class SpeakingPrompt(
    val id: String,
    val speaker: Speaker,
    val targetGerman: String,
    val romanUrduMeaning: String,
    val pronunciationTip: String
)

data class ReadingContent(
    val title: String,
    val authorLabel: String,
    val paragraphsGerman: List<String>,
    val glossary: List<Pair<String, String>>,
    val questions: List<QuizQuestion>
)

data class WritingTask(
    val title: String,
    val scenarioRomanUrdu: String,
    val requirementsRomanUrdu: List<String>,
    val requiredKeywords: List<String>,
    val minWords: Int,
    val modelAnswerGerman: String,
    val modelAnswerRomanUrdu: String
)

data class UnitLessonContent(
    val summary: UnitSummary,
    val introSpeaker: Speaker,
    val introMessageRomanUrdu: String,
    val vocab: List<VocabWord>,
    val grammarCards: List<GrammarCard>,
    val dialogueTitle: String,
    val dialogueLines: List<DialogueLine>,
    val hoerenQuestions: List<QuizQuestion>,
    val speakingPrompts: List<SpeakingPrompt>,
    val reading: ReadingContent,
    val writing: WritingTask,
    val unitTestQuestions: List<QuizQuestion>
)
