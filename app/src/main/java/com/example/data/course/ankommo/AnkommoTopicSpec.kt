package com.example.data.course.ankommo

import com.example.data.course.CefrLevel
import com.example.data.course.ChapterFlowContent
import com.example.data.course.ChapterTestItem
import com.example.data.course.DialogueLine
import com.example.data.course.GrammarExample
import com.example.data.course.LearnWordSlide
import com.example.data.course.PracticeDrill
import com.example.data.course.ReLessonCard
import com.example.data.course.ShortGrammarTip
import com.example.data.course.Speaker
import com.example.data.course.UnitSummary
import com.example.data.course.WeakSkillTag
import com.example.data.course.WordGender
import com.example.data.course.WordVisualKey

data class AnkommoVocabEntry(
    val german: String,
    val gender: WordGender,
    val english: String,
    val exampleDe: String,
    val exampleEn: String
)

data class AnkommoTopicSpec(
    val id: String,
    val code: String,
    val level: CefrLevel,
    val titleGerman: String,
    val subtitleEnglish: String,
    val grammarFocus: String,
    val estimatedMinutes: Int,
    val grammarFormula: String,
    val grammarRuleEnglish: String,
    val grammarMistakeEnglish: String,
    val speaker: Speaker,
    val partnerSpeaker: Speaker,
    val visualKey: WordVisualKey,
    val vocab: List<AnkommoVocabEntry>,
    val keySentenceDe: String,
    val keySentenceEn: String,
    val questionDe: String,
    val questionEn: String,
    val isMockExamCheckpoint: Boolean = false
) {
    fun toUnitSummary(): UnitSummary = UnitSummary(
        id = id,
        code = code,
        level = level,
        titleGerman = titleGerman,
        subtitleRomanUrdu = if (isMockExamCheckpoint) "Mock Exam • $subtitleEnglish" else subtitleEnglish,
        grammarFocus = grammarFocus,
        estimatedMinutes = estimatedMinutes,
        isBuiltInCurrentPhase = true
    )
}

object AnkommoChapterFlowFactory {

    fun build(spec: AnkommoTopicSpec, nextUnitTitle: String): ChapterFlowContent {
        val pid = spec.id.lowercase()
        val v = spec.vocab
        val w0 = v[0]
        val w1 = v.getOrElse(1) { v[0] }
        val w2 = v.getOrElse(2) { v[0] }
        val w3 = v.getOrElse(3) { v[0] }

        val genderWord = { e: AnkommoVocabEntry ->
            if (e.gender == WordGender.NONE) e.german else "${e.gender.article} ${e.german}"
        }

        val learnWords = v.take(4).mapIndexed { idx, entry ->
            val wordSpeaker = if (idx % 2 == 0) spec.speaker else spec.partnerSpeaker
            val reaction = if (entry.gender == WordGender.NONE) {
                "${wordSpeaker.displayName}: Practice saying '${entry.german}' in a full sentence!"
            } else {
                "${wordSpeaker.displayName}: Remember the article '${entry.gender.article} ${entry.german}'!"
            }
            LearnWordSlide(
                id = "${pid}_w$idx",
                speaker = wordSpeaker,
                german = entry.german,
                gender = entry.gender,
                plural = "",
                romanUrduMeaning = entry.english,
                exampleGerman = entry.exampleDe,
                exampleRomanUrdu = entry.exampleEn,
                characterReactionRomanUrdu = reaction,
                visualKey = spec.visualKey
            )
        }

        val grammarTip = ShortGrammarTip(
            id = "${pid}_tip",
            speaker = Speaker.SARA,
            title = spec.grammarFocus,
            oneLineIdeaRomanUrdu = spec.grammarRuleEnglish,
            formula = spec.grammarFormula,
            examples = listOf(
                GrammarExample(w0.exampleDe, w0.german, w0.exampleEn),
                GrammarExample(w1.exampleDe, w1.german, w1.exampleEn),
                GrammarExample(spec.keySentenceDe, spec.titleGerman, spec.keySentenceEn)
            ),
            commonMistakeRomanUrdu = spec.grammarMistakeEnglish
        )

        val dialogueLines = listOf(
            DialogueLine(spec.speaker, "Hallo! ${spec.questionDe}", "Hi! ${spec.questionEn}"),
            DialogueLine(spec.partnerSpeaker, w0.exampleDe, w0.exampleEn),
            DialogueLine(spec.speaker, w1.exampleDe, w1.exampleEn),
            DialogueLine(spec.partnerSpeaker, w2.exampleDe, w2.exampleEn),
            DialogueLine(spec.speaker, spec.keySentenceDe, spec.keySentenceEn)
        )

        val keyTokens = spec.keySentenceDe
            .split(" ")
            .map { it.trim() }
            .filter { it.isNotEmpty() }

        val shuffledBank = keyTokens.let { tokens ->
            if (tokens.size <= 1) tokens
            else tokens.drop(tokens.size / 2) + tokens.take(tokens.size / 2).reversed()
        }

        val cleanKeyword = { raw: String ->
            raw.lowercase().split(Regex("[^a-zäöüß0-9]+")).firstOrNull { it.isNotBlank() } ?: raw.lowercase()
        }
        val writeKeywords = listOf(
            listOf(cleanKeyword(w0.german)),
            listOf(cleanKeyword(w1.german), cleanKeyword(w2.german)).distinct()
        )
        val seed = spec.id.hashCode().let { if (it < 0) -it else it }
        fun rotated(options: List<String>, correctText: String, salt: Int): Pair<List<String>, Int> {
            val shift = (seed + salt) % options.size
            val out = options.indices.map { i -> options[(i + shift) % options.size] }
            val idx = out.indexOf(correctText).coerceAtLeast(0)
            return out to idx
        }

        val (p1Opts, p1Idx) = rotated(listOf(w0.exampleEn, w1.exampleEn, w2.exampleEn), w0.exampleEn, 0)
        val (ta1Opts, ta1Idx) = rotated(listOf(w2.exampleEn, spec.keySentenceEn, w3.exampleEn), spec.keySentenceEn, 1)
        val (ta2Opts, ta2Idx) = rotated(
            listOf(w1.exampleEn, "The speaker does not mention ${w1.english}.", "Nobody understands ${spec.titleGerman}."),
            w1.exampleEn,
            2
        )
        val (tb1Opts, tb1Idx) = rotated(listOf(w3.exampleEn, w0.exampleEn, w2.exampleEn), w2.exampleEn, 3)
        val (tb2Opts, tb2Idx) = rotated(
            listOf("Nothing was explained about ${w3.english}.", w3.exampleEn, w0.exampleEn),
            w3.exampleEn,
            4
        )
        val minWriteWords = if (spec.level == CefrLevel.A1) 5 else 6

        val practiceDrills = listOf(
            PracticeDrill.ListenAndChoose(
                id = "${pid}_p1",
                tag = WeakSkillTag.HOEREN,
                speaker = spec.speaker,
                audioGerman = w0.exampleDe,
                promptRomanUrdu = "Listen carefully: what does this sentence mean?",
                options = p1Opts,
                correctIndex = p1Idx,
                explanationRomanUrdu = "'${genderWord(w0)}' means '${w0.english}'."
            ),
            PracticeDrill.MatchingPairs(
                id = "${pid}_p2",
                tag = WeakSkillTag.VOCAB,
                speaker = spec.partnerSpeaker,
                promptRomanUrdu = "Match each German term with its English meaning",
                pairs = listOf(
                    genderWord(w0) to w0.english,
                    genderWord(w1) to w1.english,
                    genderWord(w2) to w2.english,
                    genderWord(w3) to w3.english
                ),
                explanationRomanUrdu = "Saying the article with each noun helps you master der/die/das naturally."
            ),
            PracticeDrill.TapTheWords(
                id = "${pid}_p3",
                tag = WeakSkillTag.GRAMMAR,
                speaker = Speaker.BRUNO,
                promptRomanUrdu = "Build the German sentence: \"${spec.keySentenceEn}\"",
                targetSentenceTokens = keyTokens,
                wordBank = shuffledBank,
                explanationRomanUrdu = "Pattern: ${spec.grammarFormula}"
            ),
            PracticeDrill.RepeatAfterCharacter(
                id = "${pid}_p4",
                tag = WeakSkillTag.SPRECHEN,
                speaker = spec.speaker,
                targetGerman = spec.keySentenceDe,
                romanUrduMeaning = spec.keySentenceEn,
                tipRomanUrdu = "Listen once at normal speed, once slow, then tap the mic and speak clearly."
            )
        )

        val testSetA = listOf(
            ChapterTestItem.ListeningMcq(
                id = "${pid}_ta1",
                speaker = spec.speaker,
                audioGerman = spec.keySentenceDe,
                promptRomanUrdu = "What did ${spec.speaker.displayName} say?",
                options = ta1Opts,
                correctIndex = ta1Idx,
                explanationRomanUrdu = "Correct: \"${spec.keySentenceDe}\" = ${spec.keySentenceEn}"
            ),
            ChapterTestItem.ReadingMcq(
                id = "${pid}_ta2",
                speaker = spec.partnerSpeaker,
                passageGerman = "${w0.exampleDe} ${w1.exampleDe} ${spec.keySentenceDe}",
                promptRomanUrdu = "Which statement matches the short text?",
                options = ta2Opts,
                correctIndex = ta2Idx,
                explanationRomanUrdu = "The text clearly states: ${w1.exampleDe}"
            ),
            ChapterTestItem.SpeakingPromptItem(
                id = "${pid}_ta3",
                speaker = spec.speaker,
                targetGerman = w0.exampleDe,
                romanUrduMeaning = w0.exampleEn,
                pronunciationTip = "Speak calmly in German and pause briefly after commas."
            ),
            ChapterTestItem.WritingPromptItem(
                id = "${pid}_ta4",
                speaker = Speaker.SARA,
                promptRomanUrdu = "Write 1–2 short German sentences about '${spec.titleGerman}'. Mention '${w0.german}' and either '${w1.german}' or '${w2.german}'.",
                hintRomanUrdu = "Min $minWriteWords words. Example: ${w0.exampleDe}",
                requiredKeywordsAnyGroup = writeKeywords,
                minWords = minWriteWords,
                sampleAnswerGerman = "${w0.exampleDe} ${w1.exampleDe}",
                explanationRomanUrdu = "Use accurate articles and keep the main verb in Position 2."
            )
        )

        val testSetB = listOf(
            ChapterTestItem.ListeningMcq(
                id = "${pid}_tb1",
                speaker = spec.partnerSpeaker,
                audioGerman = w2.exampleDe,
                promptRomanUrdu = "Listen and pick the matching meaning:",
                options = tb1Opts,
                correctIndex = tb1Idx,
                explanationRomanUrdu = "'${genderWord(w2)}' means '${w2.english}'."
            ),
            ChapterTestItem.ReadingMcq(
                id = "${pid}_tb2",
                speaker = spec.speaker,
                passageGerman = "${spec.questionDe} ${w2.exampleDe} ${w3.exampleDe}",
                promptRomanUrdu = "What is TRUE according to the passage?",
                options = tb2Opts,
                correctIndex = tb2Idx,
                explanationRomanUrdu = "The passage says: ${w3.exampleDe}"
            ),
            ChapterTestItem.SpeakingPromptItem(
                id = "${pid}_tb3",
                speaker = spec.partnerSpeaker,
                targetGerman = spec.keySentenceDe,
                romanUrduMeaning = spec.keySentenceEn,
                pronunciationTip = "Focus on clear vowels and word stress on '${w0.german}'."
            ),
            ChapterTestItem.WritingPromptItem(
                id = "${pid}_tb4",
                speaker = Speaker.SARA,
                promptRomanUrdu = "Answer politely in German: \"${spec.questionDe}\" (include '${w0.german}' and '${w2.german}' or '${w1.german}').",
                hintRomanUrdu = "Min $minWriteWords words. Model: ${w0.exampleDe} ${w2.exampleDe}",
                requiredKeywordsAnyGroup = writeKeywords,
                minWords = minWriteWords,
                sampleAnswerGerman = "${w0.exampleDe} ${w2.exampleDe}",
                explanationRomanUrdu = "Good written responses combine clear vocabulary with clean verb placement."
            )
        )

        val reLessons = mapOf(
            WeakSkillTag.VOCAB to ReLessonCard(
                tag = WeakSkillTag.VOCAB,
                speaker = spec.partnerSpeaker,
                title = "Core Vocabulary: ${spec.titleGerman}",
                explanationRomanUrdu = "Review the 4 high-frequency words and always pair nouns with der/die/das.",
                newExamples = listOf(
                    GrammarExample(genderWord(w0), w0.english, w0.exampleDe),
                    GrammarExample(genderWord(w1), w1.english, w1.exampleDe),
                    GrammarExample(genderWord(w2), w2.english, w2.exampleDe),
                    GrammarExample(genderWord(w3), w3.english, w3.exampleDe)
                ),
                quickTipRomanUrdu = "Say each noun aloud 3 times with its article."
            ),
            WeakSkillTag.GRAMMAR to ReLessonCard(
                tag = WeakSkillTag.GRAMMAR,
                speaker = Speaker.BRUNO,
                title = spec.grammarFocus,
                explanationRomanUrdu = spec.grammarRuleEnglish,
                newExamples = listOf(
                    GrammarExample(spec.grammarFormula, "Formula", "Structure"),
                    GrammarExample(spec.keySentenceDe, spec.titleGerman, spec.keySentenceEn)
                ),
                quickTipRomanUrdu = spec.grammarMistakeEnglish
            ),
            WeakSkillTag.HOEREN to ReLessonCard(
                tag = WeakSkillTag.HOEREN,
                speaker = spec.speaker,
                title = "Listening Focus",
                explanationRomanUrdu = "Listen for the keyword '${w0.german}' and the verb position to catch the meaning fast.",
                newExamples = listOf(
                    GrammarExample(w0.exampleDe, w0.german, w0.exampleEn),
                    GrammarExample(w2.exampleDe, w2.german, w2.exampleEn)
                ),
                quickTipRomanUrdu = "Play the audio once slow, then once at normal speed."
            ),
            WeakSkillTag.SPRECHEN to ReLessonCard(
                tag = WeakSkillTag.SPRECHEN,
                speaker = spec.speaker,
                title = "Speaking Boost",
                explanationRomanUrdu = "Shadow the full sentence rhythm instead of pausing between single words.",
                newExamples = listOf(
                    GrammarExample(spec.keySentenceDe, "Key phrase", spec.keySentenceEn),
                    GrammarExample(spec.questionDe, "Question", spec.questionEn)
                ),
                quickTipRomanUrdu = "If the mic misses a word, tap Retry and speak closer to the mic."
            ),
            WeakSkillTag.LESEN to ReLessonCard(
                tag = WeakSkillTag.LESEN,
                speaker = spec.partnerSpeaker,
                title = "Reading Strategy",
                explanationRomanUrdu = "Scan for nouns with capital letters and check who performs the action.",
                newExamples = listOf(
                    GrammarExample(w1.exampleDe, w1.german, w1.exampleEn),
                    GrammarExample(w3.exampleDe, w3.german, w3.exampleEn)
                ),
                quickTipRomanUrdu = "Read the question first, then locate the matching sentence."
            ),
            WeakSkillTag.SCHREIBEN to ReLessonCard(
                tag = WeakSkillTag.SCHREIBEN,
                speaker = Speaker.SARA,
                title = "Writing Checklist",
                explanationRomanUrdu = "Capitalize every German noun, verify verb position, and include the topic keywords.",
                newExamples = listOf(
                    GrammarExample(w0.exampleDe, "Check nouns", w0.exampleEn),
                    GrammarExample(spec.keySentenceDe, "Model sentence", spec.keySentenceEn)
                ),
                quickTipRomanUrdu = "Short, accurate sentences always score higher than long risky ones."
            )
        )

        return ChapterFlowContent(
            unitId = spec.id,
            code = spec.code,
            titleGerman = spec.titleGerman,
            subtitleRomanUrdu = spec.subtitleEnglish,
            nextUnitTitle = nextUnitTitle,
            learnWords = learnWords,
            grammarTip = grammarTip,
            dialogueTitle = if (spec.isMockExamCheckpoint) "Exam Dialogue: ${spec.titleGerman}" else "Dialogue: ${spec.titleGerman}",
            dialogueLines = dialogueLines,
            practiceDrills = practiceDrills,
            testSetA = testSetA,
            testSetB = testSetB,
            reLessonsByTag = reLessons
        )
    }
}
