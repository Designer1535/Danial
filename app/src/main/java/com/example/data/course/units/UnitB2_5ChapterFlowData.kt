package com.example.data.course.units

import com.example.data.course.*

object UnitB2_5ChapterFlowData {
    val content = ChapterFlowContent(
        unitId = "B2_5",
        code = "B2-5",
        titleGerman = "Goethe B2 Prüfungstraining",
        subtitleRomanUrdu = "Full B2 exam strategies and final mock prep",
        nextUnitTitle = "Course Complete • Falcon Deutsch B2 Master!",
        learnWords = listOf(
            LearnWordSlide("b2_5_vortrag", Speaker.SARA, "Kurzvortrag", WordGender.DER, "die Kurzvorträge", "4-minute presentation", "Im B2-Sprechen halten Sie einen strukturierten Kurzvortrag.", "In B2 Speaking, you give a structured short presentation.", "Sara: Topic, options, pros/cons, and clear opinion — 4 minutes!", WordVisualKey.OFFICE_MEETING),
            LearnWordSlide("b2_5_diskussion", Speaker.ALI, "Diskussion", WordGender.DIE, "die Diskussionen", "discussion", "In Teil zwei führen Sie eine lebhafte Diskussion mit Ihrem Partner.", "In Part 2, you have a lively discussion with your partner.", "Ali: Don't just talk alone — respond to your partner ('Wie siehst du das?')!", WordVisualKey.OFFICE_MEETING),
            LearnWordSlide("b2_5_forumbeitrag", Speaker.HERR_WEBER, "Forumsbeitrag", WordGender.DER, "die Forumsbeiträge", "online forum essay", "Der Forumsbeitrag verlangt rund hundertfünfzig Wörter.", "The forum post requires around 150 words.", "Herr Weber: Use synonyms instead of repeating the same word!", WordVisualKey.WORK_EMAIL),
            LearnWordSlide("b2_5_synonym", Speaker.SARA, "Synonym", WordGender.DAS, "die Synonyme", "synonym", "Statt immer 'gut' zu schreiben, nutzen Sie 'sinnvoll' oder 'wirksam'.", "Instead of always writing 'gut', use 'sinnvoll' or 'wirksam'.", "Sara: Examiners award big bonus points for vocabulary range!", WordVisualKey.BOOK_QUESTION),
            LearnWordSlide("b2_5_ueberblick", Speaker.HERR_WEBER, "Überblick", WordGender.DER, "", "overview", "Skizzieren Sie zu Beginn einen kurzen Überblick über die Optionen.", "Give a brief overview of the options at the start.", "Herr Weber: Examiners instantly recognize a strong B2 speaker from this line!", WordVisualKey.MAP_COMPASS),
            LearnWordSlide("b2_5_meilenstein", Speaker.ALI, "Meilenstein", WordGender.DER, "die Meilensteine", "milestone", "Das Goethe-B2-Zertifikat ist ein echter Meilenstein!", "The Goethe B2 certificate is a true milestone!", "Ali: From A1 to B2 complete — everyone is proud of you!", WordVisualKey.PUNCTUAL_WATCH)
        ),
        grammarTip = ShortGrammarTip(
            id = "b2_5_tip_mastery",
            speaker = Speaker.SARA,
            title = "Goethe B2 Final Strategy (All 4 Modules)",
            oneLineIdeaRomanUrdu = "The secret to passing B2: varied connectors + noun-verb combos + passive substitutes + calm structured arguments!",
            formula = "Lesen (65 min) • Hören (40 min) • Schreiben (75 min) • Sprechen (15 min)",
            examples = listOf(
                GrammarExample("Zusammenfassend lässt sich festhalten, dass...", "lässt sich festhalten", "In summary, it can be stated that..."),
                GrammarExample("Infolgedessen empfehle ich eine klare Alternative.", "Infolgedessen", "Consequently, I recommend a clear alternative."),
                GrammarExample("Ich schätze Ihren Standpunkt, gebe jedoch zu bedenken...", "gebe zu bedenken", "I respect your view, but ask you to consider...")
            ),
            commonMistakeRomanUrdu = "Wrong: Repeating 'weil/aber' and the same sentence pattern.  •  Right: Mix in obwohl, trotzdem, indem, and wegen + Genitiv!"
        ),
        dialogueTitle = "B2 Graduation & Final Pep Talk",
        dialogueLines = listOf(
            DialogueLine(Speaker.SARA, "Ali, du hast den ganzen Weg von A1 bis Goethe B2 gemeistert!", "Ali, you mastered the whole journey from A1 to Goethe B2!"),
            DialogueLine(Speaker.HERR_WEBER, "Ihre Präsentationen, E-Mails und Verhandlungen klingen heute wirklich professionell.", "Your presentations, emails, and negotiations sound truly professional today."),
            DialogueLine(Speaker.ALI, "Vielen Dank euch beiden! Ohne tägliches Üben wäre das nie möglich gewesen.", "Thank you both! Without daily practice, this would never have been possible."),
            DialogueLine(Speaker.SARA, "Viel Erfolg bei der B2-Prüfung — zeig den Prüfern, wie sicher dein Deutsch ist!", "Best of luck on the B2 exam — show the examiners how confident your German is!")
        ),
        practiceDrills = listOf(
            PracticeDrill.ListenAndChoose("b2_5_p_l1", WeakSkillTag.HOEREN, Speaker.HERR_WEBER, "Das Schreiben-Modul der Goethe-B2-Prüfung dauert fünfundsiebzig Minuten.", "How long is the Goethe B2 Writing module?", listOf("75 minutes", "45 minutes", "30 minutes"), 0, "'fünfundsiebzig' = 75 minutes!"),
            PracticeDrill.TapTheWords("b2_5_p_t1", WeakSkillTag.GRAMMAR, Speaker.SARA, "Build the B2 presentation closing:", listOf("Vielen", "Dank", "für", "Ihre", "Aufmerksamkeit"), listOf("Aufmerksamkeit", "Ihre", "Dank", "für", "Vielen", "bitte"), "A strong, polite, classic B2 closing line!"),
            PracticeDrill.MatchingPairs("b2_5_p_m1", WeakSkillTag.VOCAB, Speaker.ALI, "Match the Goethe B2 synonyms:", listOf("gut" to "sinnvoll / wirksam", "sagen" to "betonen / erklären", "wichtig" to "entscheidend", "machen" to "durchführen"), "Great! Rich synonyms separate B2 from B1."),
            PracticeDrill.RepeatAfterCharacter("b2_5_p_s1", WeakSkillTag.SPRECHEN, Speaker.ALI, "Ich möchte zunächst mehrere Alternativen vorstellen.", "First, I would like to present several alternatives.", "'zunächst' = tsu-naechst."),
            PracticeDrill.ListenAndChoose("b2_5_p_l2", WeakSkillTag.HOEREN, Speaker.SARA, "In der Diskussion solltest du aktiv auf den Partner eingehen.", "What matters most in Speaking Part 2?", listOf("Responding actively to your partner", "Talking only by yourself", "Reading from notes"), 0, "'auf den Partner eingehen' = interact and respond!")
        ),
        testSetA = listOf(
            ChapterTestItem.ListeningMcq("b2_5_ta_h1", speaker = Speaker.SARA, audioGerman = "In Teil eins des Schreibens verfassen Sie einen Forumsbeitrag mit etwa hundertfünfzig Wörtern.", promptRomanUrdu = "Listening: About how long is the forum post?", options = listOf("About 150 words", "50 words", "500 words"), correctIndex = 0, explanationRomanUrdu = "'etwa hundertfünfzig Wörter' = ~150 words!"),
            ChapterTestItem.ListeningMcq("b2_5_ta_h2", speaker = Speaker.HERR_WEBER, audioGerman = "Nutzen Sie die letzten fünf Minuten, um Endungen und Kommas zu kontrollieren.", promptRomanUrdu = "Listening: What should you check in the final 5 minutes?", options = listOf("Endings and commas", "Turn off the clock", "Start a new essay"), correctIndex = 0, explanationRomanUrdu = "'Endungen und Kommas kontrollieren' = quick proofreading!"),
            ChapterTestItem.SpeakingPromptItem("b2_5_ta_s1", speaker = Speaker.ALI, targetGerman = "Ich gebe jedoch zu bedenken, dass das Zeit kostet.", romanUrduMeaning = "However, I would point out that this takes time.", pronunciationTip = "'bedenken' = be-den-ken."),
            ChapterTestItem.ReadingMcq("b2_5_ta_l1", speaker = Speaker.SARA, passageGerman = "Erfolgreiche B2-Teilnehmer überzeugen nicht durch fehlerfreie Perfektion, sondern durch flüssige Ausdrucksfähigkeit, passende Konnektoren und kluge Argumentation.", promptRomanUrdu = "Reading: What impresses B2 examiners the most?", options = listOf("Fluency, fitting connectors, and smart arguments", "Just talking fast", "Staying silent"), correctIndex = 0, explanationRomanUrdu = "'flüssige Ausdrucksfähigkeit, passende Konnektoren und kluge Argumentation'!"),
            ChapterTestItem.WritingPromptItem("b2_5_ta_w1", speaker = Speaker.SARA, promptRomanUrdu = "Writing: Write a final B2 mastery sentence (at least 1 B2 connector + conclusion).", hintRomanUrdu = "Include 'zusammenfassend/infolgedessen/trotz/indem/obwohl/jedoch/aufgrund' (min 6 words).", requiredKeywordsAnyGroup = listOf(listOf("zusammenfassend", "infolgedessen", "trotz", "indem", "obwohl", "jedoch", "aufgrund"), listOf("ich", "wir", "es", "man", "dass", "deutsch")), minWords = 6, sampleAnswerGerman = "Zusammenfassend lässt sich sagen, dass tägliches Üben zum B2-Erfolg führt.", explanationRomanUrdu = "Well done! The full A1 → Goethe B2 course is complete!")
        ),
        testSetB = listOf(
            ChapterTestItem.ListeningMcq("b2_5_tb_h1", speaker = Speaker.ALI, audioGerman = "Vermeiden Sie Wiederholungen, indem Sie gezielt Synonyme einsetzen.", promptRomanUrdu = "Listening: How can you avoid repetition?", options = listOf("By using targeted synonyms", "By writing only short words", "By leaving text blank"), correctIndex = 0, explanationRomanUrdu = "'gezielt Synonyme einsetzen'!"),
            ChapterTestItem.ListeningMcq("b2_5_tb_h2", speaker = Speaker.HERR_WEBER, audioGerman = "Nach bestandener Prüfung steht Ihnen die Tür zu Studium und Beruf offen.", promptRomanUrdu = "Listening: What benefit does passing B2 bring?", options = listOf("Opens doors to university and career", "Only a library card", "No benefit"), correctIndex = 0, explanationRomanUrdu = "'Studium und Beruf offen'!"),
            ChapterTestItem.SpeakingPromptItem("b2_5_tb_s1", speaker = Speaker.SARA, targetGerman = "Wie stehen Sie zu diesem Vorschlag?", romanUrduMeaning = "What is your view on this proposal?", pronunciationTip = "The classic B2 question to invite your partner's opinion!"),
            ChapterTestItem.ReadingMcq("b2_5_tb_l1", speaker = Speaker.ALI, passageGerman = "Während des Kurzvortrags sollte man frei sprechen und lediglich Stichworte als Gedächtnisstütze nutzen, anstatt ganze Sätze abzulesen.", promptRomanUrdu = "Reading: How should you use notes during a presentation?", options = listOf("Use only bullet keywords (Stichworte)", "Read a whole paragraph", "Never glance at notes"), correctIndex = 0, explanationRomanUrdu = "'lediglich Stichworte als Gedächtnisstütze'!"),
            ChapterTestItem.WritingPromptItem("b2_5_tb_w1", speaker = Speaker.SARA, promptRomanUrdu = "Writing: Write a short B2 victory message about what you can now do in German.", hintRomanUrdu = "Include 'ich', 'deutsch/b2/sprechen/schreiben', and 'kann/werde/möchte' (min 5 words).", requiredKeywordsAnyGroup = listOf(listOf("ich"), listOf("deutsch", "b2", "pruefung", "prüfung", "sprechen", "schreiben"), listOf("kann", "werde", "möchte", "moechte", "habe", "sicher")), minWords = 5, sampleAnswerGerman = "Ich kann jetzt sicher Deutsch auf B2-Niveau sprechen und schreiben.", explanationRomanUrdu = "Congratulations — Falcon Deutsch B2 Master!")
        ),
        reLessonsByTag = mapOf(
            WeakSkillTag.GRAMMAR to ReLessonCard(WeakSkillTag.GRAMMAR, Speaker.SARA, "B2 Master Grammar Recap", "1) NVV combos, 2) Passive substitutes (lässt sich / ist zu), 3) Konjunktiv I & II, 4) Genitiv connectors (trotz/wegen/aufgrund).", listOf(GrammarExample("Trotz hoher Anforderungen schaffte Ali die Prüfung.", "Trotz + Gen.", "Despite strict requirements, Ali passed the exam.")), "Grammar variety earns top B2 scores!"),
            WeakSkillTag.HOEREN to ReLessonCard(WeakSkillTag.HOEREN, Speaker.ALI, "Listening Quick Fix: Distractors", "B2 speakers often change their mind mid-sentence ('zuerst dachte ich..., aber dann...').", listOf(GrammarExample("Eigentlich wollte ich absagen, jedoch komme ich doch.", "doch", "Actually I wanted to cancel, yet I am coming after all.")), "Always listen to the very END of the sentence!"),
            WeakSkillTag.LESEN to ReLessonCard(WeakSkillTag.LESEN, Speaker.SARA, "Reading Quick Fix: Speed Reading", "The first and last line of each paragraph usually carry the main idea.", listOf(GrammarExample("Im Mittelpunkt steht die Frage nach Fairness.", "Im Mittelpunkt", "At the center stands the question of fairness.")), "Pace yourself: about 12 minutes per part!"),
            WeakSkillTag.SCHREIBEN to ReLessonCard(WeakSkillTag.SCHREIBEN, Speaker.SARA, "Writing Quick Fix: Proofread", "Last 5 min: 1) Verb position, 2) Capital nouns, 3) Commas before weil/dass/indem, 4) Noun genders.", listOf(GrammarExample("Ohne Zweifel lohnt sich diese Mühe.", "Ohne Zweifel", "Without a doubt, this effort pays off.")), "Synonyms = B2 gold!"),
            WeakSkillTag.SPRECHEN to ReLessonCard(WeakSkillTag.SPRECHEN, Speaker.ALI, "Speaking Quick Fix: Natural Flow", "Don't read full sentences from notes — glance at keywords and keep eye contact with your partner!", listOf(GrammarExample("Könnten Sie diesen Punkt kurz erläutern?", "erläutern", "Could you briefly explain this point?")), "Skip with no penalty anytime."),
            WeakSkillTag.VOCAB to ReLessonCard(WeakSkillTag.VOCAB, Speaker.SARA, "Vocabulary Quick Fix: B2 Upgrades", "gut→sinnvoll, machen→durchführen, sagen→betonen, Problem→Herausforderung.", listOf(GrammarExample("Diese Herausforderung meistern wir gemeinsam.", "Herausforderung", "We will master this challenge together.")), "Congratulations on completing Goethe B2!")
        )
    )
}
