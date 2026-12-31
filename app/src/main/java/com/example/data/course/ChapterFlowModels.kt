package com.example.data.course

enum class WeakSkillTag(val labelRomanUrdu: String, val badgeGerman: String) {
    VOCAB("Alfaaz (Vocabulary)", "Wortschatz"),
    GRAMMAR("Grammar Rules", "Grammatik"),
    HOEREN("Sunna (Listening)", "Hören"),
    SPRECHEN("Bolna (Speaking)", "Sprechen"),
    LESEN("Parhna (Reading)", "Lesen"),
    SCHREIBEN("Likhna (Writing)", "Schreiben")
}

enum class WordVisualKey {
    ALARM_CLOCK,
    COFFEE_BREAKFAST,
    SHOWER,
    GET_DRESSED,
    OFFICE_MEETING,
    SOFA_EVENING,
    SHOPPING_BAG,
    PUNCTUAL_WATCH,
    HOME_KEY,
    MAP_COMPASS,
    PRICE_TAG,
    BOOK_QUESTION,
    MEDICAL_CROSS,
    WORK_EMAIL,
    TRAIN_TRAVEL,
    HOBBY_MEDIA
}

data class LearnWordSlide(
    val id: String,
    val speaker: Speaker,
    val german: String,
    val gender: WordGender = WordGender.NONE,
    val plural: String = "",
    val romanUrduMeaning: String,
    val exampleGerman: String,
    val exampleRomanUrdu: String,
    val characterReactionRomanUrdu: String,
    val visualKey: WordVisualKey
) {
    val displayWithArticle: String
        get() = if (gender == WordGender.NONE) german else "${gender.article} $german"
}

data class ShortGrammarTip(
    val id: String,
    val speaker: Speaker,
    val title: String,
    val oneLineIdeaRomanUrdu: String,
    val formula: String,
    val examples: List<GrammarExample>,
    val commonMistakeRomanUrdu: String
)

sealed interface PracticeDrill {
    val id: String
    val tag: WeakSkillTag
    val speaker: Speaker

    data class ListenAndChoose(
        override val id: String,
        override val tag: WeakSkillTag,
        override val speaker: Speaker,
        val audioGerman: String,
        val promptRomanUrdu: String,
        val options: List<String>,
        val correctIndex: Int,
        val explanationRomanUrdu: String
    ) : PracticeDrill

    data class TapTheWords(
        override val id: String,
        override val tag: WeakSkillTag,
        override val speaker: Speaker,
        val promptRomanUrdu: String,
        val targetSentenceTokens: List<String>,
        val wordBank: List<String>,
        val explanationRomanUrdu: String
    ) : PracticeDrill

    data class MatchingPairs(
        override val id: String,
        override val tag: WeakSkillTag,
        override val speaker: Speaker,
        val promptRomanUrdu: String,
        val pairs: List<Pair<String, String>>, // german to romanUrdu
        val explanationRomanUrdu: String
    ) : PracticeDrill

    data class RepeatAfterCharacter(
        override val id: String,
        override val tag: WeakSkillTag,
        override val speaker: Speaker,
        val targetGerman: String,
        val romanUrduMeaning: String,
        val tipRomanUrdu: String
    ) : PracticeDrill
}

sealed interface ChapterTestItem {
    val id: String
    val tag: WeakSkillTag
    val speaker: Speaker

    data class ListeningMcq(
        override val id: String,
        override val tag: WeakSkillTag = WeakSkillTag.HOEREN,
        override val speaker: Speaker,
        val audioGerman: String,
        val promptRomanUrdu: String,
        val options: List<String>,
        val correctIndex: Int,
        val explanationRomanUrdu: String
    ) : ChapterTestItem

    data class SpeakingPromptItem(
        override val id: String,
        override val tag: WeakSkillTag = WeakSkillTag.SPRECHEN,
        override val speaker: Speaker,
        val targetGerman: String,
        val romanUrduMeaning: String,
        val pronunciationTip: String
    ) : ChapterTestItem

    data class ReadingMcq(
        override val id: String,
        override val tag: WeakSkillTag = WeakSkillTag.LESEN,
        override val speaker: Speaker,
        val passageGerman: String,
        val promptRomanUrdu: String,
        val options: List<String>,
        val correctIndex: Int,
        val explanationRomanUrdu: String
    ) : ChapterTestItem

    data class WritingPromptItem(
        override val id: String,
        override val tag: WeakSkillTag = WeakSkillTag.SCHREIBEN,
        override val speaker: Speaker,
        val promptRomanUrdu: String,
        val hintRomanUrdu: String,
        val requiredKeywordsAnyGroup: List<List<String>>, // e.g. [["stehe", "auf"], ["um"], ["am"]]
        val minWords: Int,
        val sampleAnswerGerman: String,
        val explanationRomanUrdu: String
    ) : ChapterTestItem
}

data class ReLessonCard(
    val tag: WeakSkillTag,
    val speaker: Speaker,
    val title: String,
    val explanationRomanUrdu: String,
    val newExamples: List<GrammarExample>,
    val quickTipRomanUrdu: String
)

data class ChapterFlowContent(
    val unitId: String,
    val code: String,
    val titleGerman: String,
    val subtitleRomanUrdu: String,
    val nextUnitTitle: String,
    val learnWords: List<LearnWordSlide>,
    val grammarTip: ShortGrammarTip,
    val dialogueTitle: String,
    val dialogueLines: List<DialogueLine>,
    val practiceDrills: List<PracticeDrill>,
    val testSetA: List<ChapterTestItem>,
    val testSetB: List<ChapterTestItem>,
    val reLessonsByTag: Map<WeakSkillTag, ReLessonCard>
)
