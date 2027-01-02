package com.example.data.course.units

import com.example.data.course.*

object UnitB1_5ChapterFlowData {
    val content = ChapterFlowContent(
        unitId = "B1_5",
        code = "B1-5",
        titleGerman = "Meinung & Diskussion",
        subtitleRomanUrdu = "Sharing your opinion and B1 Speaking Part 2",
        nextUnitTitle = "B1-6: Goethe B1 Prüfungstraining",
        learnWords = listOf(
            LearnWordSlide("b1_5_vorteil", Speaker.SARA, "Vorteil", WordGender.DER, "die Vorteile", "advantage", "Homeoffice hat sowohl Vorteile als auch Nachteile.", "Working from home has both advantages and disadvantages.", "Sara: 'sowohl ... als auch' = both ... and!", WordVisualKey.OFFICE_MEETING),
            LearnWordSlide("b1_5_nachteil", Speaker.ALI, "Nachteil", WordGender.DER, "die Nachteile", "disadvantage", "Ein Nachteil ist, dass man die Kollegen selten sieht.", "One disadvantage is that you rarely see colleagues.", "Ali: Give at least one Vorteil and one Nachteil in every B1 talk!", WordVisualKey.HOME_KEY),
            LearnWordSlide("b1_5_thema", Speaker.HERR_WEBER, "Thema", WordGender.DAS, "die Themen", "topic", "Heute spreche ich über das Thema 'Gesund leben'.", "Today I am speaking about the topic 'Healthy living'.", "Herr Weber: Start your B1 presentation with this exact line!", WordVisualKey.BOOK_QUESTION),
            LearnWordSlide("b1_5_erfahrung_beisp", Speaker.ALI, "Beispiel", WordGender.DAS, "die Beispiele", "example", "Ich möchte Ihnen ein persönliches Beispiel geben.", "I would like to give you a personal example.", "Ali: 'zum Beispiel' (z. B.) = for example!", WordVisualKey.HOBBY_MEDIA),
            LearnWordSlide("b1_5_zustimmen", Speaker.SARA, "zustimmen", WordGender.NONE, "", "to agree", "Da stimme ich dir voll und ganz zu!", "I completely agree with you on that!", "Sara: 'Ich stimme dir zu' (Dativ!), and 'Ich bin dagegen' (I disagree).", WordVisualKey.PUNCTUAL_WATCH),
            LearnWordSlide("b1_5_zusammenfassung", Speaker.HERR_WEBER, "Zusammenfassung", WordGender.DIE, "die -en", "summary / conclusion", "Zusammenfassend kann man sagen, dass Balance wichtig ist.", "In summary, balance is important.", "Herr Weber: End your talk with 'Vielen Dank für Ihre Aufmerksamkeit!'", WordVisualKey.MAP_COMPASS)
        ),
        grammarTip = ShortGrammarTip(
            id = "b1_5_tip_zweiteilig",
            speaker = Speaker.SARA,
            title = "Zweiteilige Konnektoren (Double Connectors)",
            oneLineIdeaRomanUrdu = "Two-part connectors link two ideas cleanly — they boost both B1 and B2 exam scores!",
            formula = "sowohl ... als auch (both)  •  entweder ... oder (either/or)  •  nicht nur ... sondern auch  •  zwar ... aber",
            examples = listOf(
                GrammarExample("Ich spreche sowohl Deutsch als auch Englisch.", "sowohl ... als auch", "I speak both German and English."),
                GrammarExample("Entweder lernen wir heute oder morgen.", "Entweder ... oder", "We will study either today or tomorrow."),
                GrammarExample("Es ist zwar schwer, aber sehr nützlich.", "zwar ... aber", "It is indeed hard, but very useful.")
            ),
            commonMistakeRomanUrdu = "Remember: 'sowohl ... als auch' = both are true. 'weder ... noch' = NEITHER is true!"
        ),
        dialogueTitle = "B1 Presentation & Discussion",
        dialogueLines = listOf(
            DialogueLine(Speaker.ALI, "Mein Thema heute ist das Lernen mit Apps. Es ist sowohl flexibel als auch modern.", "My topic today is learning with apps. It is both flexible and modern."),
            DialogueLine(Speaker.SARA, "Ich stimme dir zwar zu, aber man braucht auch echte Gespräche.", "I do agree with you, but you also need real conversations."),
            DialogueLine(Speaker.ALI, "Da hast du recht! Nicht nur Hören, sondern auch Sprechen ist entscheidend.", "You're right! Not only listening, but also speaking is essential."),
            DialogueLine(Speaker.HERR_WEBER, "Wunderbar präsentiert, Ali! Vielen Dank für den klaren Vortrag.", "Wonderfully presented, Ali! Thank you for the clear talk.")
        ),
        practiceDrills = listOf(
            PracticeDrill.ListenAndChoose("b1_5_p_l1", WeakSkillTag.HOEREN, Speaker.SARA, "Diese Lösung ist weder teuer noch kompliziert.", "What describes this solution?", listOf("Neither expensive nor complicated", "Only expensive", "Only complicated"), 0, "'weder ... noch' = neither ... nor!"),
            PracticeDrill.TapTheWords("b1_5_p_t1", WeakSkillTag.GRAMMAR, Speaker.SARA, "Build the sentence: 'It is both affordable and good.'", listOf("Es", "ist", "sowohl", "günstig", "als", "auch", "gut"), listOf("gut", "sowohl", "auch", "ist", "Es", "als", "günstig", "oder"), "'sowohl ... als auch' = both ... and!"),
            PracticeDrill.MatchingPairs("b1_5_p_m1", WeakSkillTag.VOCAB, Speaker.ALI, "Match the discussion words:", listOf("der Vorteil" to "advantage", "der Nachteil" to "disadvantage", "zustimmen" to "to agree", "das Beispiel" to "example"), "Awesome! You can now join any B1 discussion."),
            PracticeDrill.RepeatAfterCharacter("b1_5_p_s1", WeakSkillTag.SPRECHEN, Speaker.ALI, "Vielen Dank für Ihre Aufmerksamkeit!", "Thank you very much for your attention!", "Use this strong line to close every presentation!"),
            PracticeDrill.ListenAndChoose("b1_5_p_l2", WeakSkillTag.HOEREN, Speaker.HERR_WEBER, "Entweder treffen wir uns online oder im Büro.", "How many meeting options are there?", listOf("2 options: online or office", "Only by phone", "It is canceled"), 0, "'entweder ... oder' = one of two options!")
        ),
        testSetA = listOf(
            ChapterTestItem.ListeningMcq("b1_5_ta_h1", speaker = Speaker.SARA, audioGerman = "Ich bin davon überzeugt, dass Sport Stress abbaut.", promptRomanUrdu = "Listening: What is Sara convinced of?", options = listOf("Sports reduce stress", "Sports waste time", "Sports are only for kids"), correctIndex = 0, explanationRomanUrdu = "'Stress abbaut' = reduces stress."),
            ChapterTestItem.ListeningMcq("b1_5_ta_h2", speaker = Speaker.ALI, audioGerman = "Die Wohnung ist zwar klein, aber sie liegt sehr zentral.", promptRomanUrdu = "Listening: The flat is small, so what is its advantage?", options = listOf("It is centrally located", "It is free", "It has a pool"), correctIndex = 0, explanationRomanUrdu = "'liegt sehr zentral' = right in the city center!"),
            ChapterTestItem.SpeakingPromptItem("b1_5_ta_s1", speaker = Speaker.ALI, targetGerman = "Ich möchte zuerst über meine Erfahrungen sprechen.", romanUrduMeaning = "First I would like to talk about my experiences.", pronunciationTip = "'zuerst' = tsu-erst."),
            ChapterTestItem.ReadingMcq("b1_5_ta_l1", speaker = Speaker.HERR_WEBER, passageGerman = "Ein guter Vortrag hat eine klare Struktur: Begrüßung, eigene Erfahrungen, Situation im Heimatland, Vor- und Nachteile sowie das Fazit.", promptRomanUrdu = "Reading: What comes at the end of a presentation?", options = listOf("Summary / Fazit", "Greeting / Begrüßung", "Ticket check"), correctIndex = 0, explanationRomanUrdu = "'sowie das Fazit' = and finally the conclusion!"),
            ChapterTestItem.WritingPromptItem("b1_5_ta_w1", speaker = Speaker.SARA, promptRomanUrdu = "Writing: Use a double connector ('sowohl...als auch', 'zwar...aber', or 'nicht nur...sondern auch').", hintRomanUrdu = "Include 'sowohl/zwar/nicht' and 'auch/aber/sondern' (min 5 words).", requiredKeywordsAnyGroup = listOf(listOf("sowohl", "zwar", "entweder", "weder", "nicht"), listOf("auch", "aber", "oder", "noch", "sondern")), minWords = 5, sampleAnswerGerman = "Deutsch ist zwar schwer, aber sehr interessant.", explanationRomanUrdu = "Double connectors instantly elevate your German!")
        ),
        testSetB = listOf(
            ChapterTestItem.ListeningMcq("b1_5_tb_h1", speaker = Speaker.HERR_WEBER, audioGerman = "Ich bin ganz Ihrer Meinung, wir brauchen mehr Praxis.", promptRomanUrdu = "Listening: What is Herr Weber saying?", options = listOf("He completely agrees", "He disagrees", "He is unsure"), correctIndex = 0, explanationRomanUrdu = "'ganz Ihrer Meinung' = completely agrees!"),
            ChapterTestItem.ListeningMcq("b1_5_tb_h2", speaker = Speaker.SARA, audioGerman = "Nicht nur Kinder, sondern auch Erwachsene lernen durch Spiele.", promptRomanUrdu = "Listening: Who learns through games?", options = listOf("Both children and adults", "Only children", "Only teachers"), correctIndex = 0, explanationRomanUrdu = "'nicht nur ... sondern auch' = not only ... but also!"),
            ChapterTestItem.SpeakingPromptItem("b1_5_tb_s1", speaker = Speaker.SARA, targetGerman = "Zusammenfassend finde ich das Thema sehr wichtig.", romanUrduMeaning = "In summary, I find this topic very important.", pronunciationTip = "'Zusammenfassend' = tsu-za-men-fa-sent."),
            ChapterTestItem.ReadingMcq("b1_5_tb_l1", speaker = Speaker.ALI, passageGerman = "In meinem Heimatland leben viele Familien in großen Häusern. Ein Vorteil ist der Zusammenhalt, ein Nachteil jedoch der fehlende Platz für Ruhe.", promptRomanUrdu = "Reading: What disadvantage of a big family home is mentioned?", options = listOf("Lack of quiet space", "Not enough food", "No friends"), correctIndex = 0, explanationRomanUrdu = "'der fehlende Platz für Ruhe' = lack of quiet space."),
            ChapterTestItem.WritingPromptItem("b1_5_tb_w1", speaker = Speaker.SARA, promptRomanUrdu = "Writing: Write one advantage and one disadvantage ('Vorteil' / 'Nachteil').", hintRomanUrdu = "Include 'vorteil' and 'nachteil/aber' (min 5 words).", requiredKeywordsAnyGroup = listOf(listOf("vorteil", "vorteile"), listOf("nachteil", "nachteile", "aber", "jedoch")), minWords = 5, sampleAnswerGerman = "Ein Vorteil ist die Zeit, aber ein Nachteil ist der Preis.", explanationRomanUrdu = "A balanced argument is Goethe B1 Writing gold!")
        ),
        reLessonsByTag = mapOf(
            WeakSkillTag.GRAMMAR to ReLessonCard(WeakSkillTag.GRAMMAR, Speaker.SARA, "Double Connectors Quick Fix", "sowohl...als auch (both+), weder...noch (neither-), zwar...aber (yes, but), entweder...oder (choice).", listOf(GrammarExample("Weder Ali noch Sara kamen zu spät.", "Weder ... noch", "Neither Ali nor Sara arrived late.")), "Always use the matching pair!"),
            WeakSkillTag.HOEREN to ReLessonCard(WeakSkillTag.HOEREN, Speaker.ALI, "Listening Quick Fix: Agree/Disagree", "'ganz Ihrer Meinung' (agree), 'davon überzeugt' (convinced), 'jedoch' (however).", listOf(GrammarExample("Da bin ich anderer Meinung.", "anderer Meinung", "I have a different opinion.")), "Listen for tone and key connectors."),
            WeakSkillTag.LESEN to ReLessonCard(WeakSkillTag.LESEN, Speaker.SARA, "Reading Quick Fix: Essay Structure", "Einleitung (intro) → Vorteile/Nachteile → Fazit (conclusion).", listOf(GrammarExample("Abschließend lässt sich sagen...", "Abschließend", "In conclusion, one can say...")), "The final line is usually the summary."),
            WeakSkillTag.SCHREIBEN to ReLessonCard(WeakSkillTag.SCHREIBEN, Speaker.SARA, "Writing Quick Fix: Argument Flow", "'Einerseits ... andererseits ...' builds a balanced essay!", listOf(GrammarExample("Einerseits ist es günstig, andererseits dauert es lange.", "Einerseits ... andererseits", "On one hand it's cheap, on the other it takes long.")), "Keep paragraphs in logical order."),
            WeakSkillTag.SPRECHEN to ReLessonCard(WeakSkillTag.SPRECHEN, Speaker.ALI, "Speaking Quick Fix: Talk Opening", "'Ich habe mich für das Thema ... entschieden.'", listOf(GrammarExample("Haben Sie noch Fragen?", "Fragen", "Do you have any more questions?")), "Memorize your opening and closing!"),
            WeakSkillTag.VOCAB to ReLessonCard(WeakSkillTag.VOCAB, Speaker.SARA, "Vocabulary Quick Fix: Discussion", "der Vorteil, der Nachteil, das Thema, das Beispiel, zustimmen, das Fazit.", listOf(GrammarExample("Gibt es noch ein Beispiel?", "Beispiel", "Is there another example?")), "Speak 2 sentences out loud each day!")
        )
    )
}
