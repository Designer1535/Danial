package com.example.data.course.units

import com.example.data.course.*

object UnitB2_2ChapterFlowData {
    val content = ChapterFlowContent(
        unitId = "B2_2",
        code = "B2-2",
        titleGerman = "Wissenschaft & Technik",
        subtitleRomanUrdu = "AI, technology, and reading science articles",
        nextUnitTitle = "B2-3: Gesellschaft & Kultur",
        learnWords = listOf(
            LearnWordSlide("b2_2_forschung", Speaker.SARA, "Forschung", WordGender.DIE, "die Forschungen", "research", "Die Forschung im Bereich KI schreitet rasant voran.", "Research in AI is advancing rapidly.", "Sara: 'Forschung' = research, 'Wissenschaft' = science!", WordVisualKey.BOOK_QUESTION),
            LearnWordSlide("b2_2_ki", Speaker.ALI, "Künstliche Intelligenz", WordGender.DIE, "", "artificial intelligence (AI)", "Viele Routineaufgaben lassen sich mithilfe von KI erledigen.", "Many routine tasks can be handled with AI.", "Ali: 'sich lassen + Infinitiv' is a smart B2 passive substitute!", WordVisualKey.WORK_EMAIL),
            LearnWordSlide("b2_2_datenschutz", Speaker.HERR_WEBER, "Datenschutz", WordGender.DER, "", "data privacy", "Beim Einsatz neuer Software ist Datenschutz unerlässlich.", "Data privacy is essential when using new software.", "Herr Weber: Data protection is taken very seriously in Germany!", WordVisualKey.HOME_KEY),
            LearnWordSlide("b2_2_fortschritt", Speaker.SARA, "Fortschritt", WordGender.DER, "die Fortschritte", "progress", "Der technische Fortschritt verändert unseren Alltag grundlegend.", "Technological progress is fundamentally changing our daily lives.", "Sara: 'grundlegend' = fundamentally!", WordVisualKey.MAP_COMPASS),
            LearnWordSlide("b2_2_nachhaltig", Speaker.ALI, "nachhaltig", WordGender.NONE, "", "sustainable", "Wir benötigen nachhaltige Lösungen für die Energieversorgung.", "We need sustainable solutions for the energy supply.", "Ali: A top word for B2 environment and tech essays!", WordVisualKey.MAP_COMPASS),
            LearnWordSlide("b2_2_auswirkung", Speaker.HERR_WEBER, "Auswirkung", WordGender.DIE, "die Auswirkungen", "impact / effect", "Die Automatisierung hat spürbare Auswirkungen auf den Arbeitsmarkt.", "Automation has noticeable impacts on the job market.", "Herr Weber: Always pair with 'auf + Akkusativ'!", WordVisualKey.OFFICE_MEETING)
        ),
        grammarTip = ShortGrammarTip(
            id = "b2_2_tip_passiversatz",
            speaker = Speaker.SARA,
            title = "Passiversatzformen & Partizipialattribute",
            oneLineIdeaRomanUrdu = "Three sleek B2 ways to replace passive voice: 'sich lassen + Infinitiv', 'sein + zu + Infinitiv', and '-bar' adjectives!",
            formula = "kann gelöst werden  =  lässt sich lösen  =  ist zu lösen  =  ist lösbar",
            examples = listOf(
                GrammarExample("Das Problem lässt sich leicht beheben.", "lässt sich beheben", "The problem can easily be fixed."),
                GrammarExample("Die Daten sind streng vertraulich zu behandeln.", "sind ... zu behandeln", "The data must be kept strictly confidential."),
                GrammarExample("Die ständig wachsende Technologie prägt uns.", "wachsende (Partizip I)", "Constantly growing technology shapes us.")
            ),
            commonMistakeRomanUrdu = "Partizip I (-end) = action happening NOW. Partizip II (ge-...-t/-en) = action already COMPLETED!"
        ),
        dialogueTitle = "B2 Debate on AI & Data Privacy",
        dialogueLines = listOf(
            DialogueLine(Speaker.HERR_WEBER, "Viele Prozesse in der Firma lassen sich heute durch KI beschleunigen.", "Many company processes can be sped up with AI today."),
            DialogueLine(Speaker.SARA, "Stimmt, aber die Auswirkungen auf den Datenschutz sind sorgfältig zu prüfen.", "True, but the impact on data privacy must be carefully checked."),
            DialogueLine(Speaker.ALI, "Besonders wichtig sind verständliche Regeln für alle Mitarbeitenden.", "Clear rules for all employees are especially important."),
            DialogueLine(Speaker.HERR_WEBER, "Genau! Nur so bleibt der Fortschritt auch langfristig nachhaltig.", "Exactly! Only then will progress stay sustainable long term.")
        ),
        practiceDrills = listOf(
            PracticeDrill.ListenAndChoose("b2_2_p_l1", WeakSkillTag.HOEREN, Speaker.SARA, "Diese Theorie lässt sich wissenschaftlich belegen.", "What does this sentence mean?", listOf("This theory can be proven scientifically", "This theory is false", "It is just a story"), 0, "'lässt sich ... belegen' = can be proven!"),
            PracticeDrill.TapTheWords("b2_2_p_t1", WeakSkillTag.GRAMMAR, Speaker.SARA, "Build the passive substitute: 'The problem can be solved.'", listOf("Das", "Problem", "lässt", "sich", "lösen"), listOf("lösen", "sich", "Das", "lässt", "Problem", "wird"), "'lässt sich + Infinitiv' = kann ... werden!"),
            PracticeDrill.MatchingPairs("b2_2_p_m1", WeakSkillTag.VOCAB, Speaker.ALI, "Match the science & tech words:", listOf("die Forschung" to "research", "der Datenschutz" to "privacy", "der Fortschritt" to "progress", "nachhaltig" to "sustainable"), "Awesome! You'll see these often in B2 reading passages."),
            PracticeDrill.RepeatAfterCharacter("b2_2_p_s1", WeakSkillTag.SPRECHEN, Speaker.ALI, "Diese Entwicklung hat weitreichende Auswirkungen.", "This development has far-reaching impacts.", "'weitreichende' = vait-rai-chen-de."),
            PracticeDrill.ListenAndChoose("b2_2_p_l2", WeakSkillTag.HOEREN, Speaker.HERR_WEBER, "Das Gerät ist sofort einsatzbereit und einfach bedienbar.", "How is the device described?", listOf("Ready to use and easy to operate", "Broken", "Only for experts"), 0, "'-bar' means '-able' ('bedienbar' = operable)!")
        ),
        testSetA = listOf(
            ChapterTestItem.ListeningMcq("b2_2_ta_h1", speaker = Speaker.SARA, audioGerman = "Die gesammelten Daten sind verschlüsselt zu speichern.", promptRomanUrdu = "Listening: How must the collected data be stored?", options = listOf("Encrypted (verschlüsselt)", "Printed", "Deleted"), correctIndex = 0, explanationRomanUrdu = "'verschlüsselt zu speichern' = must be stored encrypted!"),
            ChapterTestItem.ListeningMcq("b2_2_ta_h2", speaker = Speaker.ALI, audioGerman = "Erneuerbare Energien ersetzen immer häufiger fossile Brennstoffe.", promptRomanUrdu = "Listening: What is replacing fossil fuels?", options = listOf("Renewable energies (solar/wind)", "Coal", "Wood"), correctIndex = 0, explanationRomanUrdu = "'Erneuerbare Energien' = renewable energies!"),
            ChapterTestItem.SpeakingPromptItem("b2_2_ta_s1", speaker = Speaker.SARA, targetGerman = "Das Problem lässt sich gemeinsam lösen.", romanUrduMeaning = "The problem can be solved together.", pronunciationTip = "'lässt' = laest."),
            ChapterTestItem.ReadingMcq("b2_2_ta_l1", speaker = Speaker.HERR_WEBER, passageGerman = "Während die einen in der künstlichen Intelligenz enorme Chancen sehen, weisen Kritiker auf fehlende Transparenz und mögliche Arbeitsplatzverluste hin.", promptRomanUrdu = "Reading: What worries critics about AI?", options = listOf("Lack of transparency and job losses", "Internet speed", "Screen size"), correctIndex = 0, explanationRomanUrdu = "'fehlende Transparenz und Arbeitsplatzverluste'."),
            ChapterTestItem.WritingPromptItem("b2_2_ta_w1", speaker = Speaker.SARA, promptRomanUrdu = "Writing: Write a passive substitute using 'lässt sich ...', 'ist zu ...', or a '-bar' adjective.", hintRomanUrdu = "Include 'lässt sich', 'ist zu', or 'lösbar/machbar/bedienbar' (min 4 words).", requiredKeywordsAnyGroup = listOf(listOf("lässt", "laesst", "ist", "sind"), listOf("sich", "zu", "lösbar", "loesbar", "machbar", "bedienbar", "messbar")), minWords = 4, sampleAnswerGerman = "Dieses Gerät lässt sich einfach bedienen.", explanationRomanUrdu = "Passive substitutes are a hallmark of B2 writing!")
        ),
        testSetB = listOf(
            ChapterTestItem.ListeningMcq("b2_2_tb_h1", speaker = Speaker.HERR_WEBER, audioGerman = "Die schnell wachsende Nachfrage fordert neue Investitionen.", promptRomanUrdu = "Listening: What does rapidly growing demand require?", options = listOf("New investments (Investitionen)", "Less work", "Vacations"), correctIndex = 0, explanationRomanUrdu = "'wachsende Nachfrage' = growing demand (Partizip I)!"),
            ChapterTestItem.ListeningMcq("b2_2_tb_h2", speaker = Speaker.SARA, audioGerman = "Alle Schritte müssen lückenlos dokumentiert werden.", promptRomanUrdu = "Listening: How must every step be documented?", options = listOf("Completely, with no gaps", "Only verbally", "Halfway"), correctIndex = 0, explanationRomanUrdu = "'lückenlos' = completely without gaps!"),
            ChapterTestItem.SpeakingPromptItem("b2_2_tb_s1", speaker = Speaker.ALI, targetGerman = "Datenschutz ist im digitalen Zeitalter unerlässlich.", romanUrduMeaning = "Data privacy is essential in the digital age.", pronunciationTip = "'unerlässlich' = un-er-laes-lich."),
            ChapterTestItem.ReadingMcq("b2_2_tb_l1", speaker = Speaker.ALI, passageGerman = "Ein durch Tests bestätigtes Ergebnis beweist, dass sich Stromverbrauch durch kluge Steuerung um zwanzig Prozent senken lässt.", promptRomanUrdu = "Reading: By how much can smart control cut electricity use?", options = listOf("20%", "5%", "80%"), correctIndex = 0, explanationRomanUrdu = "'um zwanzig Prozent senken lässt' = reduced by 20%!"),
            ChapterTestItem.WritingPromptItem("b2_2_tb_w1", speaker = Speaker.SARA, promptRomanUrdu = "Writing: Write your view on the impact of tech or AI ('Auswirkungen' / 'Fortschritt').", hintRomanUrdu = "Include 'auswirkungen/fortschritt/forschung/datenschutz/ki' (min 5 words).", requiredKeywordsAnyGroup = listOf(listOf("auswirkungen", "fortschritt", "forschung", "datenschutz", "nachhaltig", "ki"), listOf("hat", "ist", "sind", "wichtig", "verändert", "veraendert")), minWords = 5, sampleAnswerGerman = "Der Fortschritt hat große Auswirkungen auf unsere Arbeit.", explanationRomanUrdu = "Clear academic noun + precise verb = B2 polish!")
        ),
        reLessonsByTag = mapOf(
            WeakSkillTag.GRAMMAR to ReLessonCard(WeakSkillTag.GRAMMAR, Speaker.SARA, "Passive Substitutes Quick Fix", "kann gemacht werden → lässt sich machen / ist zu machen / ist machbar. Partizip I (-end) = active ongoing!", listOf(GrammarExample("Die Datei ist leicht zu öffnen.", "ist zu öffnen", "The file is easy to open.")), "All three forms share the same meaning!"),
            WeakSkillTag.HOEREN to ReLessonCard(WeakSkillTag.HOEREN, Speaker.ALI, "Listening Quick Fix: Science Terms", "erneuerbar (renewable), verschlüsselt (encrypted), lückenlos (without gaps).", listOf(GrammarExample("Das Signal ist stabil.", "stabil", "The signal is stable.")), "Catch the root word inside long adjectives."),
            WeakSkillTag.LESEN to ReLessonCard(WeakSkillTag.LESEN, Speaker.SARA, "Reading Quick Fix: Participle Phrases", "'ein durch Tests bestätigtes Ergebnis' = a result confirmed by tests.", listOf(GrammarExample("der neu entwickelte Motor", "entwickelte", "the newly developed engine.")), "Treat article-to-noun as one single unit."),
            WeakSkillTag.SCHREIBEN to ReLessonCard(WeakSkillTag.SCHREIBEN, Speaker.SARA, "Writing Quick Fix: Precision", "'auf etwas hinweisen' = point out, 'senken' = lower, 'steigern' = raise.", listOf(GrammarExample("Studien weisen auf Risiken hin.", "weisen ... hin", "Studies point to risks.")), "Avoid repeating 'gut/schlecht'."),
            WeakSkillTag.SPRECHEN to ReLessonCard(WeakSkillTag.SPRECHEN, Speaker.ALI, "Speaking Quick Fix: Tech Fluency", "'Künstliche Intelligenz' = Kuenst-li-che In-te-li-gents.", listOf(GrammarExample("Nachhaltige Technik spart Ressourcen.", "Ressourcen", "Sustainable tech saves resources.")), "Skip with no penalty anytime."),
            WeakSkillTag.VOCAB to ReLessonCard(WeakSkillTag.VOCAB, Speaker.SARA, "Vocabulary Quick Fix: Tech", "die Forschung, der Datenschutz, der Fortschritt, die Auswirkung, nachhaltig.", listOf(GrammarExample("Welche Auswirkungen hat KI?", "Auswirkungen", "What impacts does AI have?")), "Study nouns with their matching prepositions.")
        )
    )
}
