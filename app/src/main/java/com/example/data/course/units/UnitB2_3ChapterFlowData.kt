package com.example.data.course.units

import com.example.data.course.*

object UnitB2_3ChapterFlowData {
    val content = ChapterFlowContent(
        unitId = "B2_3",
        code = "B2-3",
        titleGerman = "Gesellschaft & Kultur",
        subtitleRomanUrdu = "Media reports, news summaries, and cultural debates",
        nextUnitTitle = "B2-4: Argumentation & Schreiben",
        learnWords = listOf(
            LearnWordSlide("b2_3_bericht", Speaker.SARA, "Bericht", WordGender.DER, "die Berichte", "report", "Laut einem Bericht der Zeitung steigen die Mieten weiter.", "According to a newspaper report, rents continue to rise.", "Sara: 'Laut einem Bericht...' is a strong B2 opener!", WordVisualKey.HOBBY_MEDIA),
            LearnWordSlide("b2_3_integration", Speaker.ALI, "Integration", WordGender.DIE, "", "integration", "Sprachkurse spielen eine zentrale Rolle bei der Integration.", "Language courses play a central role in integration.", "Ali: 'eine Rolle spielen' = to play a role!", WordVisualKey.OFFICE_MEETING),
            LearnWordSlide("b2_3_vielfalt", Speaker.SARA, "Vielfalt", WordGender.DIE, "", "diversity", "Kulturelle Vielfalt bereichert jede moderne Gesellschaft.", "Cultural diversity enriches every modern society.", "Sara: 'vielfältig' = diverse!", WordVisualKey.MAP_COMPASS),
            LearnWordSlide("b2_3_angeblich", Speaker.HERR_WEBER, "angeblich", WordGender.NONE, "", "allegedly", "Er soll angeblich bereits eine neue Stelle gefunden haben.", "He has allegedly already found a new job.", "Herr Weber: Here 'sollen' doesn't mean duty — it means 'people say / rumored'!", WordVisualKey.BOOK_QUESTION),
            LearnWordSlide("b2_3_erkenntnis", Speaker.SARA, "Erkenntnis", WordGender.DIE, "die Erkenntnisse", "insight / finding", "Die Studie kam zu überraschenden Erkenntnissen.", "The study reached surprising findings.", "Sara: Gold vocabulary for B2 reading and writing!", WordVisualKey.BOOK_QUESTION),
            LearnWordSlide("b2_3_vorurteil", Speaker.ALI, "Vorurteil", WordGender.DAS, "die Vorurteile", "prejudice", "Durch persönlichen Kontakt lassen sich Vorurteile abbauen.", "Prejudices can be broken down through personal contact.", "Ali: 'Vorurteile abbauen' = to reduce/break down prejudices!", WordVisualKey.HOME_KEY)
        ),
        grammarTip = ShortGrammarTip(
            id = "b2_3_tip_konj1",
            speaker = Speaker.SARA,
            title = "Indirekte Rede (Konjunktiv I) & Subjektive Modalverben",
            oneLineIdeaRomanUrdu = "Report someone else's statement neutrally with Konjunktiv I (sei / habe / komme), and express hearsay or guesses with subjective 'sollen / müssen'.",
            formula = "Der Minister sagte, die Lage sei stabil.   •   Er soll reich sein (= rumor).",
            examples = listOf(
                GrammarExample("Die Forscherin erklärte, der Plan habe Erfolg.", "habe (Konj. I)", "The researcher explained that the plan is succeeding."),
                GrammarExample("Sie sagt, sie komme morgen nach Berlin.", "komme (Konj. I)", "She says she is coming to Berlin tomorrow."),
                GrammarExample("Es muss geregnet haben, die Straße ist nass.", "muss ... haben", "It must have rained — the street is wet.")
            ),
            commonMistakeRomanUrdu = "When Konjunktiv I looks identical to normal indicative (e.g. 'sie haben'), switch to Konjunktiv II ('sie hätten')!"
        ),
        dialogueTitle = "Media Report & News Discussion",
        dialogueLines = listOf(
            DialogueLine(Speaker.SARA, "Hast du gelesen? Der Sprecher betonte, das Kulturfestival sei ein voller Erfolg.", "Did you read? The spokesperson emphasized that the cultural festival was a complete success."),
            DialogueLine(Speaker.ALI, "Ja, es sollen über zehntausend Besucher gekommen sein!", "Yes, over ten thousand visitors reportedly came!"),
            DialogueLine(Speaker.HERR_WEBER, "Das zeigt erneut, wie sehr kulturelle Vielfalt unsere Städte prägt.", "That shows again how strongly cultural diversity shapes our cities."),
            DialogueLine(Speaker.SARA, "Und durch gemeinsame Projekte lassen sich Vorurteile spürbar abbauen.", "And through shared projects, prejudices can be noticeably reduced.")
        ),
        practiceDrills = listOf(
            PracticeDrill.ListenAndChoose("b2_3_p_l1", WeakSkillTag.HOEREN, Speaker.SARA, "Die Zeitung berichtet, der Eintritt sei am Sonntag frei.", "According to the news, what is the ticket price on Sunday?", listOf("Free (frei)", "Double price", "Members only"), 0, "'sei frei' is Konjunktiv I indirect speech!"),
            PracticeDrill.TapTheWords("b2_3_p_t1", WeakSkillTag.GRAMMAR, Speaker.SARA, "Build indirect speech: 'He said he has time.'", listOf("Er", "sagte,", "er", "habe", "Zeit"), listOf("Zeit", "habe", "er", "Er", "sagte,", "hat"), "Use 'er habe' (Konjunktiv I) for neutral reported speech!"),
            PracticeDrill.MatchingPairs("b2_3_p_m1", WeakSkillTag.VOCAB, Speaker.ALI, "Match the culture & society words:", listOf("der Bericht" to "report", "die Vielfalt" to "diversity", "das Vorurteil" to "prejudice", "die Erkenntnis" to "insight"), "Great job! Reading news reports just got much easier."),
            PracticeDrill.RepeatAfterCharacter("b2_3_p_s1", WeakSkillTag.SPRECHEN, Speaker.ALI, "Kulturelle Vielfalt bereichert unsere Gesellschaft.", "Cultural diversity enriches our society.", "'Gesellschaft' = Ge-zel-shaft."),
            PracticeDrill.ListenAndChoose("b2_3_p_l2", WeakSkillTag.HOEREN, Speaker.HERR_WEBER, "Er muss den Termin vergessen haben, sonst wäre er hier.", "What is the speaker assuming?", listOf("He must have forgotten the appointment", "He is on holiday", "His phone is new"), 0, "'muss ... vergessen haben' = strong (~95%) assumption!")
        ),
        testSetA = listOf(
            ChapterTestItem.ListeningMcq("b2_3_ta_h1", speaker = Speaker.SARA, audioGerman = "Die Ärztin betonte, ausreichend Schlaf sei für die Gesundheit zentral.", promptRomanUrdu = "Listening: What did the doctor call essential?", options = listOf("Enough sleep (ausreichend Schlaf)", "Only medicine", "Skipping meals"), correctIndex = 0, explanationRomanUrdu = "'sei ... zentral' = Konjunktiv I reporting!"),
            ChapterTestItem.ListeningMcq("b2_3_ta_h2", speaker = Speaker.ALI, audioGerman = "Das neue Museum soll eines der modernsten Europas sein.", promptRomanUrdu = "Listening: What does 'soll ... sein' mean here?", options = listOf("It is reported to be very modern", "The museum is closed", "It is mandatory to visit"), correctIndex = 0, explanationRomanUrdu = "Subjective 'sollen' = reported by others!"),
            ChapterTestItem.SpeakingPromptItem("b2_3_ta_s1", speaker = Speaker.SARA, targetGerman = "Laut einem Bericht wächst das Interesse an Kunst.", romanUrduMeaning = "According to a report, interest in art is growing.", pronunciationTip = "'Laut' = Laut (according to)."),
            ChapterTestItem.ReadingMcq("b2_3_ta_l1", speaker = Speaker.HERR_WEBER, passageGerman = "In Großstädten treffen Menschen unterschiedlicher Herkunft aufeinander. Studien belegen, dass offener Austausch Vorurteile wirksam verringert.", promptRomanUrdu = "Reading: What is the result of open exchange?", options = listOf("It reduces prejudices (Vorurteile)", "It increases arguments", "Everyone leaves the city"), correctIndex = 0, explanationRomanUrdu = "'Vorurteile wirksam verringert' = effectively reduces prejudices!"),
            ChapterTestItem.WritingPromptItem("b2_3_ta_w1", speaker = Speaker.SARA, promptRomanUrdu = "Writing: Write an indirect speech sentence ('er sagte, er sei/habe...' or 'Laut einem Bericht...').", hintRomanUrdu = "Include 'sei/habe/komme/laut/soll' (min 5 words).", requiredKeywordsAnyGroup = listOf(listOf("sei", "habe", "komme", "laut", "soll"), listOf("bericht", "sagte", "erklärte", "erklaerte", "zeitung", "er", "sie")), minWords = 5, sampleAnswerGerman = "Er sagte, die Stadt sei sehr vielfältig.", explanationRomanUrdu = "Konjunktiv I gives an objective B2 journalism tone!")
        ),
        testSetB = listOf(
            ChapterTestItem.ListeningMcq("b2_3_tb_h1", speaker = Speaker.HERR_WEBER, audioGerman = "Der Autor behauptet, Lesen fördere die Kreativität enorm.", promptRomanUrdu = "Listening: What does the author claim?", options = listOf("Reading strongly boosts creativity", "Reading is useless", "Only movies are good"), correctIndex = 0, explanationRomanUrdu = "'fördere' = Konjunktiv I of fördern (to boost/promote)!"),
            ChapterTestItem.ListeningMcq("b2_3_tb_h2", speaker = Speaker.SARA, audioGerman = "Sie dürfte bereits angekommen sein.", promptRomanUrdu = "Listening: What does 'dürfte ... sein' mean?", options = listOf("She has probably arrived already", "She is forbidden to come", "She will come tomorrow"), correctIndex = 0, explanationRomanUrdu = "Subjective 'dürfte' = probable guess (~75%)!"),
            ChapterTestItem.SpeakingPromptItem("b2_3_tb_s1", speaker = Speaker.ALI, targetGerman = "Vorurteile lassen sich durch Dialog abbauen.", romanUrduMeaning = "Prejudices can be broken down through dialogue.", pronunciationTip = "'Vorurteile' = For-ur-tai-le."),
            ChapterTestItem.ReadingMcq("b2_3_tb_l1", speaker = Speaker.ALI, passageGerman = "Kulturprogramme sollten nicht nur ein kleines Publikum ansprechen, sondern für Menschen aller Generationen zugänglich bleiben.", promptRomanUrdu = "Reading: Who should cultural programs be open to?", options = listOf("People of all generations", "Only children", "Only wealthy guests"), correctIndex = 0, explanationRomanUrdu = "'für Menschen aller Generationen zugänglich'."),
            ChapterTestItem.WritingPromptItem("b2_3_tb_w1", speaker = Speaker.SARA, promptRomanUrdu = "Writing: Write one sentence using 'Vielfalt', 'Integration', or 'Vorurteil'.", hintRomanUrdu = "Include 'vielfalt/integration/vorurteil/gesellschaft' (min 5 words).", requiredKeywordsAnyGroup = listOf(listOf("vielfalt", "integration", "vorurteil", "vorurteile", "gesellschaft"), listOf("ist", "spielt", "sind", "abbauen", "wichtig", "bereichert")), minWords = 5, sampleAnswerGerman = "Kulturelle Vielfalt spielt eine große Rolle in unserer Gesellschaft.", explanationRomanUrdu = "Academic vocabulary + clear verb = strong B2!")
        ),
        reLessonsByTag = mapOf(
            WeakSkillTag.GRAMMAR to ReLessonCard(WeakSkillTag.GRAMMAR, Speaker.SARA, "Konjunktiv I Quick Fix", "sein → sei, haben → habe, kommen → komme. Subjective: muss (~95%), dürfte (~75%), soll (rumor/report).", listOf(GrammarExample("Sie sagt, sie habe keine Zeit.", "habe", "She says she has no time.")), "Konjunktiv I is the gold rule for news summaries!"),
            WeakSkillTag.HOEREN to ReLessonCard(WeakSkillTag.HOEREN, Speaker.ALI, "Listening Quick Fix: Certainty Scale", "muss (very sure) > dürfte (probably) > könnte (maybe) > soll (reported).", listOf(GrammarExample("Er könnte krank sein.", "könnte", "He might be sick.")), "The modal verb reveals the speaker's certainty!"),
            WeakSkillTag.LESEN to ReLessonCard(WeakSkillTag.LESEN, Speaker.SARA, "Reading Quick Fix: Attribution", "'laut', 'zufolge', 'betonte', 'behauptet' signal someone else's statement!", listOf(GrammarExample("Dem Bericht zufolge steigt die Zahl.", "zufolge", "According to the report, the number is rising.")), "Check whether it is the author's view or an expert's."),
            WeakSkillTag.SCHREIBEN to ReLessonCard(WeakSkillTag.SCHREIBEN, Speaker.SARA, "Writing Quick Fix: Culture Debate", "'Eine zentrale Rolle spielen' and 'Vorurteile abbauen' are essay stars!", listOf(GrammarExample("Sprache erleichtert die Integration.", "erleichtert", "Language makes integration easier.")), "Keep the tone neutral and balanced."),
            WeakSkillTag.SPRECHEN to ReLessonCard(WeakSkillTag.SPRECHEN, Speaker.ALI, "Speaking Quick Fix: Reporting", "'Der Artikel hebt hervor, dass ...' = the article highlights that...", listOf(GrammarExample("Das klingt nach einer guten Idee.", "klingt nach", "That sounds like a good idea.")), "Skip with no penalty anytime."),
            WeakSkillTag.VOCAB to ReLessonCard(WeakSkillTag.VOCAB, Speaker.SARA, "Vocabulary Quick Fix: Culture", "der Bericht, die Integration, die Vielfalt, die Erkenntnis, das Vorurteil.", listOf(GrammarExample("Neue Erkenntnisse prägen die Debatte.", "Erkenntnisse", "New findings shape the debate.")), "Lock in each noun's gender article.")
        )
    )
}
