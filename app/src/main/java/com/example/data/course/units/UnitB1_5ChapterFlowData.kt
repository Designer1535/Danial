package com.example.data.course.units

import com.example.data.course.*

object UnitB1_5ChapterFlowData {
    val content = ChapterFlowContent(
        unitId = "B1_5",
        code = "B1-5",
        titleGerman = "Meinung & Diskussion",
        subtitleRomanUrdu = "Apni rai rakhna aur B1 Sprechen Teil 2",
        nextUnitTitle = "B1-6: Goethe B1 Prüfungstraining",
        learnWords = listOf(
            LearnWordSlide("b1_5_vorteil", Speaker.SARA, "Vorteil", WordGender.DER, "die Vorteile", "faida (advantage)", "Homeoffice hat sowohl Vorteile als auch Nachteile.", "Home office ke faide bhi hain aur nuqsaan bhi.", "Sara: 'sowohl ... als auch' = yeh bhi aur woh bhi!", WordVisualKey.OFFICE_MEETING),
            LearnWordSlide("b1_5_nachteil", Speaker.ALI, "Nachteil", WordGender.DER, "die Nachteile", "nuqsaan (disadvantage)", "Ein Nachteil ist, dass man die Kollegen selten sieht.", "Ek nuqsaan yeh hai keh saathi kam milte hain.", "Ali: Har B1 presentation mein ek Vorteil aur ek Nachteil zaroor dein!", WordVisualKey.HOME_KEY),
            LearnWordSlide("b1_5_thema", Speaker.HERR_WEBER, "Thema", WordGender.DAS, "die Themen", "mozoo (topic)", "Heute spreche ich über das Thema 'Gesund leben'.", "Aaj main 'Sehatmand zindagi' ke mozoo par baat karunga.", "Herr Weber: B1 Vortrag ki shuruaat isi line se karein — pure marks!", WordVisualKey.BOOK_QUESTION),
            LearnWordSlide("b1_5_erfahrung_beisp", Speaker.ALI, "Beispiel", WordGender.DAS, "die Beispiele", "misaal (example)", "Ich möchte Ihnen ein persönliches Beispiel geben.", "Main aapko ek zaati misaal dena chahta hoon.", "Ali: 'zum Beispiel' = z. B. (misaal ke taur par)!", WordVisualKey.HOBBY_MEDIA),
            LearnWordSlide("b1_5_zustimmen", Speaker.SARA, "zustimmen", WordGender.NONE, "", "muttafiq hona (agree)", "Da stimme ich dir voll und ganz zu!", "Is baat par main tum se poori tarah muttafiq hoon!", "Sara: 'Ich stimme dir zu' (Dativ!), aur 'Ich bin dagegen' (mukhalif).", WordVisualKey.PUNCTUAL_WATCH),
            LearnWordSlide("b1_5_zusammenfassung", Speaker.HERR_WEBER, "Zusammenfassung", WordGender.DIE, "die -en", "khulasa (conclusion)", "Zusammenfassend kann man sagen, dass Balance wichtig ist.", "Khulasa yeh hai keh tawazun bohat zaroori hai.", "Herr Weber: Presentation ka khatam 'Vielen Dank für Ihre Aufmerksamkeit!' par karein.", WordVisualKey.MAP_COMPASS)
        ),
        grammarTip = ShortGrammarTip(
            id = "b1_5_tip_zweiteilig",
            speaker = Speaker.SARA,
            title = "Zweiteilige Konnektoren (Double Connectors)",
            oneLineIdeaRomanUrdu = "Do points ko jorne wale jorey — B1 aur B2 dono mein score boost karne ki chaabi!",
            formula = "sowohl ... als auch (dono)  •  entweder ... oder (ya yeh ya woh)  •  nicht nur ... sondern auch  •  zwar ... aber",
            examples = listOf(
                GrammarExample("Ich spreche sowohl Deutsch als auch Englisch.", "sowohl ... als auch", "Main German aur English dono bolta hoon."),
                GrammarExample("Entweder lernen wir heute oder morgen.", "Entweder ... oder", "Ya to aaj parhein ya kal."),
                GrammarExample("Es ist zwar schwer, aber sehr nützlich.", "zwar ... aber", "Yeh mushkil zaroor hai, lekin bohat mufeed hai.")
            ),
            commonMistakeRomanUrdu = "Yaad rakhein: 'sowohl ... als auch' = dono sahih. 'weder ... noch' = dono NAHI!"
        ),
        dialogueTitle = "B1 Vortrag & Diskussion",
        dialogueLines = listOf(
            DialogueLine(Speaker.ALI, "Mein Thema heute ist das Lernen mit Apps. Es ist sowohl flexibel als auch modern.", "Aaj mera topic apps se seekhna hai. Yeh lachakdar bhi hai aur jadeed bhi."),
            DialogueLine(Speaker.SARA, "Ich stimme dir zwar zu, aber man braucht auch echte Gespräche.", "Main tumse muttafiq hoon, lekin asli guftagu bhi zaroori hai."),
            DialogueLine(Speaker.ALI, "Da hast du recht! Nicht nur Hören, sondern auch Sprechen ist entscheidend.", "Tum sahih keh rahi ho! Sirf sunna nahi balkeh bolna bhi bohat ahem hai."),
            DialogueLine(Speaker.HERR_WEBER, "Wunderbar präsentiert, Ali! Vielen Dank für den klaren Vortrag.", "Shandar presentation Ali! Saaf baat rakhne ka bohat shukriya.")
        ),
        practiceDrills = listOf(
            PracticeDrill.ListenAndChoose("b1_5_p_l1", WeakSkillTag.HOEREN, Speaker.SARA, "Diese Lösung ist weder teuer noch kompliziert.", "Is hal ki kya khoobi hai?", listOf("Na mehnga hai na mushkil", "Sirf mehnga hai", "Sirf mushkil hai"), 0, "'weder ... noch' = na yeh, na woh!"),
            PracticeDrill.TapTheWords("b1_5_p_t1", WeakSkillTag.GRAMMAR, Speaker.SARA, "Jumla banayein: 'Yeh sasta bhi hai aur acha bhi.'", listOf("Es", "ist", "sowohl", "günstig", "als", "auch", "gut"), listOf("gut", "sowohl", "auch", "ist", "Es", "als", "günstig", "oder"), "'sowohl ... als auch' = dono cheezain!"),
            PracticeDrill.MatchingPairs("b1_5_p_m1", WeakSkillTag.VOCAB, Speaker.ALI, "Discussion alfaaz milayein:", listOf("der Vorteil" to "faida", "der Nachteil" to "nuqsaan", "zustimmen" to "agree karna", "das Beispiel" to "misaal"), "Zabardast! Ab aap kisi bhi B1 behas mein shamil ho sakte hain."),
            PracticeDrill.RepeatAfterCharacter("b1_5_p_s1", WeakSkillTag.SPRECHEN, Speaker.ALI, "Vielen Dank für Ihre Aufmerksamkeit!", "Aapki tawajjuh ka bohat shukriya!", "Har presentation isi line par khatam karein!"),
            PracticeDrill.ListenAndChoose("b1_5_p_l2", WeakSkillTag.HOEREN, Speaker.HERR_WEBER, "Entweder treffen wir uns online oder im Büro.", "Meeting ke kitne options hain?", listOf("2 options: online ya office", "Sirf phone par", "Cancel ho gayi"), 0, "'entweder ... oder' = do mein se ek option!")
        ),
        testSetA = listOf(
            ChapterTestItem.ListeningMcq("b1_5_ta_h1", speaker = Speaker.SARA, audioGerman = "Ich bin davon überzeugt, dass Sport Stress abbaut.", promptRomanUrdu = "Hören: Sara ko kis baat ka yaqeen hai?", options = listOf("Sport tension kam karta hai", "Sport waqt zaya karta hai", "Sport sirf bacho ke liye hai"), correctIndex = 0, explanationRomanUrdu = "'Stress abbaut' = tension kam karta hai."),
            ChapterTestItem.ListeningMcq("b1_5_ta_h2", speaker = Speaker.ALI, audioGerman = "Die Wohnung ist zwar klein, aber sie liegt sehr zentral.", promptRomanUrdu = "Hören: Flat chhota hai lekin uski khoobi kya hai?", options = listOf("Center mein waqe hai", "Muft hai", "Pool hai"), correctIndex = 0, explanationRomanUrdu = "'liegt sehr zentral' = shehar ke beech mein!"),
            ChapterTestItem.SpeakingPromptItem("b1_5_ta_s1", speaker = Speaker.ALI, targetGerman = "Ich möchte zuerst über meine Erfahrungen sprechen.", romanUrduMeaning = "Main pehle apne tajurbat ke baare mein bolna chahta hoon.", pronunciationTip = "'zuerst' = tsu-erst."),
            ChapterTestItem.ReadingMcq("b1_5_ta_l1", speaker = Speaker.HERR_WEBER, passageGerman = "Ein guter Vortrag hat eine klare Struktur: Begrüßung, eigene Erfahrungen, Situation im Heimatland, Vor- und Nachteile sowie das Fazit.", promptRomanUrdu = "Lesen: Presentation ke aakhir mein kya hota hai?", options = listOf("Khulasa / Fazit", "Salam / Begrüßung", "Ticket checking"), correctIndex = 0, explanationRomanUrdu = "'sowie das Fazit' = aur aakhir mein conclusion!"),
            ChapterTestItem.WritingPromptItem("b1_5_ta_w1", speaker = Speaker.SARA, promptRomanUrdu = "Schreiben: Double connector ('sowohl...als auch', 'zwar...aber', ya 'nicht nur...sondern auch') istemal karein.", hintRomanUrdu = "Shamil karein: 'sowohl'/'zwar'/'nicht' aur 'auch'/'aber'/'sondern' (min 5 alfaaz).", requiredKeywordsAnyGroup = listOf(listOf("sowohl", "zwar", "entweder", "weder", "nicht"), listOf("auch", "aber", "oder", "noch", "sondern")), minWords = 5, sampleAnswerGerman = "Deutsch ist zwar schwer, aber sehr interessant.", explanationRomanUrdu = "Double connectors aapki German ko B1/B2 professional banate hain!")
        ),
        testSetB = listOf(
            ChapterTestItem.ListeningMcq("b1_5_tb_h1", speaker = Speaker.HERR_WEBER, audioGerman = "Ich bin ganz Ihrer Meinung, wir brauchen mehr Praxis.", promptRomanUrdu = "Hören: Herr Weber kya keh rahe hain?", options = listOf("Woh poori tarah muttafiq hain", "Woh inkaar kar rahe hain", "Woh soch rahe hain"), correctIndex = 0, explanationRomanUrdu = "'ganz Ihrer Meinung' = bilkul muttafiq!"),
            ChapterTestItem.ListeningMcq("b1_5_tb_h2", speaker = Speaker.SARA, audioGerman = "Nicht nur Kinder, sondern auch Erwachsene lernen durch Spiele.", promptRomanUrdu = "Hören: Khelon se kaun seekhta hai?", options = listOf("Bachay aur baray dono", "Sirf bachay", "Sirf teachers"), correctIndex = 0, explanationRomanUrdu = "'nicht nur ... sondern auch' = sirf yeh nahi balkeh woh bhi!"),
            ChapterTestItem.SpeakingPromptItem("b1_5_tb_s1", speaker = Speaker.SARA, targetGerman = "Zusammenfassend finde ich das Thema sehr wichtig.", romanUrduMeaning = "Khulasa yeh keh mujhe yeh mozoo bohat ahem lagta hai.", pronunciationTip = "'Zusammenfassend' = tsu-za-men-fa-sent."),
            ChapterTestItem.ReadingMcq("b1_5_tb_l1", speaker = Speaker.ALI, passageGerman = "In meinem Heimatland leben viele Familien in großen Häusern. Ein Vorteil ist der Zusammenhalt, ein Nachteil jedoch der fehlende Platz für Ruhe.", promptRomanUrdu = "Lesen: Bare ghar mein ek nuqsaan kya bataya gaya?", options = listOf("Khamoshi/aaram ki jagah ki kami", "Khana nahi milta", "Dost nahi milte"), correctIndex = 0, explanationRomanUrdu = "'der fehlende Platz für Ruhe' = sukoon ki jagah ki kami."),
            ChapterTestItem.WritingPromptItem("b1_5_tb_w1", speaker = Speaker.SARA, promptRomanUrdu = "Schreiben: Ek advantage aur ek disadvantage likhein ('Vorteil' / 'Nachteil').", hintRomanUrdu = "Shamil karein: 'vorteil' aur 'nachteil'/'aber' (min 5 alfaaz).", requiredKeywordsAnyGroup = listOf(listOf("vorteil", "vorteile"), listOf("nachteil", "nachteile", "aber", "jedoch")), minWords = 5, sampleAnswerGerman = "Ein Vorteil ist die Zeit, aber ein Nachteil ist der Preis.", explanationRomanUrdu = "Balanced argument = Goethe B1 Writing gold!")
        ),
        reLessonsByTag = mapOf(
            WeakSkillTag.GRAMMAR to ReLessonCard(WeakSkillTag.GRAMMAR, Speaker.SARA, "Double Connectors Quick Fix", "sowohl...als auch (dono+), weder...noch (dono-), zwar...aber (haan magar), entweder...oder (choice).", listOf(GrammarExample("Weder Ali noch Sara kamen zu spät.", "Weder ... noch", "Na Ali na Sara late aaye.")), "Hamesha sahi jora lagayein!"),
            WeakSkillTag.HOEREN to ReLessonCard(WeakSkillTag.HOEREN, Speaker.ALI, "Hören Quick Fix: Agree/Disagree", "'ganz Ihrer Meinung' (agree), 'davon überzeugt' (yaqeen), 'jedoch' (lekin).", listOf(GrammarExample("Da bin ich anderer Meinung.", "anderer Meinung", "Meri rai alag hai.")), "Tone aur key connector sunain."),
            WeakSkillTag.LESEN to ReLessonCard(WeakSkillTag.LESEN, Speaker.SARA, "Lesen Quick Fix: Essay Structure", "Einleitung (intro) → Vorteile/Nachteile → Fazit (conclusion).", listOf(GrammarExample("Abschließend lässt sich sagen...", "Abschließend", "Aakhir mein kaha ja sakta hai...")), "Ending line hamesha summary hoti hai."),
            WeakSkillTag.SCHREIBEN to ReLessonCard(WeakSkillTag.SCHREIBEN, Speaker.SARA, "Schreiben Quick Fix: Argument Flow", "'Einerseits ... andererseits ...' se balanced essay banta hai!", listOf(GrammarExample("Einerseits ist es günstig, andererseits dauert es lange.", "Einerseits ... andererseits", "Ek taraf sasta hai, doosri taraf waqt lagta hai.")), "Logical order rakhein."),
            WeakSkillTag.SPRECHEN to ReLessonCard(WeakSkillTag.SPRECHEN, Speaker.ALI, "Sprechen Quick Fix: Vortrag Opening", "'Ich habe mich für das Thema ... entschieden.'", listOf(GrammarExample("Haben Sie noch Fragen?", "Fragen", "Kya aapke aur sawal hain?") ), "Opening aur closing yaad kar lein!"),
            WeakSkillTag.VOCAB to ReLessonCard(WeakSkillTag.VOCAB, Speaker.SARA, "Vocabulary Quick Fix: Diskussion", "der Vorteil, der Nachteil, das Thema, das Beispiel, zustimmen, das Fazit.", listOf(GrammarExample("Gibt es noch ein Beispiel?", "Beispiel", "Kya koi aur misaal hai?") ), "Daily 2 sentences bolein!")
        )
    )
}
