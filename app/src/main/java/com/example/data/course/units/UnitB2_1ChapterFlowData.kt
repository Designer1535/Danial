package com.example.data.course.units

import com.example.data.course.*

object UnitB2_1ChapterFlowData {
    val content = ChapterFlowContent(
        unitId = "B2_1",
        code = "B2-1",
        titleGerman = "Beruf & Verhandlungen",
        subtitleRomanUrdu = "Work negotiations, meetings, and formal emails",
        nextUnitTitle = "B2-2: Wissenschaft & Technik",
        learnWords = listOf(
            LearnWordSlide("b2_1_verhandlung", Speaker.HERR_WEBER, "Verhandlung", WordGender.DIE, "die Verhandlungen", "negotiation", "Die Verhandlung über den neuen Vertrag verlief erfolgreich.", "The negotiation on the new contract was successful.", "Herr Weber: In B2 business German, 'Verhandlungen führen' is used all the time!", WordVisualKey.OFFICE_MEETING),
            LearnWordSlide("b2_1_kompromiss", Speaker.SARA, "Kompromiss", WordGender.DER, "die Kompromisse", "compromise", "Beide Seiten sollten einen fairen Kompromiss eingehen.", "Both sides should reach a fair compromise.", "Sara: 'einen Kompromiss eingehen / schließen' is a classic B2 noun-verb combo!", WordVisualKey.OFFICE_MEETING),
            LearnWordSlide("b2_1_zur_verfuegung", Speaker.HERR_WEBER, "zur Verfügung stehen", WordGender.NONE, "", "to be available", "Für Rückfragen stehe ich Ihnen jederzeit zur Verfügung.", "I am available anytime for follow-up questions.", "Herr Weber: The classic polite closing line for formal B2 emails!", WordVisualKey.WORK_EMAIL),
            LearnWordSlide("b2_1_entscheidung_treffen", Speaker.ALI, "eine Entscheidung treffen", WordGender.NONE, "", "to make a decision", "Wir müssen bis Freitag eine endgültige Entscheidung treffen.", "We must make a final decision by Friday.", "Ali: Say 'treffen' instead of 'machen' — instant B2 level!", WordVisualKey.PUNCTUAL_WATCH),
            LearnWordSlide("b2_1_verantwortung", Speaker.SARA, "Verantwortung übernehmen", WordGender.NONE, "", "to take responsibility", "Sie hat die Verantwortung für das gesamte Team übernommen.", "She took responsibility for the entire team.", "Sara: Remember the pairing: Verantwortung ÜBERNEHMEN!", WordVisualKey.OFFICE_MEETING),
            LearnWordSlide("b2_1_frist", Speaker.HERR_WEBER, "Frist", WordGender.DIE, "die Fristen", "deadline", "Die Frist für das Angebot läuft am Montag ab.", "The deadline for the offer expires on Monday.", "Herr Weber: 'eine Frist einhalten' = to meet a deadline!", WordVisualKey.PUNCTUAL_WATCH)
        ),
        grammarTip = ShortGrammarTip(
            id = "b2_1_tip_nvv",
            speaker = Speaker.SARA,
            title = "Nomen-Verb-Verbindungen & Konjunktiv II Vergangenheit",
            oneLineIdeaRomanUrdu = "Replace simple verbs with professional noun+verb phrases, and express past wishes or regrets with 'hätte/wäre + Partizip II'.",
            formula = "eine Entscheidung treffen  •  in Betracht ziehen  •  Ich hätte das früher gesagt.",
            examples = listOf(
                GrammarExample("Wir sollten dieses Angebot in Betracht ziehen.", "in Betracht ziehen", "We should consider this offer."),
                GrammarExample("Hätte ich mehr Zeit gehabt, hätte ich es geprüft.", "Hätte ... gehabt", "If I had had more time, I would have checked it."),
                GrammarExample("Ohne Ihre Hilfe wäre der Termin gescheitert.", "wäre ... gescheitert", "Without your help, the deadline would have failed.")
            ),
            commonMistakeRomanUrdu = "Wrong: 'eine Entscheidung machen'.  •  Right: 'eine Entscheidung TREFFEN'!"
        ),
        dialogueTitle = "B2 Contract Negotiation",
        dialogueLines = listOf(
            DialogueLine(Speaker.HERR_WEBER, "Vielen Dank, Ali. Könnten wir die Lieferfrist um eine Woche verlängern?", "Thank you, Ali. Could we extend the delivery deadline by one week?"),
            DialogueLine(Speaker.ALI, "Ich würde gern einen Kompromiss eingehen: drei zusätzliche Tage statt sieben.", "I would gladly make a compromise: three extra days instead of seven."),
            DialogueLine(Speaker.HERR_WEBER, "Das ziehen wir gern in Betracht. Hätten wir früher gesprochen, wäre es einfacher gewesen.", "We will gladly consider that. If we had spoken earlier, it would have been easier."),
            DialogueLine(Speaker.ALI, "Einverstanden! Für weitere Rückfragen stehe ich Ihnen selbstverständlich zur Verfügung.", "Agreed! I am of course available for any further questions.")
        ),
        practiceDrills = listOf(
            PracticeDrill.ListenAndChoose("b2_1_p_l1", WeakSkillTag.HOEREN, Speaker.HERR_WEBER, "Wir müssen die Frist unbedingt einhalten.", "What is Herr Weber emphasizing?", listOf("We must meet the deadline", "Cancel the meeting", "Take a vacation"), 0, "'die Frist einhalten' = meet the deadline!"),
            PracticeDrill.TapTheWords("b2_1_p_t1", WeakSkillTag.GRAMMAR, Speaker.SARA, "Build the B2 noun-verb combo: 'to make a decision'", listOf("eine", "Entscheidung", "treffen"), listOf("treffen", "eine", "Entscheidung", "machen"), "Always 'eine Entscheidung TREFFEN' — not 'machen'!"),
            PracticeDrill.MatchingPairs("b2_1_p_m1", WeakSkillTag.VOCAB, Speaker.HERR_WEBER, "Match the B2 business combos:", listOf("Verhandlungen führen" to "to negotiate", "einen Kompromiss eingehen" to "to compromise", "die Frist einhalten" to "to meet a deadline", "zur Verfügung stehen" to "to be available"), "Excellent! These phrases elevate your B2 writing immediately."),
            PracticeDrill.RepeatAfterCharacter("b2_1_p_s1", WeakSkillTag.SPRECHEN, Speaker.ALI, "Für Rückfragen stehe ich Ihnen jederzeit zur Verfügung.", "I am available anytime for follow-up questions.", "'Verfügung' = Fer-fue-gung."),
            PracticeDrill.ListenAndChoose("b2_1_p_l2", WeakSkillTag.HOEREN, Speaker.SARA, "Hätte er sich besser vorbereitet, wäre das Gespräch gelungen.", "What does this sentence express?", listOf("An unreal past / regret", "A future plan", "A daily routine"), 0, "'Hätte ... vorbereitet, wäre ... gelungen' = past Konjunktiv II!")
        ),
        testSetA = listOf(
            ChapterTestItem.ListeningMcq("b2_1_ta_h1", speaker = Speaker.HERR_WEBER, audioGerman = "Die Abteilung hat sich entschieden, das Projekt in Angriff zu nehmen.", promptRomanUrdu = "Listening: What did the department decide?", options = listOf("To tackle/start the project", "To close the project", "To move the office"), correctIndex = 0, explanationRomanUrdu = "'in Angriff nehmen' = to actively start/tackle a task!"),
            ChapterTestItem.ListeningMcq("b2_1_ta_h2", speaker = Speaker.SARA, audioGerman = "Wäre der Zug pünktlich gewesen, hätte ich das Meeting erreicht.", promptRomanUrdu = "Listening: Did Sara reach the meeting on time?", options = listOf("No, the train was late", "Yes, 10 minutes early", "There was no meeting"), correctIndex = 0, explanationRomanUrdu = "Unreal past (Konjunktiv II): the train was late so she missed it."),
            ChapterTestItem.SpeakingPromptItem("b2_1_ta_s1", speaker = Speaker.HERR_WEBER, targetGerman = "Wir sollten einen fairen Kompromiss finden.", romanUrduMeaning = "We should find a fair compromise.", pronunciationTip = "'Kompromiss' = Kom-pro-miss."),
            ChapterTestItem.ReadingMcq("b2_1_ta_l1", speaker = Speaker.ALI, passageGerman = "Erfolgreiche Verhandlungen basieren nicht auf Druck, sondern auf gegenseitigem Respekt, klarer Vorbereitung und der Bereitschaft, Kompromisse einzugehen.", promptRomanUrdu = "Reading: What are successful negotiations built on?", options = listOf("Mutual respect, preparation, and willingness to compromise", "Pressure alone", "Staying silent"), correctIndex = 0, explanationRomanUrdu = "'gegenseitigem Respekt, klarer Vorbereitung und Bereitschaft zu Kompromissen'."),
            ChapterTestItem.WritingPromptItem("b2_1_ta_w1", speaker = Speaker.SARA, promptRomanUrdu = "Writing: Write a B2 noun-verb phrase ('Entscheidung treffen', 'zur Verfügung stehen', or 'Kompromiss eingehen').", hintRomanUrdu = "Include 'entscheidung/verfügung/kompromiss/verantwortung' plus its matching verb (min 5 words).", requiredKeywordsAnyGroup = listOf(listOf("entscheidung", "verfügung", "verfuegung", "kompromiss", "verantwortung"), listOf("treffen", "stehen", "stehe", "eingehen", "übernehmen", "uebernehmen", "gefunden")), minWords = 5, sampleAnswerGerman = "Wir müssen heute eine klare Entscheidung treffen.", explanationRomanUrdu = "Nomen-Verb-Verbindungen are a strong B2 exam marker!")
        ),
        testSetB = listOf(
            ChapterTestItem.ListeningMcq("b2_1_tb_h1", speaker = Speaker.ALI, audioGerman = "Diese Lösung kommt für unser Budget leider nicht in Frage.", promptRomanUrdu = "Listening: What does the speaker say about this solution for the budget?", options = listOf("It is out of the question", "It is perfect", "It is free"), correctIndex = 0, explanationRomanUrdu = "'kommt nicht in Frage' = out of the question / impossible."),
            ChapterTestItem.ListeningMcq("b2_1_tb_h2", speaker = Speaker.HERR_WEBER, audioGerman = "Ich hätte den Vertrag sorgfältiger lesen sollen.", promptRomanUrdu = "Listening: What does Herr Weber regret?", options = listOf("He should have read the contract more carefully", "The tea was cold", "His phone died"), correctIndex = 0, explanationRomanUrdu = "'hätte ... lesen sollen' = past regret!"),
            ChapterTestItem.SpeakingPromptItem("b2_1_tb_s1", speaker = Speaker.ALI, targetGerman = "Ich übernehme gern die Verantwortung für diese Aufgabe.", romanUrduMeaning = "I gladly take responsibility for this task.", pronunciationTip = "'Verantwortung' = Fer-ant-vor-tung."),
            ChapterTestItem.ReadingMcq("b2_1_tb_l1", speaker = Speaker.SARA, passageGerman = "Sollte die Frist nicht eingehalten werden können, bitten wir um eine rechtzeitige schriftliche Benachrichtigung.", promptRomanUrdu = "Reading: What should you do if a deadline might be missed?", options = listOf("Send a timely written notice", "Say nothing", "Turn off your phone"), correctIndex = 0, explanationRomanUrdu = "'rechtzeitige schriftliche Benachrichtigung' = timely written notice."),
            ChapterTestItem.WritingPromptItem("b2_1_tb_w1", speaker = Speaker.SARA, promptRomanUrdu = "Writing: Write an unreal past sentence using 'hätte/wäre + Partizip II'.", hintRomanUrdu = "Include 'hätte/wäre' and a subject like 'ich/wir' (min 5 words).", requiredKeywordsAnyGroup = listOf(listOf("hätte", "haette", "wäre", "waere"), listOf("ich", "wir", "es", "er", "sie")), minWords = 5, sampleAnswerGerman = "Ich hätte früher mit dem Lernen beginnen sollen.", explanationRomanUrdu = "Past Konjunktiv II = hätte/wäre + Partizip II!")
        ),
        reLessonsByTag = mapOf(
            WeakSkillTag.GRAMMAR to ReLessonCard(WeakSkillTag.GRAMMAR, Speaker.SARA, "NVV & Past Konjunktiv Quick Fix", "Entscheidung TREFFEN, Verantwortung ÜBERNEHMEN, zur Verfügung STEHEN. Past wish: hätte + Partizip II!", listOf(GrammarExample("Wir ziehen den Vorschlag in Betracht.", "in Betracht ziehen", "We are considering the proposal.")), "Learn NVV pairs as whole chunks!"),
            WeakSkillTag.HOEREN to ReLessonCard(WeakSkillTag.HOEREN, Speaker.HERR_WEBER, "Listening Quick Fix: Business Idioms", "'in Angriff nehmen' = start, 'kommt nicht in Frage' = out of the question.", listOf(GrammarExample("Das steht außer Frage.", "außer Frage", "That is beyond question.")), "Listen for the full phrase meaning."),
            WeakSkillTag.LESEN to ReLessonCard(WeakSkillTag.LESEN, Speaker.SARA, "Reading Quick Fix: Formal Notices", "'Sollte ...' at the start of a sentence is the formal version of 'Wenn ...'!", listOf(GrammarExample("Sollten Fragen auftreten, melden Sie sich.", "Sollten = Wenn", "Should questions arise, please contact us.")), "Very common in B2 contracts."),
            WeakSkillTag.SCHREIBEN to ReLessonCard(WeakSkillTag.SCHREIBEN, Speaker.SARA, "Writing Quick Fix: Email Tone", "Use 'Könnten wir...' or 'Ich bitte um...' instead of direct commands.", listOf(GrammarExample("Ich bitte um eine kurze Rückmeldung.", "Rückmeldung", "I kindly ask for a brief reply.")), "Keep emails formal and solution-focused."),
            WeakSkillTag.SPRECHEN to ReLessonCard(WeakSkillTag.SPRECHEN, Speaker.ALI, "Speaking Quick Fix: Negotiation Flow", "'Ich verstehe Ihren Punkt, jedoch ...' is a polite counter-argument!", listOf(GrammarExample("Wäre ein Treffen am Donnerstag möglich?", "Wäre ... möglich?", "Would a meeting on Thursday be possible?")), "Skip without penalty anytime."),
            WeakSkillTag.VOCAB to ReLessonCard(WeakSkillTag.VOCAB, Speaker.SARA, "Vocabulary Quick Fix: Business B2", "die Verhandlung, der Kompromiss, die Frist, die Verantwortung, zur Verfügung stehen.", listOf(GrammarExample("Die Frist wurde verlängert.", "verlängert", "The deadline was extended.")), "Practice 2 short formal emails daily!")
        )
    )
}
