package com.example.data.course.units

import com.example.data.course.*

object UnitB2_2ChapterFlowData {
    val content = ChapterFlowContent(
        unitId = "B2_2",
        code = "B2-2",
        titleGerman = "Wissenschaft & Technik",
        subtitleRomanUrdu = "AI, technology aur science articles par guftagu",
        nextUnitTitle = "B2-3: Gesellschaft & Kultur",
        learnWords = listOf(
            LearnWordSlide("b2_2_forschung", Speaker.SARA, "Forschung", WordGender.DIE, "die Forschungen", "tehqiq (research)", "Die Forschung im Bereich KI schreitet rasant voran.", "AI ke maidan mein tehqiq tez raftar se barh rahi hai.", "Sara: 'Forschung' = research, 'Wissenschaft' = science!", WordVisualKey.BOOK_QUESTION),
            LearnWordSlide("b2_2_ki", Speaker.ALI, "Künstliche Intelligenz", WordGender.DIE, "", "masnooi zahanat (AI)", "Viele Routineaufgaben lassen sich mithilfe von KI erledigen.", "Bohat se aam kaam AI ki madad se kiye ja sakte hain.", "Ali: 'sich lassen + Infinitiv' B2 ka smart Passiversatz hai!", WordVisualKey.WORK_EMAIL),
            LearnWordSlide("b2_2_datenschutz", Speaker.HERR_WEBER, "Datenschutz", WordGender.DER, "", "data ki hifazat (privacy)", "Beim Einsatz neuer Software ist Datenschutz unerlässlich.", "Naye software ke istemal mein data privacy na-guzir hai.", "Herr Weber: Germany mein Datenschutz bohat zyada ahmiyat rakhta hai!", WordVisualKey.HOME_KEY),
            LearnWordSlide("b2_2_fortschritt", Speaker.SARA, "Fortschritt", WordGender.DER, "die Fortschritte", "taraqqi (progress)", "Der technische Fortschritt verändert unseren Alltag grundlegend.", "Technical taraqqi hamari rozana zindagi ko bunyadi taur par badal rahi hai.", "Sara: 'grundlegend' = bunyadi taur par (fundamentally)!", WordVisualKey.MAP_COMPASS),
            LearnWordSlide("b2_2_nachhaltig", Speaker.ALI, "nachhaltig", WordGender.NONE, "", "paidaar / long-term eco-friendly", "Wir benötigen nachhaltige Lösungen für die Energieversorgung.", "Hamein energy supply ke liye paidaar hal chahiye.", "Ali: B2 environment aur tech essays ka superstar word!", WordVisualKey.MAP_COMPASS),
            LearnWordSlide("b2_2_auswirkung", Speaker.HERR_WEBER, "Auswirkung", WordGender.DIE, "die Auswirkungen", "asar / nateeja (impact)", "Die Automatisierung hat spürbare Auswirkungen auf den Arbeitsmarkt.", "Automation ke job market par wazeh asraat hain.", "Herr Weber: 'Auswirkungen auf + Akkusativ'!", WordVisualKey.OFFICE_MEETING)
        ),
        grammarTip = ShortGrammarTip(
            id = "b2_2_tip_passiversatz",
            speaker = Speaker.SARA,
            title = "Passiversatzformen & Partizipialattribute",
            oneLineIdeaRomanUrdu = "Passive ko B2 style mein likhne ke 3 short formulas: 'sich lassen + Infinitiv', 'sein + zu + Infinitiv', aur '-bar' adjectives!",
            formula = "kann gelöst werden  =  lässt sich lösen  =  ist zu lösen  =  ist lösbar",
            examples = listOf(
                GrammarExample("Das Problem lässt sich leicht beheben.", "lässt sich beheben", "Yeh masla aasani se hal kiya ja sakta hai."),
                GrammarExample("Die Daten sind streng vertraulich zu behandeln.", "sind ... zu behandeln", "Data ko nihayat khufiya rakhna lazmi hai."),
                GrammarExample("Die ständig wachsende Technologie prägt uns.", "wachsende (Partizip I)", "Lagatar barhti hui technology ham par asar dalti hai.")
            ),
            commonMistakeRomanUrdu = "Partizip I (-end) = ABHI chal raha kaam. Partizip II (ge-...-t/-en) = HO CHUKA kaam!"
        ),
        dialogueTitle = "AI Aur Data Privacy Par B2 Behas",
        dialogueLines = listOf(
            DialogueLine(Speaker.HERR_WEBER, "Viele Prozesse in der Firma lassen sich heute durch KI beschleunigen.", "Company ke bohat se kaam aaj AI se tez kiye ja sakte hain."),
            DialogueLine(Speaker.SARA, "Stimmt, aber die Auswirkungen auf den Datenschutz sind sorgfältig zu prüfen.", "Bilkul, lekin privacy par asraat ko ghaur se check karna lazmi hai."),
            DialogueLine(Speaker.ALI, "Besonders wichtig sind verständliche Regeln für alle Mitarbeitenden.", "Tamam employees ke liye saaf usool bohat zaroori hain."),
            DialogueLine(Speaker.HERR_WEBER, "Genau! Nur so bleibt der Fortschritt auch langfristig nachhaltig.", "Bilkul theek! Sirf isi tarah taraqqi lambay arse tak paidaar rahegi.")
        ),
        practiceDrills = listOf(
            PracticeDrill.ListenAndChoose("b2_2_p_l1", WeakSkillTag.HOEREN, Speaker.SARA, "Diese Theorie lässt sich wissenschaftlich belegen.", "Is jumle ka matlab kya hai?", listOf("Yeh theory science se sabit ki ja sakti hai", "Yeh theory ghalat hai", "Yeh sirf kahani hai"), 0, "'lässt sich ... belegen' = sabit kiya ja sakta hai!"),
            PracticeDrill.TapTheWords("b2_2_p_t1", WeakSkillTag.GRAMMAR, Speaker.SARA, "Passiversatz banayein: 'Yeh masla hal kiya ja sakta hai.'", listOf("Das", "Problem", "lässt", "sich", "lösen"), listOf("lösen", "sich", "Das", "lässt", "Problem", "wird"), "'lässt sich + Infinitiv' = kann ... werden!"),
            PracticeDrill.MatchingPairs("b2_2_p_m1", WeakSkillTag.VOCAB, Speaker.ALI, "Science & Tech alfaaz milayein:", listOf("die Forschung" to "tehqiq", "der Datenschutz" to "privacy", "der Fortschritt" to "taraqqi", "nachhaltig" to "paidaar"), "Shandar! Yeh B2 Lesen texts mein baar baar aate hain."),
            PracticeDrill.RepeatAfterCharacter("b2_2_p_s1", WeakSkillTag.SPRECHEN, Speaker.ALI, "Diese Entwicklung hat weitreichende Auswirkungen.", "Is taraqqi ke door-ras asraat hain.", "'weitreichende' = vait-rai-chen-de."),
            PracticeDrill.ListenAndChoose("b2_2_p_l2", WeakSkillTag.HOEREN, Speaker.HERR_WEBER, "Das Gerät ist sofort einsatzbereit und einfach bedienbar.", "Device kaisa hai?", listOf("Foran tayar aur aasani se chalne wala", "Kharab", "Sirf expert ke liye"), 0, "'-bar' = kiya ja sakta hai ('bedienbar' = operable)!")
        ),
        testSetA = listOf(
            ChapterTestItem.ListeningMcq("b2_2_ta_h1", speaker = Speaker.SARA, audioGerman = "Die gesammelten Daten sind verschlüsselt zu speichern.", promptRomanUrdu = "Hören: Jama shuda data kaise save karna lazmi hai?", options = listOf("Encrypted (verschlüsselt) karke", "Print karke", "Delete karke"), correctIndex = 0, explanationRomanUrdu = "'verschlüsselt zu speichern' = encrypt kar ke save karna lazmi hai!"),
            ChapterTestItem.ListeningMcq("b2_2_ta_h2", speaker = Speaker.ALI, audioGerman = "Erneuerbare Energien ersetzen immer häufiger fossile Brennstoffe.", promptRomanUrdu = "Hören: Fossile fuel ki jagah kya aa raha hai?", options = listOf("Tajdeed-pazeer energy (solar/wind)", "Koyla", "Lakri"), correctIndex = 0, explanationRomanUrdu = "'Erneuerbare Energien' = renewable energy!"),
            ChapterTestItem.SpeakingPromptItem("b2_2_ta_s1", speaker = Speaker.SARA, targetGerman = "Das Problem lässt sich gemeinsam lösen.", romanUrduMeaning = "Yeh masla mil kar hal kiya ja sakta hai.", pronunciationTip = "'lässt' = laest."),
            ChapterTestItem.ReadingMcq("b2_2_ta_l1", speaker = Speaker.HERR_WEBER, passageGerman = "Während die einen in der künstlichen Intelligenz enorme Chancen sehen, weisen Kritiker auf fehlende Transparenz und mögliche Arbeitsplatzverluste hin.", promptRomanUrdu = "Lesen: Critics (Kritiker) ko kis cheez ki fikar hai?", options = listOf("Shaffafiyat ki kami aur jobs ka nuqsaan", "Internet ki raftaar", "Screen size"), correctIndex = 0, explanationRomanUrdu = "'fehlende Transparenz und Arbeitsplatzverluste'."),
            ChapterTestItem.WritingPromptItem("b2_2_ta_w1", speaker = Speaker.SARA, promptRomanUrdu = "Schreiben: Ek Passiversatz sentence ('lässt sich ...' ya 'ist zu ...' ya '-bar') likhein.", hintRomanUrdu = "Shamil karein: 'lässt'/'laesst'+'sich' YA 'ist'+'zu' YA 'lösbar'/'machbar' (min 4 alfaaz).", requiredKeywordsAnyGroup = listOf(listOf("lässt", "laesst", "ist", "sind"), listOf("sich", "zu", "lösbar", "loesbar", "machbar", "bedienbar", "messbar")), minWords = 4, sampleAnswerGerman = "Dieses Gerät lässt sich einfach bedienen.", explanationRomanUrdu = "Passiversatzformen = B2 writing ki khaas pehchan!")
        ),
        testSetB = listOf(
            ChapterTestItem.ListeningMcq("b2_2_tb_h1", speaker = Speaker.HERR_WEBER, audioGerman = "Die schnell wachsende Nachfrage fordert neue Investitionen.", promptRomanUrdu = "Hören: Tezi se barhti demand ko kya chahiye?", options = listOf("Nayi sarmayakari (Investitionen)", "Kam kaam", "Chhuttiyan"), correctIndex = 0, explanationRomanUrdu = "'wachsende Nachfrage' = growing demand (Partizip I)!"),
            ChapterTestItem.ListeningMcq("b2_2_tb_h2", speaker = Speaker.SARA, audioGerman = "Alle Schritte müssen lückenlos dokumentiert werden.", promptRomanUrdu = "Hören: Har step ko kaise record karna hai?", options = listOf("Mukammal / bina kisi gap ke", "Sirf zubaani", "Jaldi se adha"), correctIndex = 0, explanationRomanUrdu = "'lückenlos' = completely without gaps!"),
            ChapterTestItem.SpeakingPromptItem("b2_2_tb_s1", speaker = Speaker.ALI, targetGerman = "Datenschutz ist im digitalen Zeitalter unerlässlich.", romanUrduMeaning = "Digital daur mein data privacy na-guzir hai.", pronunciationTip = "'unerlässlich' = un-er-laes-lich."),
            ChapterTestItem.ReadingMcq("b2_2_tb_l1", speaker = Speaker.ALI, passageGerman = "Ein durch Tests bestätigtes Ergebnis beweist, dass sich Stromverbrauch durch kluge Steuerung um zwanzig Prozent senken lässt.", promptRomanUrdu = "Lesen: Smart control se bijli ka kharch kitna kam ho sakta hai?", options = listOf("20%", "5%", "80%"), correctIndex = 0, explanationRomanUrdu = "'um zwanzig Prozent senken lässt' = 20% kam!"),
            ChapterTestItem.WritingPromptItem("b2_2_tb_w1", speaker = Speaker.SARA, promptRomanUrdu = "Schreiben: Tech ya AI ke asar par apni rai likhein ('Auswirkungen' ya 'Fortschritt').", hintRomanUrdu = "Shamil karein: 'auswirkungen'/'fortschritt'/'forschung'/'datenschutz' (min 5 alfaaz).", requiredKeywordsAnyGroup = listOf(listOf("auswirkungen", "fortschritt", "forschung", "datenschutz", "nachhaltig", "ki"), listOf("hat", "ist", "sind", "wichtig", "verändert", "veraendert")), minWords = 5, sampleAnswerGerman = "Der Fortschritt hat große Auswirkungen auf unsere Arbeit.", explanationRomanUrdu = "Clear academic noun + accurate verb = B2 polish!")
        ),
        reLessonsByTag = mapOf(
            WeakSkillTag.GRAMMAR to ReLessonCard(WeakSkillTag.GRAMMAR, Speaker.SARA, "Passiversatz Quick Fix", "kann gemacht werden → lässt sich machen / ist zu machen / ist machbar. Partizip I (-end) = active ongoing!", listOf(GrammarExample("Die Datei ist leicht zu öffnen.", "ist zu öffnen", "File aasani se kholi ja sakti hai.")), "Teenon forms same meaning deti hain!"),
            WeakSkillTag.HOEREN to ReLessonCard(WeakSkillTag.HOEREN, Speaker.ALI, "Hören Quick Fix: Science Terms", "erneuerbar (renewable), verschlüsselt (encrypted), lückenlos (bina gap).", listOf(GrammarExample("Das Signal ist stabil.", "stabil", "Signal mustahkam hai.")), "Long adjectives ke root word pakrein."),
            WeakSkillTag.LESEN to ReLessonCard(WeakSkillTag.LESEN, Speaker.SARA, "Lesen Quick Fix: Partizip Links", "'ein durch Tests bestätigtes Ergebnis' = a result confirmed by tests.", listOf(GrammarExample("der neu entwickelte Motor", "entwickelte", "naya tayar shuda engine.")), "Article se noun tak poora phrase ek unit hai."),
            WeakSkillTag.SCHREIBEN to ReLessonCard(WeakSkillTag.SCHREIBEN, Speaker.SARA, "Schreiben Quick Fix: Precision", "'auf etwas hinweisen' = isharah karna, 'senken' = kam karna, 'steigern' = barhana.", listOf(GrammarExample("Studien weisen auf Risiken hin.", "weisen ... hin", "Studies khatraat ki taraf isharah karti hain.")), "Repeated 'gut/schlecht' se bachein."),
            WeakSkillTag.SPRECHEN to ReLessonCard(WeakSkillTag.SPRECHEN, Speaker.ALI, "Sprechen Quick Fix: Tech Fluency", "'Künstliche Intelligenz' = Kuenst-li-che In-te-li-gents.", listOf(GrammarExample("Nachhaltige Technik spart Ressourcen.", "Ressourcen", "Paidaar technology wasail bachati hai.")), "Skip bina penalty allowed."),
            WeakSkillTag.VOCAB to ReLessonCard(WeakSkillTag.VOCAB, Speaker.SARA, "Vocabulary Quick Fix: Tech", "die Forschung, der Datenschutz, der Fortschritt, die Auswirkung, nachhaltig.", listOf(GrammarExample("Welche Auswirkungen hat KI?", "Auswirkungen", "AI ke kya asraat hain?") ), "Collocations ke saath parhein.")
        )
    )
}
