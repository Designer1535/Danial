package com.example.data.course.units

import com.example.data.course.*

object UnitB2_4ChapterFlowData {
    val content = ChapterFlowContent(
        unitId = "B2_4",
        code = "B2-4",
        titleGerman = "Argumentation & Schreiben",
        subtitleRomanUrdu = "Stellungnahme, Beschwerde aur structured essays",
        nextUnitTitle = "B2-5: Goethe B2 Prüfungstraining",
        learnWords = listOf(
            LearnWordSlide("b2_4_stellungnahme", Speaker.SARA, "Stellungnahme", WordGender.DIE, "die Stellungnahmen", "mukammal rai / essay", "In meiner Stellungnahme wäge ich beide Seiten sorgfältig ab.", "Apni rai mein main dono pehluon ko ghaur se tolta hoon.", "Sara: Goethe B2 Schreiben Teil 1 = Forumbeitrag / Stellungnahme!", WordVisualKey.WORK_EMAIL),
            LearnWordSlide("b2_4_beschwerde", Speaker.HERR_WEBER, "Beschwerde", WordGender.DIE, "die Beschwerden", "shikayat (complaint)", "Wegen des mangelhaften Services reiche ich eine Beschwerde ein.", "Kharab service ki wajah se main shikayat darj kar raha hoon.", "Herr Weber: 'eine Beschwerde einreichen' + polite tone = full marks!", WordVisualKey.PRICE_TAG),
            LearnWordSlide("b2_4_argument", Speaker.ALI, "Argument", WordGender.DAS, "die Argumente", "daleel (argument)", "Ein überzeugendes Argument stützt sich auf Fakten.", "Qail karne wali daleel haqaiq par mabni hoti hai.", "Ali: Har argument ka formula: Behauptung + Begründung + Beispiel!", WordVisualKey.BOOK_QUESTION),
            LearnWordSlide("b2_4_widersprechen", Speaker.SARA, "widersprechen", WordGender.NONE, "", "ikhtilaf karna (disagree)", "Dieser Ansicht muss ich entschieden widersprechen.", "Is khayal se mujhe sakhti se ikhtilaf karna parega.", "Sara: 'widersprechen' Dativ leta hai: Ich widerspreche DIR / dieser Ansicht!", WordVisualKey.OFFICE_MEETING),
            LearnWordSlide("b2_4_begruendung", Speaker.ALI, "Begründung", WordGender.DIE, "die Begründungen", "wajeh / daleel (reason)", "Eine klare Begründung macht den Text glaubwürdig.", "Saaf wajeh likhai ko qabil-e-aitmad banati hai.", "Ali: 'aus diesem Grund' = is wajeh se!", WordVisualKey.MAP_COMPASS),
            LearnWordSlide("b2_4_fazit", Speaker.HERR_WEBER, "Fazit", WordGender.DAS, "", "nateeja / khulasa", "Mein Fazit lautet: Kooperation bringt langfristig am meisten.", "Mera khulasa yeh hai keh taawun sab se zyada faida deta hai.", "Herr Weber: Essay ko hamesha sharp 1-sentence Fazit par khatam karein!", WordVisualKey.PUNCTUAL_WATCH)
        ),
        grammarTip = ShortGrammarTip(
            id = "b2_4_tip_nominal",
            speaker = Speaker.SARA,
            title = "Komplexe Konnektoren & Nominalstil",
            oneLineIdeaRomanUrdu = "Verb wale clause ko crisp Noun phrase mein badalna (Nominalstil) aur high-level connectors ('indem', 'sofern', 'infolgedessen')!",
            formula = "Weil es regnet → Wegen des Regens  •  indem (zariye se)  •  infolgedessen (nateeje mein)",
            examples = listOf(
                GrammarExample("Trotz des starken Verkehrs erschien Ali pünktlich.", "Trotz + Genitiv", "Tez traffic ke bawajood Ali waqt par aaya."),
                GrammarExample("Man lernt besser, indem man regelmäßig spricht.", "indem ... spricht", "Insaan baqaidgi se bol kar behtar seekhta hai."),
                GrammarExample("Die Preise stiegen; infolgedessen sank die Nachfrage.", "infolgedessen sank", "Qeematein barhein; nateeje mein demand giri.")
            ),
            commonMistakeRomanUrdu = "Genitiv yaad rakhein: wegen / trotz / während / statt + Genitiv (des/der)!"
        ),
        dialogueTitle = "B2 Essay & Complaint Review",
        dialogueLines = listOf(
            DialogueLine(Speaker.ALI, "Sara, wie kann ich meine Stellungnahme überzeugender formulieren?", "Sara, main apna essay zyada qail karne wala kaise likhoon?"),
            DialogueLine(Speaker.SARA, "Statt nur 'weil' zu nutzen, probiere 'aufgrund', 'indem' oder 'infolgedessen'.", "Sirf 'weil' ke bajaye 'aufgrund', 'indem' ya 'infolgedessen' try karo."),
            DialogueLine(Speaker.HERR_WEBER, "Und bei einer Beschwerde gilt: sachlich bleiben, trotz des Ärgers!", "Aur shikayat mein usool hai: ghusse ke bawajood professional rahein!"),
            DialogueLine(Speaker.ALI, "Mein Fazit lautet also: Struktur plus präzise Wortwahl ergibt B2!", "To mera khulasa yeh hua: saaf tartib + durust alfaaz = B2!")
        ),
        practiceDrills = listOf(
            PracticeDrill.ListenAndChoose("b2_4_p_l1", WeakSkillTag.HOEREN, Speaker.SARA, "Trotz der hohen Kosten entscheiden sich viele für Qualität.", "Zyada qeemat ke bawajood log kya chunte hain?", listOf("Quality (Qualität)", "Kharab cheez", "Kuch nahi"), 0, "'Trotz der hohen Kosten' = mehnge hone ke bawajood!"),
            PracticeDrill.TapTheWords("b2_4_p_t1", WeakSkillTag.GRAMMAR, Speaker.SARA, "Nominalstil banayein: 'Baarish ki wajeh se'", listOf("wegen", "des", "starken", "Regens"), listOf("Regens", "des", "wegen", "starken", "weil"), "'wegen' ke saath Genitiv ('des ... -s') aata hai!"),
            PracticeDrill.MatchingPairs("b2_4_p_m1", WeakSkillTag.VOCAB, Speaker.ALI, "Essay & Complaint alfaaz milayein:", listOf("die Stellungnahme" to "essay / rai", "die Beschwerde" to "shikayat", "widersprechen" to "ikhtilaf karna", "das Fazit" to "khulasa"), "Zabardast! B2 Schreiben ke liye yeh sab se powerful toolkit hai."),
            PracticeDrill.RepeatAfterCharacter("b2_4_p_s1", WeakSkillTag.SPRECHEN, Speaker.HERR_WEBER, "Man erreicht mehr, indem man ruhig argumentiert.", "Sukoon se daleel de kar insaan zyada hasil karta hai.", "'indem' = in-deem (by doing...)."),
            PracticeDrill.ListenAndChoose("b2_4_p_l2", WeakSkillTag.HOEREN, Speaker.ALI, "Die Lieferung verzögerte sich; infolgedessen bitten wir um Entschuldigung.", "'infolgedessen' ka kya matlab hai?", listOf("Is ke nateeje mein", "Is ke bawajood", "Is se pehle"), 0, "'infolgedessen' = consequently / nateeje mein!")
        ),
        testSetA = listOf(
            ChapterTestItem.ListeningMcq("b2_4_ta_h1", speaker = Speaker.HERR_WEBER, audioGerman = "Aufgrund eines technischen Defekts fällt der Kurs heute aus.", promptRomanUrdu = "Hören: Aaj class kyun cancel hui?", options = listOf("Technical kharabi ki wajeh se", "Holiday ki wajeh se", "Teacher bimar tha"), correctIndex = 0, explanationRomanUrdu = "'Aufgrund eines technischen Defekts' = technical fault ki wajeh se!"),
            ChapterTestItem.ListeningMcq("b2_4_ta_h2", speaker = Speaker.SARA, audioGerman = "Sofern alle einverstanden sind, beginnen wir um neun.", promptRomanUrdu = "Hören: Class 9 baje kab shuru hogi?", options = listOf("Baa-shart-e-keh sab razi hon", "Kabhi nahi", "Raat ko"), correctIndex = 0, explanationRomanUrdu = "'Sofern' = provided that / agar sab razi hon!"),
            ChapterTestItem.SpeakingPromptItem("b2_4_ta_s1", speaker = Speaker.SARA, targetGerman = "Dieser Meinung muss ich leider widersprechen.", romanUrduMeaning = "Is rai se mujhe afsos ikhtilaf karna parega.", pronunciationTip = "'widersprechen' = vee-der-shpre-chen."),
            ChapterTestItem.ReadingMcq("b2_4_ta_l1", speaker = Speaker.ALI, passageGerman = "Eine wirksame Beschwerde nennt den genauen Sachverhalt, verzichtet auf Beleidigungen und formuliert am Ende eine konkrete Erwartung.", promptRomanUrdu = "Lesen: Achi complaint email mein kya NAHI hona chahiye?", options = listOf("Bad-tameezi / gaaliyan (Beleidigungen)", "Facts / Sachverhalt", "Clear request / Erwartung"), correctIndex = 0, explanationRomanUrdu = "'verzichtet auf Beleidigungen' = bad-tameezi se parhez!"),
            ChapterTestItem.WritingPromptItem("b2_4_ta_w1", speaker = Speaker.SARA, promptRomanUrdu = "Schreiben: Ek B2 connector ('wegen', 'trotz', 'indem', 'sofern', ya 'infolgedessen') use karein.", hintRomanUrdu = "Shamil karein: 'wegen'/'trotz'/'indem'/'sofern'/'infolgedessen'/'aufgrund' (min 5 alfaaz).", requiredKeywordsAnyGroup = listOf(listOf("wegen", "trotz", "indem", "sofern", "infolgedessen", "aufgrund")), minWords = 5, sampleAnswerGerman = "Man lernt schneller, indem man jeden Tag übt.", explanationRomanUrdu = "Variety of connectors = immediate B2 upgrade!")
        ),
        testSetB = listOf(
            ChapterTestItem.ListeningMcq("b2_4_tb_h1", speaker = Speaker.ALI, audioGerman = "Anstelle eines Telefonats schickte ich eine sachliche E-Mail.", promptRomanUrdu = "Hören: Ali ne call ke bajaye kya kiya?", options = listOf("Professional email bheji", "Ghar chala gaya", "Letter phaara"), correctIndex = 0, explanationRomanUrdu = "'Anstelle' = ki jagah (instead of)!"),
            ChapterTestItem.ListeningMcq("b2_4_tb_h2", speaker = Speaker.HERR_WEBER, audioGerman = "Ich fordere eine angemessene Erstattung bis Ende des Monats.", promptRomanUrdu = "Hören: Speaker kya mutalba kar raha hai?", options = listOf("Munasib refund / wapsi", "Nayi car", "Extra class"), correctIndex = 0, explanationRomanUrdu = "'angemessene Erstattung' = proper refund!"),
            ChapterTestItem.SpeakingPromptItem("b2_4_tb_s1", speaker = Speaker.ALI, targetGerman = "Zusammenfassend lässt sich festhalten, dass Dialog zählt.", romanUrduMeaning = "Khulasa yeh hai keh guftagu sab se ahem hai.", pronunciationTip = "'festhalten' = fest-hal-ten."),
            ChapterTestItem.ReadingMcq("b2_4_tb_l1", speaker = Speaker.SARA, passageGerman = "Wer eine überzeugende Stellungnahme verfasst, verbindet jedes Argument mit einer nachvollziehbaren Begründung und einem passenden Beispiel.", promptRomanUrdu = "Lesen: Strong essay ka teen-hissa formula kya hai?", options = listOf("Argument + Reason + Example", "Sirf title", "Sirf signature"), correctIndex = 0, explanationRomanUrdu = "'Argument + Begründung + Beispiel'!"),
            ChapterTestItem.WritingPromptItem("b2_4_tb_w1", speaker = Speaker.SARA, promptRomanUrdu = "Schreiben: Ek polite B2 complaint line likhein ('Beschwerde' ya 'Erstattung' ya 'Mangel').", hintRomanUrdu = "Shamil karein: 'beschwerde'/'erstattung'/'mangel'/'leider' (min 5 alfaaz).", requiredKeywordsAnyGroup = listOf(listOf("beschwerde", "erstattung", "mangel", "leider", "enttäuscht", "enttaeuscht"), listOf("ich", "wir", "bitte")), minWords = 5, sampleAnswerGerman = "Leider entspricht das Produkt nicht meiner Erwartung, daher bitte ich um Erstattung.", explanationRomanUrdu = "Polite + firm = German B2 complaint mastery!")
        ),
        reLessonsByTag = mapOf(
            WeakSkillTag.GRAMMAR to ReLessonCard(WeakSkillTag.GRAMMAR, Speaker.SARA, "Nominalstil & Genitiv Quick Fix", "weil → wegen/aufgrund + Genitiv; obwohl → trotz + Genitiv; statt dass → anstelle + Genitiv.", listOf(GrammarExample("Aufgrund des Sturms blieben alle zu Hause.", "Aufgrund des Sturms", "Toofan ki wajeh se sab ghar rahe.")), "Genitiv masculine/neuter mein '-s' lagta hai!"),
            WeakSkillTag.HOEREN to ReLessonCard(WeakSkillTag.HOEREN, Speaker.HERR_WEBER, "Hören Quick Fix: Logical Links", "infolgedessen (result), sofern (condition), anstelle (replacement).", listOf(GrammarExample("Trotz allem hat es geklappt.", "Trotz allem", "Sab ke bawajood yeh ho gaya.")), "Linkers direction batate hain!"),
            WeakSkillTag.LESEN to ReLessonCard(WeakSkillTag.LESEN, Speaker.SARA, "Lesen Quick Fix: Complaint Structure", "Sachverhalt (facts) → Problem → Lösung/Frist → Polite closing.", listOf(GrammarExample("Ich bitte um eine baldige Klärung.", "Klärung", "Main jald hal ki guzarish karta hoon.")), "Tone hamesha 'sachlich' (professional) hota hai."),
            WeakSkillTag.SCHREIBEN to ReLessonCard(WeakSkillTag.SCHREIBEN, Speaker.SARA, "Schreiben Quick Fix: 3-Step Argument", "1) These (claim), 2) Begründung (why), 3) Beispiel (example)!", listOf(GrammarExample("Ein Beispiel dafür ist der Nahverkehr.", "Ein Beispiel dafür", "Iski ek misaal public transport hai.")), "Paragraph breaks saaf rakhein."),
            WeakSkillTag.SPRECHEN to ReLessonCard(WeakSkillTag.SPRECHEN, Speaker.ALI, "Sprechen Quick Fix: Countering", "'Ich gebe Ihnen recht, allerdings ...' = shandar disagreement!", listOf(GrammarExample("Hier möchte ich einen Punkt ergänzen.", "ergänzen", "Main ek point add karna chahta hoon.")), "Skip bina penalty allowed."),
            WeakSkillTag.VOCAB to ReLessonCard(WeakSkillTag.VOCAB, Speaker.SARA, "Vocabulary Quick Fix: Writing", "die Stellungnahme, die Beschwerde, die Begründung, das Argument, das Fazit.", listOf(GrammarExample("Das Argument überzeugt mich völlig.", "überzeugt", "Yeh daleel mujhe poori tarah qail karti hai.")), "Practice 1 short paragraph daily!")
        )
    )
}
