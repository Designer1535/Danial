package com.example.data.course.units

import com.example.data.course.*

object UnitB1_6ChapterFlowData {
    val content = ChapterFlowContent(
        unitId = "B1_6",
        code = "B1-6",
        titleGerman = "Goethe B1 Prüfungstraining",
        subtitleRomanUrdu = "Exam strategies and final Goethe B1 revision",
        nextUnitTitle = "B2-1: Beruf & Verhandlungen",
        learnWords = listOf(
            LearnWordSlide("b1_6_pruefung", Speaker.SARA, "Prüfung", WordGender.DIE, "die Prüfungen", "exam", "Die Goethe-B1-Prüfung hat vier Module.", "The Goethe B1 exam has four modules.", "Sara: Listening, Reading, Writing, Speaking — each module passes at 60%!", WordVisualKey.BOOK_QUESTION),
            LearnWordSlide("b1_6_zeitmanagement", Speaker.HERR_WEBER, "Zeitmanagement", WordGender.DAS, "", "time management", "Gutes Zeitmanagement hilft besonders beim Lesen.", "Good time management helps especially with reading.", "Herr Weber: Don't get stuck on one question — move on and come back later!", WordVisualKey.PUNCTUAL_WATCH),
            LearnWordSlide("b1_6_anrede", Speaker.SARA, "Anrede", WordGender.DIE, "die Anreden", "greeting / salutation", "Achten Sie in E-Mails auf die richtige Anrede.", "Pay attention to the right greeting in emails.", "Sara: Friend = 'Lieber Ali,', Boss/Office = 'Sehr geehrter Herr Weber,'!", WordVisualKey.WORK_EMAIL),
            LearnWordSlide("b1_6_schluesselwort", Speaker.ALI, "Schlüsselwort", WordGender.DAS, "die Schlüsselwörter", "keyword", "Markieren Sie vor dem Hören jedes Schlüsselwort.", "Underline every keyword before listening.", "Ali: You don't need every single word — catch the key points!", WordVisualKey.BOOK_QUESTION),
            LearnWordSlide("b1_6_hoerpausen", Speaker.SARA, "Pause", WordGender.DIE, "die Pausen", "pause / break", "Nutzen Sie jede Pause, um die nächste Aufgabe zu lesen.", "Use every pause to read the next question.", "Sara: This trick saves the most points in Goethe Listening!", WordVisualKey.PUNCTUAL_WATCH),
            LearnWordSlide("b1_6_zertifikat", Speaker.HERR_WEBER, "Zertifikat", WordGender.DAS, "die Zertifikate", "certificate", "Nach dem Bestehen erhalten Sie Ihr offizielles Zertifikat.", "After passing, you receive your official certificate.", "Herr Weber: After B1, we move straight into Goethe B2!", WordVisualKey.MAP_COMPASS)
        ),
        grammarTip = ShortGrammarTip(
            id = "b1_6_tip_exam",
            speaker = Speaker.SARA,
            title = "Goethe B1 Golden Checklist (4 Modules)",
            oneLineIdeaRomanUrdu = "Passing the exam doesn't need perfect German — it needs CLEAR structure, connectors, and answering every bullet point!",
            formula = "Lesen (65 min) • Hören (40 min) • Schreiben (60 min) • Sprechen (15 min)",
            examples = listOf(
                GrammarExample("Deshalb kann ich leider nicht teilnehmen.", "Deshalb kann", "Therefore I unfortunately cannot attend."),
                GrammarExample("Obwohl es schwer war, habe ich bestanden.", "Obwohl ... war", "Although it was hard, I passed."),
                GrammarExample("Vielen Dank im Voraus für Ihre Antwort.", "im Voraus", "Thank you in advance for your reply.")
            ),
            commonMistakeRomanUrdu = "Wrong: Skipping a bullet point in the task.  •  Right: Write 2–3 lines for every bullet point!"
        ),
        dialogueTitle = "One Day Before the B1 Exam",
        dialogueLines = listOf(
            DialogueLine(Speaker.ALI, "Sara, morgen ist die B1-Prüfung! Ich bin ein bisschen nervös.", "Sara, the B1 exam is tomorrow! I am a little nervous."),
            DialogueLine(Speaker.SARA, "Das ist ganz normal! Du hast alle Themen geübt und kannst sicher sprechen.", "That's totally normal! You practiced every topic and can speak confidently."),
            DialogueLine(Speaker.HERR_WEBER, "Vergessen Sie nicht, vor dem Schreiben alle Punkte zu prüfen und klar zu gliedern.", "Don't forget to check every bullet point and organize your writing clearly."),
            DialogueLine(Speaker.ALI, "Danke euch beiden! Nach B1 werde ich direkt mit B2 weitermachen.", "Thanks to both of you! After B1 I'll move straight on to B2.")
        ),
        practiceDrills = listOf(
            PracticeDrill.ListenAndChoose("b1_6_p_l1", WeakSkillTag.HOEREN, Speaker.SARA, "Die Leseverstehen-Prüfung dauert fünfundsechzig Minuten.", "How long is the Reading module?", listOf("65 minutes", "35 minutes", "90 minutes"), 0, "'fünfundsechzig' = 65 minutes!"),
            PracticeDrill.TapTheWords("b1_6_p_t1", WeakSkillTag.GRAMMAR, Speaker.SARA, "Build the formal email closing:", listOf("Vielen", "Dank", "im", "Voraus"), listOf("Voraus", "im", "Dank", "Vielen", "bitte"), "'Vielen Dank im Voraus' = thank you in advance!"),
            PracticeDrill.MatchingPairs("b1_6_p_m1", WeakSkillTag.VOCAB, Speaker.HERR_WEBER, "Match the exam words:", listOf("die Prüfung" to "exam", "das Schlüsselwort" to "keyword", "die Anrede" to "greeting", "das Zertifikat" to "certificate"), "Solid B1 revision — now try the mock exam tab too!"),
            PracticeDrill.RepeatAfterCharacter("b1_6_p_s1", WeakSkillTag.SPRECHEN, Speaker.ALI, "Ich bin gut vorbereitet und schaffe das!", "I am well prepared and I can do this!", "Speak with confidence — examiners value fluency and energy!"),
            PracticeDrill.ListenAndChoose("b1_6_p_l2", WeakSkillTag.HOEREN, Speaker.HERR_WEBER, "Bitte schreiben Sie mindestens achtzig Wörter.", "How many words should you write at minimum?", listOf("80 words", "18 words", "180 words"), 0, "'achtzig' = 80 words!")
        ),
        testSetA = listOf(
            ChapterTestItem.ListeningMcq("b1_6_ta_h1", speaker = Speaker.SARA, audioGerman = "Jedes Modul gilt ab sechzig Prozent als bestanden.", promptRomanUrdu = "Listening: What score passes each Goethe B1 module?", options = listOf("50%", "60%", "85%"), correctIndex = 1, explanationRomanUrdu = "'ab sechzig Prozent' = 60% to pass!"),
            ChapterTestItem.ListeningMcq("b1_6_ta_h2", speaker = Speaker.ALI, audioGerman = "Im Schreiben Teil eins schreibst du eine E-Mail an einen Freund.", promptRomanUrdu = "Listening: What kind of text is Writing Part 1?", options = listOf("Informal email to a friend", "Newspaper article", "Contract"), correctIndex = 0, explanationRomanUrdu = "'E-Mail an einen Freund' = informal (du)!"),
            ChapterTestItem.SpeakingPromptItem("b1_6_ta_s1", speaker = Speaker.ALI, targetGerman = "Vielen Dank im Voraus für Ihre schnelle Antwort.", romanUrduMeaning = "Thank you in advance for your quick reply.", pronunciationTip = "'Voraus' = For-aus."),
            ChapterTestItem.ReadingMcq("b1_6_ta_l1", speaker = Speaker.HERR_WEBER, passageGerman = "Prüfungshinweis: Lesen Sie zuerst die Fragen, markieren Sie wichtige Wörter und suchen Sie erst dann die passenden Stellen im Text.", promptRomanUrdu = "Reading: According to the tip, what should you read first?", options = listOf("The questions (Fragen)", "A dictionary", "The last page"), correctIndex = 0, explanationRomanUrdu = "'Lesen Sie zuerst die Fragen' = read the questions first!"),
            ChapterTestItem.WritingPromptItem("b1_6_ta_w1", speaker = Speaker.SARA, promptRomanUrdu = "Writing: Write a short formal email opening and closing ('Sehr geehrte...' / 'Mit freundlichen Grüßen').", hintRomanUrdu = "Include 'sehr/guten', 'dank/danke/bitte', and 'grüßen' (min 5 words).", requiredKeywordsAnyGroup = listOf(listOf("sehr", "guten", "liebe", "lieber"), listOf("dank", "danke", "bitte", "möchte", "moechte"), listOf("grüßen", "gruessen", "grüße", "gruesse")), minWords = 5, sampleAnswerGerman = "Sehr geehrter Herr Weber, vielen Dank für die E-Mail. Mit freundlichen Grüßen.", explanationRomanUrdu = "Greeting + message + closing = full format marks!")
        ),
        testSetB = listOf(
            ChapterTestItem.ListeningMcq("b1_6_tb_h1", speaker = Speaker.HERR_WEBER, audioGerman = "Denken Sie an Ihren Reisepass oder Personalausweis am Prüfungstag.", promptRomanUrdu = "Listening: What must you bring on exam day?", options = listOf("Passport or ID card", "Laptop", "Umbrella"), correctIndex = 0, explanationRomanUrdu = "'Reisepass oder Personalausweis' = valid ID is required!"),
            ChapterTestItem.ListeningMcq("b1_6_tb_h2", speaker = Speaker.SARA, audioGerman = "Im Sprechen Teil drei reagiert man spontan auf Fragen des Prüfers.", promptRomanUrdu = "Listening: What happens at the end of Speaking?", options = listOf("Spontaneous Q&A", "Only writing", "Silent reading"), correctIndex = 0, explanationRomanUrdu = "'spontan auf Fragen' = spontaneous questions & answers!"),
            ChapterTestItem.SpeakingPromptItem("b1_6_tb_s1", speaker = Speaker.SARA, targetGerman = "Darf ich kurz nachfragen, wie Sie das meinen?", romanUrduMeaning = "May I briefly ask what you mean by that?", pronunciationTip = "A polite line to use if you didn't catch a question!"),
            ChapterTestItem.ReadingMcq("b1_6_tb_l1", speaker = Speaker.ALI, passageGerman = "Wer bei der Prüfung einen Fehler bemerkt, sollte nicht in Panik geraten. Eine kurze Selbstkorrektur wird von den Prüfern sogar positiv bewertet.", promptRomanUrdu = "Reading: What should you do if you notice a mistake while speaking?", options = listOf("Stay calm and correct yourself", "Stop talking", "Leave the room"), correctIndex = 0, explanationRomanUrdu = "'Selbstkorrektur wird positiv bewertet' = self-correction is viewed positively!"),
            ChapterTestItem.WritingPromptItem("b1_6_tb_w1", speaker = Speaker.SARA, promptRomanUrdu = "Writing: Write a short reflection on why you learn German.", hintRomanUrdu = "Include 'ich', 'deutsch', and 'weil/um/b2' (min 5 words).", requiredKeywordsAnyGroup = listOf(listOf("ich"), listOf("deutsch"), listOf("weil", "um", "b1", "b2", "lernen", "arbeiten")), minWords = 5, sampleAnswerGerman = "Ich lerne Deutsch, weil ich B2 bestehen möchte.", explanationRomanUrdu = "Congratulations! You are ready for Goethe B2!")
        ),
        reLessonsByTag = mapOf(
            WeakSkillTag.GRAMMAR to ReLessonCard(WeakSkillTag.GRAMMAR, Speaker.SARA, "B1 Final Grammar Checklist", "Position 2 = conjugated verb; weil/dass/wenn/obwohl/als = verb END; Passiv = werden + Partizip II.", listOf(GrammarExample("Obwohl ich müde bin, lerne ich weiter.", "Obwohl ... bin", "Although I am tired, I keep studying.")), "Check verb positions before finishing any email!"),
            WeakSkillTag.HOEREN to ReLessonCard(WeakSkillTag.HOEREN, Speaker.ALI, "Listening Quick Fix: Exam Tricks", "Watch numbers: achtzig (80) vs achtzehn (18), sechzig (60) vs sechzehn (16).", listOf(GrammarExample("Hören dauert vierzig Minuten.", "vierzig = 40", "Listening lasts 40 minutes.")), "Read the next questions during pauses!"),
            WeakSkillTag.LESEN to ReLessonCard(WeakSkillTag.LESEN, Speaker.SARA, "Reading Quick Fix: Time & Focus", "Underline keywords and watch out for traps like 'nur', 'nicht', and 'erst'.", listOf(GrammarExample("Das Angebot gilt erst ab Montag.", "erst ab Montag", "The offer only starts on Monday.")), "Questions first, text second!"),
            WeakSkillTag.SCHREIBEN to ReLessonCard(WeakSkillTag.SCHREIBEN, Speaker.SARA, "Writing Quick Fix: 4 Steps", "1) Greeting, 2) Every bullet point, 3) Connectors (deshalb/obwohl), 4) Closing.", listOf(GrammarExample("Ich freue mich auf deine Antwort.", "deine Antwort", "I look forward to your reply.")), "Informal = dein/du, Formal = Ihr/Sie."),
            WeakSkillTag.SPRECHEN to ReLessonCard(WeakSkillTag.SPRECHEN, Speaker.ALI, "Speaking Quick Fix: Don't Freeze", "If you forget a word, explain it in simpler German — much better than staying silent!", listOf(GrammarExample("Ich meine damit, dass es wichtig ist.", "Ich meine damit", "What I mean is that it's important.")), "Skip without penalty."),
            WeakSkillTag.VOCAB to ReLessonCard(WeakSkillTag.VOCAB, Speaker.SARA, "Vocabulary Quick Fix: B1 Core", "die Prüfung, das Schlüsselwort, die Anrede, das Zertifikat, das Zeitmanagement.", listOf(GrammarExample("Herzlichen Glückwunsch zur bestandenen Prüfung!", "Glückwunsch", "Congratulations on passing the exam!")), "Now B2 awaits!")
        )
    )
}
