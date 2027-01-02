package com.example.data.course.units

import com.example.data.course.*

object UnitB1_1ChapterFlowData {
    val content = ChapterFlowContent(
        unitId = "B1_1",
        code = "B1-1",
        titleGerman = "Zukunft & Pläne",
        subtitleRomanUrdu = "Future goals, study plans, and career choices",
        nextUnitTitle = "B1-2: Medien & Umwelt",
        learnWords = listOf(
            LearnWordSlide("b1_1_ziel", Speaker.SARA, "Ziel", WordGender.DAS, "die Ziele", "goal / aim", "Mein größtes Ziel ist die Goethe-B1-Prüfung.", "My biggest goal is the Goethe B1 exam.", "Sara: In B1 you can talk about your future plans with confidence!", WordVisualKey.MAP_COMPASS),
            LearnWordSlide("b1_1_ausbildung", Speaker.ALI, "Ausbildung", WordGender.DIE, "die Ausbildungen", "vocational training", "Nächstes Jahr werde ich eine Ausbildung beginnen.", "Next year I will start vocational training.", "Ali: In Germany, you also receive a monthly salary during an Ausbildung!", WordVisualKey.OFFICE_MEETING),
            LearnWordSlide("b1_1_erfahrung", Speaker.HERR_WEBER, "Erfahrung", WordGender.DIE, "die Erfahrungen", "experience", "Ich lerne Deutsch, um mehr Berufserfahrung zu sammeln.", "I am learning German to gain more work experience.", "Herr Weber: 'Erfahrung sammeln' is one of the strongest interview phrases!", WordVisualKey.WORK_EMAIL),
            LearnWordSlide("b1_1_bewerben", Speaker.SARA, "sich bewerben", WordGender.NONE, "", "to apply (for a job)", "Er möchte sich bei einer Firma in Berlin bewerben.", "He wants to apply at a company in Berlin.", "Sara: Remember: 'sich bewerben um' (a job) and 'bei' (a company)!", WordVisualKey.WORK_EMAIL),
            LearnWordSlide("b1_1_entscheidung", Speaker.HERR_WEBER, "Entscheidung", WordGender.DIE, "die Entscheidungen", "decision", "Das war eine sehr kluge Entscheidung.", "That was a very smart decision.", "Herr Weber: 'eine Entscheidung treffen' = to make a decision.", WordVisualKey.BOOK_QUESTION),
            LearnWordSlide("b1_1_vorbereiten", Speaker.ALI, "sich vorbereiten", WordGender.NONE, "", "to prepare oneself", "Ich bereite mich täglich auf die Prüfung vor.", "I prepare myself for the exam every day.", "Sara: 'vorbereiten' is separable: ich bereite mich ... vor!", WordVisualKey.PUNCTUAL_WATCH)
        ),
        grammarTip = ShortGrammarTip(
            id = "b1_1_tip_futur",
            speaker = Speaker.SARA,
            title = "Futur I (werden + Infinitiv) & um...zu",
            oneLineIdeaRomanUrdu = "Use 'werden' + infinitive (at the end) for firm future plans, and 'um ... zu + Infinitiv' to express purpose ('in order to').",
            formula = "Ich werde ... lernen.   •   ... , um eine gute Arbeit zu finden.",
            examples = listOf(
                GrammarExample("Nächstes Jahr werde ich in Köln arbeiten.", "werde ... arbeiten", "Next year I will work in Cologne."),
                GrammarExample("Ich lerne jeden Tag, um die Prüfung zu bestehen.", "um ... zu bestehen", "I study every day in order to pass the exam."),
                GrammarExample("Er geht schlafen, ohne sein Handy zu prüfen.", "ohne ... zu prüfen", "He goes to sleep without checking his phone.")
            ),
            commonMistakeRomanUrdu = "Wrong: 'um zu bestehen die Prüfung'.  •  Right: 'um die Prüfung zu bestehen.' (zu + infinitive goes at the END!)"
        ),
        dialogueTitle = "Ali and Sara's Future Plan",
        dialogueLines = listOf(
            DialogueLine(Speaker.SARA, "Ali, was sind deine Pläne nach dem B1-Kurs?", "Ali, what are your plans after the B1 course?"),
            DialogueLine(Speaker.ALI, "Ich werde mich bei einer IT-Firma bewerben, um Berufserfahrung zu sammeln.", "I will apply at an IT company to gain work experience."),
            DialogueLine(Speaker.SARA, "Das klingt großartig! Vergiss nicht, deine Unterlagen rechtzeitig vorzubereiten.", "That sounds great! Don't forget to prepare your documents on time."),
            DialogueLine(Speaker.ALI, "Danke, Sara! Ich bin sicher, dass ich mein Ziel erreichen werde.", "Thanks, Sara! I am sure that I will reach my goal.")
        ),
        practiceDrills = listOf(
            PracticeDrill.ListenAndChoose("b1_1_p_l1", WeakSkillTag.HOEREN, Speaker.ALI, "Nächstes Jahr werde ich eine Ausbildung in Hamburg machen.", "What will Ali do next year?", listOf("Start vocational training", "Only travel", "Leave school"), 0, "'eine Ausbildung machen' = start vocational training."),
            PracticeDrill.TapTheWords("b1_1_p_t1", WeakSkillTag.GRAMMAR, Speaker.SARA, "Build the purpose clause: 'in order to speak German better.'", listOf("um", "besser", "Deutsch", "zu", "sprechen"), listOf("sprechen", "zu", "um", "Deutsch", "besser", "weil"), "In 'um ... zu + Infinitiv', the verb goes at the very end!"),
            PracticeDrill.MatchingPairs("b1_1_p_m1", WeakSkillTag.VOCAB, Speaker.HERR_WEBER, "Match the career words:", listOf("das Ziel" to "goal", "die Erfahrung" to "experience", "die Entscheidung" to "decision", "sich bewerben" to "to apply"), "Great work! These four words are very important in B1 interviews."),
            PracticeDrill.RepeatAfterCharacter("b1_1_p_s1", WeakSkillTag.SPRECHEN, Speaker.ALI, "Ich lerne Deutsch, um in Deutschland zu arbeiten.", "I am learning German to work in Germany.", "Pronounce both 'arbeiten' and 'Deutschland' clearly."),
            PracticeDrill.ListenAndChoose("b1_1_p_l2", WeakSkillTag.HOEREN, Speaker.HERR_WEBER, "Ohne gute Vorbereitung kann man den Test nicht bestehen.", "What is needed to pass the test?", listOf("Good preparation (Vorbereitung)", "More money", "A new phone"), 0, "'Ohne gute Vorbereitung' = without good preparation.")
        ),
        testSetA = listOf(
            ChapterTestItem.ListeningMcq("b1_1_ta_h1", speaker = Speaker.SARA, audioGerman = "In Zukunft möchte ich als Krankenpfleger in München arbeiten.", promptRomanUrdu = "Listening: What job does he want in the future?", options = listOf("Nurse (Krankenpfleger)", "Driver", "Chef"), correctIndex = 0, explanationRomanUrdu = "'als Krankenpfleger' = as a nurse."),
            ChapterTestItem.ListeningMcq("b1_1_ta_h2", speaker = Speaker.ALI, audioGerman = "Sie spart Geld, um ein eigenes Auto zu kaufen.", promptRomanUrdu = "Listening: Why is she saving money?", options = listOf("To buy her own car", "For a holiday", "For new clothes"), correctIndex = 0, explanationRomanUrdu = "'um ein eigenes Auto zu kaufen' = to buy her own car."),
            ChapterTestItem.SpeakingPromptItem("b1_1_ta_s1", speaker = Speaker.ALI, targetGerman = "Ich werde mich jeden Tag verbessern.", romanUrduMeaning = "I will improve every day.", pronunciationTip = "'verbessern' = fer-be-sern."),
            ChapterTestItem.ReadingMcq("b1_1_ta_l1", speaker = Speaker.HERR_WEBER, passageGerman = "Viele junge Menschen entscheiden sich heute für eine duale Ausbildung, weil sie Praxis im Betrieb und Theorie in der Schule verbindet.", promptRomanUrdu = "Reading: What is the biggest advantage of dual training?", options = listOf("Practical work and school theory together", "Only online classes", "No exams"), correctIndex = 0, explanationRomanUrdu = "'Praxis im Betrieb und Theorie in der Schule' = both together!"),
            ChapterTestItem.WritingPromptItem("b1_1_ta_w1", speaker = Speaker.SARA, promptRomanUrdu = "Writing: Write one future goal using 'um ... zu' or 'werden'.", hintRomanUrdu = "Include 'ich', 'werde' or 'um', and 'zu/arbeiten/lernen/machen/finden' (min 5 words).", requiredKeywordsAnyGroup = listOf(listOf("ich"), listOf("werde", "um"), listOf("zu", "arbeiten", "lernen", "machen", "finden")), minWords = 5, sampleAnswerGerman = "Ich lerne Deutsch, um eine Ausbildung zu machen.", explanationRomanUrdu = "Futur I = werden + infinitive; Goal = um ... zu + infinitive.")
        ),
        testSetB = listOf(
            ChapterTestItem.ListeningMcq("b1_1_tb_h1", speaker = Speaker.HERR_WEBER, audioGerman = "Nach dem Studium will ich zuerst ein Praktikum absolvieren.", promptRomanUrdu = "Listening: What is the first step after the degree?", options = listOf("Internship (Praktikum)", "Vacation", "Wedding"), correctIndex = 0, explanationRomanUrdu = "'ein Praktikum absolvieren' = complete an internship."),
            ChapterTestItem.ListeningMcq("b1_1_tb_h2", speaker = Speaker.SARA, audioGerman = "Er ist gegangen, ohne Tschüss zu sagen.", promptRomanUrdu = "Listening: What did he leave without doing?", options = listOf("Saying goodbye (Tschüss)", "Paying the bill", "Taking his bag"), correctIndex = 0, explanationRomanUrdu = "'ohne Tschüss zu sagen' = without saying goodbye."),
            ChapterTestItem.SpeakingPromptItem("b1_1_tb_s1", speaker = Speaker.SARA, targetGerman = "Mein Ziel ist es, fließend Deutsch zu sprechen.", romanUrduMeaning = "My goal is to speak German fluently.", pronunciationTip = "'fließend' = flee-sent."),
            ChapterTestItem.ReadingMcq("b1_1_tb_l1", speaker = Speaker.ALI, passageGerman = "Wer eine Arbeit sucht, sollte zuerst einen klaren Lebenslauf erstellen und anschließend passende Stellenanzeigen vergleichen.", promptRomanUrdu = "Reading: What is the first step when looking for a job?", options = listOf("Create a clear CV (Lebenslauf)", "Call the boss directly", "Open a bank account"), correctIndex = 0, explanationRomanUrdu = "'zuerst einen klaren Lebenslauf erstellen' = create a clear CV first."),
            ChapterTestItem.WritingPromptItem("b1_1_tb_w1", speaker = Speaker.SARA, promptRomanUrdu = "Writing: Write what you will do next year ('Nächstes Jahr werde ich...').", hintRomanUrdu = "Include 'werde', 'ich', and an action verb (min 5 words).", requiredKeywordsAnyGroup = listOf(listOf("ich"), listOf("werde"), listOf("lernen", "arbeiten", "machen", "fahren", "wohnen", "studieren")), minWords = 5, sampleAnswerGerman = "Nächstes Jahr werde ich in Deutschland arbeiten.", explanationRomanUrdu = "In Futur I, 'werde' stays in position 2 and the main verb goes to the end!")
        ),
        reLessonsByTag = mapOf(
            WeakSkillTag.GRAMMAR to ReLessonCard(WeakSkillTag.GRAMMAR, Speaker.SARA, "Futur I & um...zu Quick Fix", "When the subject is the same, use 'um ... zu + infinitive'. For future promises, use 'werden + infinitive'.", listOf(GrammarExample("Ich werde pünktlich kommen.", "werde ... kommen", "I will arrive on time."), GrammarExample("Er spart, um zu reisen.", "um zu reisen", "He saves money to travel.")), "The infinitive always goes at the END!"),
            WeakSkillTag.HOEREN to ReLessonCard(WeakSkillTag.HOEREN, Speaker.ALI, "Listening Quick Fix: Career Plans", "'Ausbildung' = training, 'Praktikum' = internship, 'Vorbereitung' = preparation.", listOf(GrammarExample("Die Prüfung beginnt nächste Woche.", "nächste Woche", "The exam starts next week.")), "Try the Slow speed button whenever you need."),
            WeakSkillTag.LESEN to ReLessonCard(WeakSkillTag.LESEN, Speaker.SARA, "Reading Quick Fix: Order Words", "'zuerst' (first), 'anschließend' (then), 'weil' (because).", listOf(GrammarExample("Zuerst lerne ich, dann arbeite ich.", "zuerst ... dann", "First I study, then I work.")), "Look for sequence words to follow the steps."),
            WeakSkillTag.SCHREIBEN to ReLessonCard(WeakSkillTag.SCHREIBEN, Speaker.SARA, "Writing Quick Fix: Goal Sentence", "Comma + um + object + zu + verb: 'Ich spare, um ein Buch zu kaufen.'", listOf(GrammarExample("Sie lernt, um erfolgreich zu sein.", "um ... zu sein", "She studies to be successful.")), "Simple and accurate grammar earns higher marks."),
            WeakSkillTag.SPRECHEN to ReLessonCard(WeakSkillTag.SPRECHEN, Speaker.ALI, "Speaking Quick Fix: The ß Sound", "In 'fließend', pronounce 'ß' as a sharp long 's'.", listOf(GrammarExample("Ich werde mein Bestes geben.", "Bestes", "I will do my best.")), "You can retry or skip without penalty."),
            WeakSkillTag.VOCAB to ReLessonCard(WeakSkillTag.VOCAB, Speaker.SARA, "Vocabulary Quick Fix: Goals", "das Ziel, die Ausbildung, die Erfahrung, die Entscheidung, sich bewerben.", listOf(GrammarExample("Eine gute Entscheidung spart Zeit.", "Entscheidung", "A good decision saves time.")), "Always learn nouns together with their article!")
        )
    )
}
