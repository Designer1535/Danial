package com.example.data.course.units

import com.example.data.course.*

object UnitB1_6ChapterFlowData {
    val content = ChapterFlowContent(
        unitId = "B1_6",
        code = "B1-6",
        titleGerman = "Goethe B1 Prüfungstraining",
        subtitleRomanUrdu = "Imtehan ki strategies aur final B1 revision",
        nextUnitTitle = "B2-1: Beruf & Verhandlungen",
        learnWords = listOf(
            LearnWordSlide("b1_6_pruefung", Speaker.SARA, "Prüfung", WordGender.DIE, "die Prüfungen", "imtehan (exam)", "Die Goethe-B1-Prüfung hat vier Module.", "Goethe B1 exam ke chaar hissay hain.", "Sara: Hören, Lesen, Schreiben, Sprechen — har module 60% par pass!", WordVisualKey.BOOK_QUESTION),
            LearnWordSlide("b1_6_zeitmanagement", Speaker.HERR_WEBER, "Zeitmanagement", WordGender.DAS, "", "waqt ka sahih istemal", "Gutes Zeitmanagement hilft besonders beim Lesen.", "Waqt ki achi planning khaas kar reading mein madad karti hai.", "Herr Weber: Kisi 1 sawal par atakna nahi — aage barho aur baad mein wapas aao!", WordVisualKey.PUNCTUAL_WATCH),
            LearnWordSlide("b1_6_anrede", Speaker.SARA, "Anrede", WordGender.DIE, "die Anreden", "salutation / khitaab", "Achten Sie in E-Mails auf die richtige Anrede.", "Email mein sahih salutation (du vs Sie) par dhyan dein.", "Sara: Dost = 'Lieber Ali,', Boss/Office = 'Sehr geehrter Herr Weber,'!", WordVisualKey.WORK_EMAIL),
            LearnWordSlide("b1_6_schluesselwort", Speaker.ALI, "Schlüsselwort", WordGender.DAS, "die Schlüsselwörter", "ahem lafz (keyword)", "Markieren Sie vor dem Hören jedes Schlüsselwort.", "Sunne se pehle har keyword underline kar lein.", "Ali: Har lafz samajhna zaroori nahi — sirf main points pakrein!", WordVisualKey.BOOK_QUESTION),
            LearnWordSlide("b1_6_hoerpausen", Speaker.SARA, "Pause", WordGender.DIE, "die Pausen", "waqfa / break", "Nutzen Sie jede Pause, um die nächste Aufgabe zu lesen.", "Har break ko agla sawal parhne ke liye istemal karein.", "Sara: Yeh trick Goethe Hören mein sab se zyada score bachati hai!", WordVisualKey.PUNCTUAL_WATCH),
            LearnWordSlide("b1_6_zertifikat", Speaker.HERR_WEBER, "Zertifikat", WordGender.DAS, "die Zertifikate", "sanad / certificate", "Nach dem Bestehen erhalten Sie Ihr offizielles Zertifikat.", "Pass hone par aapko official certificate milta hai.", "Herr Weber: B1 pass karne ke baad hum seedhe Goethe B2 ki taraf barhenge!", WordVisualKey.MAP_COMPASS)
        ),
        grammarTip = ShortGrammarTip(
            id = "b1_6_tip_exam",
            speaker = Speaker.SARA,
            title = "Goethe B1 Golden Checklist (4 Module)",
            oneLineIdeaRomanUrdu = "Exam pass karne ke liye perfect German nahi, balkeh CLEAR structure, saaf connectors aur task ke saare points poore karna zaroori hai!",
            formula = "Lesen (65 min) • Hören (40 min) • Schreiben (60 min) • Sprechen (15 min)",
            examples = listOf(
                GrammarExample("Deshalb kann ich leider nicht teilnehmen.", "Deshalb kann", "Isliye main afsos shirkat nahi kar sakta."),
                GrammarExample("Obwohl es schwer war, habe ich bestanden.", "Obwohl ... war", "Agarcha mushkil tha, main pass ho gaya."),
                GrammarExample("Vielen Dank im Voraus für Ihre Antwort.", "im Voraus", "Aapke jawab ka pehle se shukriya.")
            ),
            commonMistakeRomanUrdu = "Ghalat: Task ka 1 bullet point chhor dena.  •  Sahih: Schreiben mein har point par 2–3 lines lazmi likhein!"
        ),
        dialogueTitle = "B1 Exam Se Ek Din Pehle",
        dialogueLines = listOf(
            DialogueLine(Speaker.ALI, "Sara, morgen ist die B1-Prüfung! Ich bin ein bisschen nervös.", "Sara, kal B1 ka exam hai! Mujhe thori ghabrahat ho rahi hai."),
            DialogueLine(Speaker.SARA, "Das ist ganz normal! Du hast alle Themen geübt und kannst sicher sprechen.", "Yeh bilkul normal hai! Tumne saare topics practice kiye hain aur confidence se bol sakte ho."),
            DialogueLine(Speaker.HERR_WEBER, "Vergessen Sie nicht, vor dem Schreiben alle Punkte zu prüfen und klar zu gliedern.", "Likhne se pehle saare points check karna aur saaf tartib dena na bhoolna."),
            DialogueLine(Speaker.ALI, "Danke euch beiden! Nach B1 werde ich direkt mit B2 weitermachen.", "Dono ka shukriya! B1 ke baad main seedhe B2 shuru karunga.")
        ),
        practiceDrills = listOf(
            PracticeDrill.ListenAndChoose("b1_6_p_l1", WeakSkillTag.HOEREN, Speaker.SARA, "Die Leseverstehen-Prüfung dauert fünfundsechzig Minuten.", "Lesen module kitni der ka hai?", listOf("65 minute", "35 minute", "90 minute"), 0, "'fünfundsechzig' = 65 minutes!"),
            PracticeDrill.TapTheWords("b1_6_p_t1", WeakSkillTag.GRAMMAR, Speaker.SARA, "Formal email closing banayein:", listOf("Vielen", "Dank", "im", "Voraus"), listOf("Voraus", "im", "Dank", "Vielen", "bitte"), "'Vielen Dank im Voraus' = advance mein shukriya!"),
            PracticeDrill.MatchingPairs("b1_6_p_m1", WeakSkillTag.VOCAB, Speaker.HERR_WEBER, "Exam alfaaz milayein:", listOf("die Prüfung" to "imtehan", "das Schlüsselwort" to "keyword", "die Anrede" to "salutation", "das Zertifikat" to "sanad"), "B1 Revision strong hai — ab mock test style sawal karein!"),
            PracticeDrill.RepeatAfterCharacter("b1_6_p_s1", WeakSkillTag.SPRECHEN, Speaker.ALI, "Ich bin gut vorbereitet und schaffe das!", "Main achi tarah tayar hoon aur yeh kar lunga!", "Confidence ke saath bolein — examiners fluency aur energy dekhte hain!"),
            PracticeDrill.ListenAndChoose("b1_6_p_l2", WeakSkillTag.HOEREN, Speaker.HERR_WEBER, "Bitte schreiben Sie mindestens achtzig Wörter.", "Kam az kam kitne alfaaz likhne hain?", listOf("80 alfaaz", "18 alfaaz", "180 alfaaz"), 0, "'achtzig' = 80 Wörter!")
        ),
        testSetA = listOf(
            ChapterTestItem.ListeningMcq("b1_6_ta_h1", speaker = Speaker.SARA, audioGerman = "Jedes Modul gilt ab sechzig Prozent als bestanden.", promptRomanUrdu = "Hören: Goethe B1 ka har module kitne % par pass hota hai?", options = listOf("50%", "60%", "85%"), correctIndex = 1, explanationRomanUrdu = "'ab sechzig Prozent' = 60% par pass!"),
            ChapterTestItem.ListeningMcq("b1_6_ta_h2", speaker = Speaker.ALI, audioGerman = "Im Schreiben Teil eins schreibst du eine E-Mail an einen Freund.", promptRomanUrdu = "Hören: Schreiben Teil 1 mein kaisa text hota hai?", options = listOf("Dost ko informal email", "Newspaper article", "Contract"), correctIndex = 0, explanationRomanUrdu = "'E-Mail an einen Freund' = informal (du)!"),
            ChapterTestItem.SpeakingPromptItem("b1_6_ta_s1", speaker = Speaker.ALI, targetGerman = "Vielen Dank im Voraus für Ihre schnelle Antwort.", romanUrduMeaning = "Aapke jaldi jawab ka pehle se shukriya.", pronunciationTip = "'Voraus' = For-aus."),
            ChapterTestItem.ReadingMcq("b1_6_ta_l1", speaker = Speaker.HERR_WEBER, passageGerman = "Prüfungshinweis: Lesen Sie zuerst die Fragen, markieren Sie wichtige Wörter und suchen Sie erst dann die passenden Stellen im Text.", promptRomanUrdu = "Lesen: Exam tip ke mutabiq sab se pehle kya parhein?", options = listOf("Sawal (Fragen)", "Dictionary", "Aakhri page"), correctIndex = 0, explanationRomanUrdu = "'Lesen Sie zuerst die Fragen' = pehle sawal parhein!"),
            ChapterTestItem.WritingPromptItem("b1_6_ta_w1", speaker = Speaker.SARA, promptRomanUrdu = "Schreiben: Ek chhoti formal email ki opening + closing likhein ('Sehr geehrte...' / 'Mit freundlichen Grüßen').", hintRomanUrdu = "Shamil karein: 'sehr'/'guten', 'danke'/'bitte' aur 'grüßen'/'gruessen' (min 5 alfaaz).", requiredKeywordsAnyGroup = listOf(listOf("sehr", "guten", "liebe", "lieber"), listOf("danke", "bitte", "möchte", "moechte"), listOf("grüßen", "gruessen", "grüße", "gruesse")), minWords = 5, sampleAnswerGerman = "Sehr geehrter Herr Weber, vielen Dank für die E-Mail. Mit freundlichen Grüßen.", explanationRomanUrdu = "Anrede + Inhalt + Gruß = full format marks!")
        ),
        testSetB = listOf(
            ChapterTestItem.ListeningMcq("b1_6_tb_h1", speaker = Speaker.HERR_WEBER, audioGerman = "Denken Sie an Ihren Reisepass oder Personalausweis am Prüfungstag.", promptRomanUrdu = "Hören: Exam ke din saath kya laana lazmi hai?", options = listOf("Passport ya ID card", "Laptop", "Umbrella"), correctIndex = 0, explanationRomanUrdu = "'Reisepass oder Personalausweis' = ID lazmi hai!"),
            ChapterTestItem.ListeningMcq("b1_6_tb_h2", speaker = Speaker.SARA, audioGerman = "Im Sprechen Teil drei reagiert man spontan auf Fragen des Prüfers.", promptRomanUrdu = "Hören: Sprechen ke aakhir mein kya hota hai?", options = listOf("Sawal-jawab (spontan)", "Sirf likhna", "Silent reading"), correctIndex = 0, explanationRomanUrdu = "'spontan auf Fragen' = sawalon ke fori jawab!"),
            ChapterTestItem.SpeakingPromptItem("b1_6_tb_s1", speaker = Speaker.SARA, targetGerman = "Darf ich kurz nachfragen, wie Sie das meinen?", romanUrduMeaning = "Kya main thora pooch sakta hoon keh aapka kya matlab hai?", pronunciationTip = "Exam mein samajh na aaye to yeh polite line use karein!"),
            ChapterTestItem.ReadingMcq("b1_6_tb_l1", speaker = Speaker.ALI, passageGerman = "Wer bei der Prüfung einen Fehler bemerkt, sollte nicht in Panik geraten. Eine kurze Selbstkorrektur wird von den Prüfern sogar positiv bewertet.", promptRomanUrdu = "Lesen: Bolte hue ghalti ho jaye to kya karna chahiye?", options = listOf("Ghabraye baghair khud theek (Selbstkorrektur) kar lein", "Chup ho jayein", "Kamra chhor dein"), correctIndex = 0, explanationRomanUrdu = "'Selbstkorrektur wird positiv bewertet' = khud theek karna acha mana jata hai!"),
            ChapterTestItem.WritingPromptItem("b1_6_tb_w1", speaker = Speaker.SARA, promptRomanUrdu = "Schreiben: Ek chhota B1 reflection sentence likhein (aap kyun German seekhte hain).", hintRomanUrdu = "Shamil karein: 'ich', 'deutsch' aur 'weil'/'um'/'b2' (min 5 alfaaz).", requiredKeywordsAnyGroup = listOf(listOf("ich"), listOf("deutsch"), listOf("weil", "um", "b1", "b2", "lernen", "arbeiten")), minWords = 5, sampleAnswerGerman = "Ich lerne Deutsch, weil ich B2 bestehen möchte.", explanationRomanUrdu = "Mubarak ho! Ab aap **Goethe B2** level ke liye ready hain!")
        ),
        reLessonsByTag = mapOf(
            WeakSkillTag.GRAMMAR to ReLessonCard(WeakSkillTag.GRAMMAR, Speaker.SARA, "B1 Final Grammar Checklist", "Position 2 = conjugated verb; weil/dass/wenn/obwohl/als = verb END mein; Passiv = werden + Partizip II.", listOf(GrammarExample("Obwohl ich müde bin, lerne ich weiter.", "Obwohl ... bin", "Agarcha thaka hoon, phir bhi parhta hoon.")), "Har email bhejne se pehle verb positions check karein!"),
            WeakSkillTag.HOEREN to ReLessonCard(WeakSkillTag.HOEREN, Speaker.ALI, "Hören Quick Fix: Exam Tricks", "Numbers: achtzig (80) vs achtzehn (18), sechzig (60) vs sechzehn (16).", listOf(GrammarExample("Hören dauert vierzig Minuten.", "vierzig = 40", "Hören 40 minute ka hai.")), "Pause mein agle sawal parhein!"),
            WeakSkillTag.LESEN to ReLessonCard(WeakSkillTag.LESEN, Speaker.SARA, "Lesen Quick Fix: Time & Focus", "Keywords underline karein aur distractors ('nur', 'nicht', 'erst') check karein.", listOf(GrammarExample("Das Angebot gilt erst ab Montag.", "erst ab Montag", "Offer Peer se hi shuru hai.")), "Pehle sawal, phir text!"),
            WeakSkillTag.SCHREIBEN to ReLessonCard(WeakSkillTag.SCHREIBEN, Speaker.SARA, "Schreiben Quick Fix: 4 Steps", "1) Anrede, 2) Sab bullet points, 3) Connectors (deshalb/obwohl), 4) Gruß.", listOf(GrammarExample("Ich freue mich auf deine Antwort.", "deine Antwort", "Mujhe tumhare jawab ka intezar hai.")), "Informal = dein/du, Formal = Ihr/Sie."),
            WeakSkillTag.SPRECHEN to ReLessonCard(WeakSkillTag.SPRECHEN, Speaker.ALI, "Sprechen Quick Fix: Don't Freeze", "Agar lafz bhool jayein to simple lafz mein samjhayein — chup rehne se bohat behtar hai!", listOf(GrammarExample("Ich meine damit, dass es wichtig ist.", "Ich meine damit", "Mera matlab yeh hai keh...")), "Skip bina penalty allowed hai."),
            WeakSkillTag.VOCAB to ReLessonCard(WeakSkillTag.VOCAB, Speaker.SARA, "Vocabulary Quick Fix: B1 Core", "die Prüfung, das Schlüsselwort, die Anrede, das Zertifikat, das Zeitmanagement.", listOf(GrammarExample("Herzlichen Glückwunsch zur bestandenen Prüfung!", "Glückwunsch", "Exam pass karne par mubarakbaad!")), "Ab B2 ki duniya khulne wali hai!")
        )
    )
}
