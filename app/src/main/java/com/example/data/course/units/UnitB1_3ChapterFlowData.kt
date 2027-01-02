package com.example.data.course.units

import com.example.data.course.*

object UnitB1_3ChapterFlowData {
    val content = ChapterFlowContent(
        unitId = "B1_3",
        code = "B1-3",
        titleGerman = "Gesellschaft & Beziehungen",
        subtitleRomanUrdu = "Giving advice, polite requests, and relationships",
        nextUnitTitle = "B1-4: Bewerbung & Interview",
        learnWords = listOf(
            LearnWordSlide("b1_3_freundschaft", Speaker.ALI, "Freundschaft", WordGender.DIE, "die Freundschaften", "friendship", "Echte Freundschaft bedeutet Vertrauen.", "True friendship means trust.", "Ali: All nouns ending in '-schaft' use the article 'DIE'!", WordVisualKey.OFFICE_MEETING),
            LearnWordSlide("b1_3_vertrauen", Speaker.SARA, "Vertrauen", WordGender.DAS, "", "trust", "In einer Beziehung ist Vertrauen am wichtigsten.", "In a relationship, trust is most important.", "Sara: 'jemandem vertrauen' = to trust someone (takes Dativ!).", WordVisualKey.HOME_KEY),
            LearnWordSlide("b1_3_nachbar", Speaker.HERR_WEBER, "Nachbar", WordGender.DER, "die Nachbarn", "neighbor", "Der Nachbar, der oben wohnt, ist sehr hilfsbereit.", "The neighbor who lives upstairs is very helpful.", "Herr Weber: Relative pronouns 'der, die, das' connect extra detail about a noun!", WordVisualKey.HOME_KEY),
            LearnWordSlide("b1_3_hoeflich", Speaker.SARA, "höflich", WordGender.NONE, "", "polite", "Mit 'Könnten Sie bitte...' klingt jede Bitte höflich.", "Every request sounds polite with 'Könnten Sie bitte...'.", "Sara: Konjunktiv II (würde / könnte / hätte) always sounds softer and politer!", WordVisualKey.COFFEE_BREAKFAST),
            LearnWordSlide("b1_3_streit", Speaker.ALI, "Streit", WordGender.DER, "", "argument / fight", "Nach einem Streit sollte man ruhig darüber sprechen.", "After an argument, you should talk about it calmly.", "Ali: 'sich versöhnen' = to make up / reconcile!", WordVisualKey.BOOK_QUESTION),
            LearnWordSlide("b1_3_unterstuetzen", Speaker.HERR_WEBER, "unterstützen", WordGender.NONE, "", "to support", "Gute Freunde unterstützen einander in schweren Zeiten.", "Good friends support each other in hard times.", "Herr Weber: 'unterstützen' takes Akkusativ (ich unterstütze DICH).", WordVisualKey.OFFICE_MEETING)
        ),
        grammarTip = ShortGrammarTip(
            id = "b1_3_tip_relativ",
            speaker = Speaker.SARA,
            title = "Relativsätze (der/die/das) & Konjunktiv II",
            oneLineIdeaRomanUrdu = "Add extra info about a person or thing with 'der/die/das' + verb at the END. For polite requests or wishes, use 'könnte / würde / hätte / wäre'.",
            formula = "Der Kollege, der mir hilft, ...   •   Könnten Sie bitte ... ?   •   Ich würde gern ...",
            examples = listOf(
                GrammarExample("Die Frau, die dort sitzt, ist meine Lehrerin.", "die ... sitzt", "The woman who is sitting there is my teacher."),
                GrammarExample("Könnten Sie das bitte wiederholen?", "Könnten ... wiederholen", "Could you please repeat that?"),
                GrammarExample("Ich hätte gern mehr Freizeit.", "hätte gern", "I would like to have more free time.")
            ),
            commonMistakeRomanUrdu = "Always add commas around a relative clause and send its verb to the very END!"
        ),
        dialogueTitle = "Ali and Sara's Polite Request",
        dialogueLines = listOf(
            DialogueLine(Speaker.ALI, "Entschuldigung, Sara! Hättest du heute Abend kurz Zeit für mich?", "Excuse me, Sara! Would you have a moment for me tonight?"),
            DialogueLine(Speaker.SARA, "Ja klar! Was ist denn los?", "Yes of course! What's going on?"),
            DialogueLine(Speaker.ALI, "Der Nachbar, der neben mir wohnt, hat mich zu einer Party eingeladen.", "The neighbor who lives next to me invited me to a party."),
            DialogueLine(Speaker.SARA, "Wie schön! Wenn ich du wäre, würde ich etwas Kleines mitbringen.", "How nice! If I were you, I would bring a small gift.")
        ),
        practiceDrills = listOf(
            PracticeDrill.ListenAndChoose("b1_3_p_l1", WeakSkillTag.HOEREN, Speaker.SARA, "Könnten Sie bitte etwas langsamer sprechen?", "What is the tone of this sentence?", listOf("Very polite (höflich)", "Angry", "Joking"), 0, "'Könnten Sie bitte...' is a very polite request!"),
            PracticeDrill.TapTheWords("b1_3_p_t1", WeakSkillTag.GRAMMAR, Speaker.SARA, "Build the phrase: 'If I were you...'", listOf("Wenn", "ich", "du", "wäre"), listOf("wäre", "ich", "Wenn", "du", "bin"), "Use 'wäre' (Konjunktiv II) for unreal wishes!"),
            PracticeDrill.MatchingPairs("b1_3_p_m1", WeakSkillTag.VOCAB, Speaker.ALI, "Match the relationship words:", listOf("das Vertrauen" to "trust", "der Nachbar" to "neighbor", "höflich" to "polite", "unterstützen" to "to support"), "Well done! These words make B1 dialogues feel natural."),
            PracticeDrill.RepeatAfterCharacter("b1_3_p_s1", WeakSkillTag.SPRECHEN, Speaker.ALI, "Würdest du mir bitte das Salz geben?", "Would you please pass me the salt?", "Pronounce the 'ü' in 'Würdest' clearly!"),
            PracticeDrill.ListenAndChoose("b1_3_p_l2", WeakSkillTag.HOEREN, Speaker.HERR_WEBER, "Das ist der Kollege, der das Projekt geleitet hat.", "Who is this sentence about?", listOf("The colleague who led the project", "A new customer", "The boss's son"), 0, "'der das Projekt geleitet hat' is a relative clause!")
        ),
        testSetA = listOf(
            ChapterTestItem.ListeningMcq("b1_3_ta_h1", speaker = Speaker.SARA, audioGerman = "Wenn ich mehr Zeit hätte, würde ich ein Instrument lernen.", promptRomanUrdu = "Listening: What would Sara do if she had more time?", options = listOf("Learn a musical instrument", "Sleep more", "Go shopping"), correctIndex = 0, explanationRomanUrdu = "'ein Instrument lernen' = learn an instrument."),
            ChapterTestItem.ListeningMcq("b1_3_ta_h2", speaker = Speaker.ALI, audioGerman = "Meine Nachbarin, die aus Spanien kommt, kocht wunderbar.", promptRomanUrdu = "Listening: Where is Ali's neighbor from?", options = listOf("Spain", "Italy", "France"), correctIndex = 0, explanationRomanUrdu = "'die aus Spanien kommt' = from Spain!"),
            ChapterTestItem.SpeakingPromptItem("b1_3_ta_s1", speaker = Speaker.SARA, targetGerman = "Könnten wir uns morgen treffen?", romanUrduMeaning = "Could we meet tomorrow?", pronunciationTip = "'Könnten' = Koen-ten."),
            ChapterTestItem.ReadingMcq("b1_3_ta_l1", speaker = Speaker.HERR_WEBER, passageGerman = "In einer guten Nachbarschaft hilft man einander, respektiert die Ruhezeiten und klärt Probleme ruhig im Gespräch.", promptRomanUrdu = "Reading: How are problems solved in a good neighborhood?", options = listOf("By talking calmly", "By arguing immediately", "By moving out"), correctIndex = 0, explanationRomanUrdu = "'klärt Probleme ruhig im Gespräch' = calmly through conversation!"),
            ChapterTestItem.WritingPromptItem("b1_3_ta_w1", speaker = Speaker.SARA, promptRomanUrdu = "Writing: Write a polite request or wish using 'könnte', 'würde', or 'hätte'.", hintRomanUrdu = "Include 'könnte/könnten/würde/hätte/wäre' (min 4 words).", requiredKeywordsAnyGroup = listOf(listOf("könnte", "koennte", "könnten", "koennten", "würde", "wuerde", "hätte", "haette", "wäre", "waere"), listOf("ich", "sie", "du", "wir")), minWords = 4, sampleAnswerGerman = "Könnten Sie mir bitte helfen?", explanationRomanUrdu = "Konjunktiv II is the politest way to ask for help!")
        ),
        testSetB = listOf(
            ChapterTestItem.ListeningMcq("b1_3_tb_h1", speaker = Speaker.HERR_WEBER, audioGerman = "An Ihrer Stelle würde ich erst ruhig nachfragen.", promptRomanUrdu = "Listening: What advice did Herr Weber give?", options = listOf("Ask calmly first", "Delete the email right away", "Take a day off"), correctIndex = 0, explanationRomanUrdu = "'An Ihrer Stelle' = in your place."),
            ChapterTestItem.ListeningMcq("b1_3_tb_h2", speaker = Speaker.SARA, audioGerman = "Das Buch, das du mir empfohlen hast, ist spannend.", promptRomanUrdu = "Listening: How is the book?", options = listOf("Exciting (spannend)", "Boring", "Too long"), correctIndex = 0, explanationRomanUrdu = "'spannend' = exciting!"),
            ChapterTestItem.SpeakingPromptItem("b1_3_tb_s1", speaker = Speaker.ALI, targetGerman = "Ich hätte gern einen ruhigen Platz.", romanUrduMeaning = "I would like a quiet seat.", pronunciationTip = "'hätte' = hae-te."),
            ChapterTestItem.ReadingMcq("b1_3_tb_l1", speaker = Speaker.ALI, passageGerman = "Freundschaften ändern sich oft mit dem Alter. Doch Freunde, die ehrlich zueinander sind, bleiben meist ein Leben lang.", promptRomanUrdu = "Reading: Which friends usually stay for life?", options = listOf("Friends who are honest with each other", "Only rich friends", "Neighbors on the same street"), correctIndex = 0, explanationRomanUrdu = "'ehrlich zueinander sind' = honest with each other!"),
            ChapterTestItem.WritingPromptItem("b1_3_tb_w1", speaker = Speaker.SARA, promptRomanUrdu = "Writing: Write a short piece of advice ('Wenn ich du wäre, würde ich...').", hintRomanUrdu = "Include 'würde', 'sollte', or 'solltest' (min 5 words).", requiredKeywordsAnyGroup = listOf(listOf("würde", "wuerde", "sollte", "solltest"), listOf("ich", "du", "sie")), minWords = 5, sampleAnswerGerman = "An deiner Stelle würde ich ruhig sprechen.", explanationRomanUrdu = "Konjunktiv II keeps advice polite and professional!")
        ),
        reLessonsByTag = mapOf(
            WeakSkillTag.GRAMMAR to ReLessonCard(WeakSkillTag.GRAMMAR, Speaker.SARA, "Relative Clause & Konjunktiv II Quick Fix", "The gender of der/die/das matches the noun before it, and the verb goes at the END. Polite forms: könnte/würde/hätte.", listOf(GrammarExample("Der Mann, der lacht, ist nett.", "der ... lacht", "The man who is laughing is nice.")), "Always include commas!"),
            WeakSkillTag.HOEREN to ReLessonCard(WeakSkillTag.HOEREN, Speaker.ALI, "Listening Quick Fix: Polite Phrases", "'An Ihrer Stelle' = in your place, 'spannend' = exciting, 'ehrlich' = honest.", listOf(GrammarExample("Wären Sie so freundlich?", "Wären Sie", "Would you be so kind?")), "Listen carefully for umlaut vowels."),
            WeakSkillTag.LESEN to ReLessonCard(WeakSkillTag.LESEN, Speaker.SARA, "Reading Quick Fix: Neighbor Words", "'Ruhezeiten' = quiet hours, 'hilfsbereit' = helpful, 'vertrauen' = to trust.", listOf(GrammarExample("Sonntags gelten Ruhezeiten.", "Ruhezeiten", "Quiet hours apply on Sundays.")), "Read the second clause carefully."),
            WeakSkillTag.SCHREIBEN to ReLessonCard(WeakSkillTag.SCHREIBEN, Speaker.SARA, "Writing Quick Fix: Advice", "'Ich würde dir raten, ... zu + verb.'", listOf(GrammarExample("Könnten Sie mich zurückrufen?", "zurückrufen", "Could you call me back?")), "Polite requests earn bonus points in interviews."),
            WeakSkillTag.SPRECHEN to ReLessonCard(WeakSkillTag.SPRECHEN, Speaker.ALI, "Speaking Quick Fix: Umlauts", "Practice hätte, wäre, würde, könnte softly and clearly!", listOf(GrammarExample("Das wäre super!", "wäre", "That would be great!")), "Retry or skip with no penalty."),
            WeakSkillTag.VOCAB to ReLessonCard(WeakSkillTag.VOCAB, Speaker.SARA, "Vocabulary Quick Fix: Relationships", "die Freundschaft, das Vertrauen, der Nachbar, der Streit, unterstützen.", listOf(GrammarExample("Wir unterstützen uns immer.", "unterstützen", "We always support each other.")), "Nouns ending in '-schaft' are always DIE!")
        )
    )
}
