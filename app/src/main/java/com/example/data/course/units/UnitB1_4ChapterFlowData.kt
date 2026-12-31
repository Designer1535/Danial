package com.example.data.course.units

import com.example.data.course.*

object UnitB1_4ChapterFlowData {
    val content = ChapterFlowContent(
        unitId = "B1_4",
        code = "B1-4",
        titleGerman = "Bewerbung & Interview",
        subtitleRomanUrdu = "CV, cover letter aur job interview ki tayari",
        nextUnitTitle = "B1-5: Meinung & Diskussion",
        learnWords = listOf(
            LearnWordSlide("b1_4_lebenslauf", Speaker.HERR_WEBER, "Lebenslauf", WordGender.DER, "die Lebensläufe", "CV / resume", "Bitte senden Sie uns Ihren aktuellen Lebenslauf.", "Meherbani karke apna taza CV bhej dein.", "Herr Weber: Germany mein CV reverse-order (naya kaam upar) mein hota hai!", WordVisualKey.WORK_EMAIL),
            LearnWordSlide("b1_4_anschreiben", Speaker.SARA, "Anschreiben", WordGender.DAS, "die Anschreiben", "cover letter", "Im Anschreiben erklären Sie Ihre Motivation.", "Cover letter mein aap apni wajah/dilchaspi batate hain.", "Sara: Sirf 1 page saaf aur seedha Anschreiben behtareen hota hai!", WordVisualKey.WORK_EMAIL),
            LearnWordSlide("b1_4_vorstellungsgespraech", Speaker.ALI, "Vorstellungsgespräch", WordGender.DAS, "die -e", "job interview", "Morgen habe ich mein erstes Vorstellungsgespräch!", "Kal mera pehla job interview hai!", "Ali: Time se 10 minute pehle pahunchna — punctuality key hai!", WordVisualKey.OFFICE_MEETING),
            LearnWordSlide("b1_4_staerke", Speaker.SARA, "Stärke", WordGender.DIE, "die Stärken", "khubi / taqat (strength)", "Eine meiner Stärken ist Teamfähigkeit.", "Meri ek khubi team mein mil kar kaam karna hai.", "Sara: Interview mein hamesha 1 asli example ke saath apni Stärke batayein!", WordVisualKey.PUNCTUAL_WATCH),
            LearnWordSlide("b1_4_gehalt", Speaker.HERR_WEBER, "Gehalt", WordGender.DAS, "die Gehälter", "tankhwah (salary)", "Über das Gehalt sprechen wir am Ende des Gesprächs.", "Tankhwah ke baare mein hum guftagu ke aakhir mein baat karte hain.", "Herr Weber: Germany mein 'Brutto' (tax se pehle) aur 'Netto' (haath mein) alag hota hai!", WordVisualKey.PRICE_TAG),
            LearnWordSlide("b1_4_zeugnis", Speaker.ALI, "Zeugnis", WordGender.DAS, "die Zeugnisse", "certificate / transcript", "Alle Zeugnisse lege ich der Bewerbung bei.", "Main saare certificates application ke saath laga raha hoon.", "Ali: 'beilegen' = attach karna.", WordVisualKey.BOOK_QUESTION)
        ),
        grammarTip = ShortGrammarTip(
            id = "b1_4_tip_zeit",
            speaker = Speaker.SARA,
            title = "nachdem / bevor / während + Plusquamperfekt",
            oneLineIdeaRomanUrdu = "Do past events ka order batane ke liye: jo PEHLE hua woh Plusquamperfekt (hatte/war + Partizip II) mein 'nachdem' ke saath!",
            formula = "Nachdem ich den Kurs beendet hatte, bewarb ich mich.",
            examples = listOf(
                GrammarExample("Nachdem er studiert hatte, fand er schnell einen Job.", "hatte ... studiert", "Degree ke baad usse jaldi job mil gayi."),
                GrammarExample("Bevor du ins Gespräch gehst, prüfe die Adresse.", "Bevor ... gehst", "Interview mein jaane se pehle address check karo."),
                GrammarExample("Während ich wartete, las ich meine Notizen.", "Während ... wartete", "Intezar ke dauran maine apne notes parhe.")
            ),
            commonMistakeRomanUrdu = "Yaad rakhein: 'nachdem', 'bevor', 'während' teeno verbs ko END mein bhejte hain!"
        ),
        dialogueTitle = "Ali Ka Pehla Job Interview",
        dialogueLines = listOf(
            DialogueLine(Speaker.HERR_WEBER, "Guten Tag, Ali! Schön, dass Sie pünktlich gekommen sind.", "Salam Ali! Khushi hui keh aap waqt par aaye."),
            DialogueLine(Speaker.ALI, "Vielen Dank für die Einladung! Ich freue mich sehr über das Gespräch.", "Dawat ka shukriya! Mujhe is interview ki bohat khushi hai."),
            DialogueLine(Speaker.HERR_WEBER, "Was haben Sie gemacht, nachdem Sie den Deutschkurs abgeschlossen hatten?", "German course khatam karne ke baad aapne kya kiya?"),
            DialogueLine(Speaker.ALI, "Während ich mein Zeugnis erhielt, habe ich bereits ein Praktikum gesucht.", "Jab mujhe certificate mila, maine foran internship dhoondh li thi.")
        ),
        practiceDrills = listOf(
            PracticeDrill.ListenAndChoose("b1_4_p_l1", WeakSkillTag.HOEREN, Speaker.HERR_WEBER, "Schicken Sie bitte Lebenslauf, Anschreiben und Zeugnisse als PDF.", "Application mein kya bhejna hai?", listOf("CV, cover letter aur certificates", "Sirf photo", "Sirf passport"), 0, "Teeno documents ek PDF mein!"),
            PracticeDrill.TapTheWords("b1_4_p_t1", WeakSkillTag.GRAMMAR, Speaker.SARA, "Order banayein: 'Interview se pehle main tayari karta hoon.'", listOf("Bevor", "das", "Gespräch", "beginnt"), listOf("beginnt", "Bevor", "Gespräch", "das", "hat"), "'Bevor' verb ko bilkul END mein le jata hai!"),
            PracticeDrill.MatchingPairs("b1_4_p_m1", WeakSkillTag.VOCAB, Speaker.ALI, "Job interview alfaaz milayein:", listOf("der Lebenslauf" to "CV / resume", "das Anschreiben" to "cover letter", "die Stärke" to "khubi / strength", "das Gehalt" to "tankhwah"), "Zabardast! Yeh alfaaz German job market ke liye lazmi hain."),
            PracticeDrill.RepeatAfterCharacter("b1_4_p_s1", WeakSkillTag.SPRECHEN, Speaker.ALI, "Zu meinen Stärken zählen Zuverlässigkeit und Teamgeist.", "Meri khubiyon mein bharose-mandi aur teamwork shamil hain.", "'Zuverlässigkeit' ahista toote hue bolein: Zu-fer-laes-ich-kait!"),
            PracticeDrill.ListenAndChoose("b1_4_p_l2", WeakSkillTag.HOEREN, Speaker.SARA, "Nachdem ich die E-Mail gelesen hatte, rief ich sofort an.", "Pehle kya kaam hua?", listOf("Email parhi", "Phone call ki", "Office gayi"), 0, "'hatte gelesen' (Plusquamperfekt) = jo PEHLE hua!")
        ),
        testSetA = listOf(
            ChapterTestItem.ListeningMcq("b1_4_ta_h1", speaker = Speaker.HERR_WEBER, audioGerman = "Das Bruttogehalt liegt bei zweitausendfünfhundert Euro pro Monat.", promptRomanUrdu = "Hören: Tax se pehle salary kitni hai?", options = listOf("2500 Euro", "1500 Euro", "3500 Euro"), correctIndex = 0, explanationRomanUrdu = "'zweitausendfünfhundert' = 2500 Euro!"),
            ChapterTestItem.ListeningMcq("b1_4_ta_h2", speaker = Speaker.ALI, audioGerman = "Während des Gesprächs blieb ich ruhig und lächelte.", promptRomanUrdu = "Hören: Interview ke dauran Ali kaisa raha?", options = listOf("Pur-sukoon aur muskurata raha", "Dar gaya", "Ghusse mein tha"), correctIndex = 0, explanationRomanUrdu = "'ruhig und lächelte' = calm aur smiling!"),
            ChapterTestItem.SpeakingPromptItem("b1_4_ta_s1", speaker = Speaker.ALI, targetGerman = "Ich bin sehr motiviert und lerne schnell.", romanUrduMeaning = "Main bohat pur-josh hoon aur jaldi seekhta hoon.", pronunciationTip = "'motiviert' = mo-ti-veert."),
            ChapterTestItem.ReadingMcq("b1_4_ta_l1", speaker = Speaker.SARA, passageGerman = "Stellenanzeige: Wir suchen ab sofort eine freundliche Bürokraft mit guten Deutschkenntnissen (mindestens B1). Bitte senden Sie Ihre Bewerbung per E-Mail.", promptRomanUrdu = "Lesen: Is job ke liye kam az kam kaun sa German level chahiye?", options = listOf("A1", "B1", "C2"), correctIndex = 1, explanationRomanUrdu = "'mindestens B1' = kam az kam B1!"),
            ChapterTestItem.WritingPromptItem("b1_4_ta_w1", speaker = Speaker.SARA, promptRomanUrdu = "Schreiben: Ek sentence 'bevor', 'nachdem', ya 'während' ke saath likhein.", hintRomanUrdu = "Shamil karein: 'bevor'/'nachdem'/'während'/'waehrend' aur 'ich' (min 5 alfaaz).", requiredKeywordsAnyGroup = listOf(listOf("bevor", "nachdem", "während", "waehrend"), listOf("ich", "er", "sie", "wir")), minWords = 5, sampleAnswerGerman = "Bevor ich arbeite, prüfe ich meine E-Mails.", explanationRomanUrdu = "In teeno connectors ke baad verb END mein rakhein!")
        ),
        testSetB = listOf(
            ChapterTestItem.ListeningMcq("b1_4_tb_h1", speaker = Speaker.SARA, audioGerman = "Vergiss nicht, die Zeugnisse als Anhang beizufügen.", promptRomanUrdu = "Hören: Email ke saath kya attach karna hai?", options = listOf("Certificates (Zeugnisse)", "Video", "Family photo"), correctIndex = 0, explanationRomanUrdu = "'Zeugnisse als Anhang' = certificates attachment."),
            ChapterTestItem.ListeningMcq("b1_4_tb_h2", speaker = Speaker.HERR_WEBER, audioGerman = "Wann könnten Sie frühestens bei uns anfangen?", promptRomanUrdu = "Hören: Boss kya pooch raha hai?", options = listOf("Aap jaldi se jaldi kab join kar sakte hain?", "Aapki umar kya hai?", "Aap kahan rehte hain?"), correctIndex = 0, explanationRomanUrdu = "'frühestens anfangen' = earliest start date."),
            ChapterTestItem.SpeakingPromptItem("b1_4_tb_s1", speaker = Speaker.HERR_WEBER, targetGerman = "Vielen Dank für das angenehme Gespräch.", romanUrduMeaning = "Achi guftagu ka bohat shukriya.", pronunciationTip = "'angenehme' = an-ge-neh-me."),
            ChapterTestItem.ReadingMcq("b1_4_tb_l1", speaker = Speaker.ALI, passageGerman = "Tipp für Bewerber: Informieren Sie sich vor dem Termin über die Firma. Wer Fragen stellt, zeigt echtes Interesse.", promptRomanUrdu = "Lesen: Interview mein sawal poochhne se kya zahir hota hai?", options = listOf("Sachi dilchaspi (echtes Interesse)", "La-ilmi", "Kamzori"), correctIndex = 0, explanationRomanUrdu = "'zeigt echtes Interesse' = genuine interest dikhata hai!"),
            ChapterTestItem.WritingPromptItem("b1_4_tb_w1", speaker = Speaker.SARA, promptRomanUrdu = "Schreiben: Apni ek khubi (Stärke) likhein interview ke liye.", hintRomanUrdu = "Shamil karein: 'ich', 'stärke'/'bin' aur 'teamfähig'/'pünktlich'/'motiviert' (min 4 alfaaz).", requiredKeywordsAnyGroup = listOf(listOf("ich"), listOf("bin", "stärke", "staerke", "stärken", "staerken"), listOf("teamfähig", "teamfaehig", "pünktlich", "puenktlich", "motiviert", "zuverlässig", "schnell")), minWords = 4, sampleAnswerGerman = "Ich bin pünktlich, motiviert und teamfähig.", explanationRomanUrdu = "Interview mein confidence aur clarity sab se ahem hai!")
        ),
        reLessonsByTag = mapOf(
            WeakSkillTag.GRAMMAR to ReLessonCard(WeakSkillTag.GRAMMAR, Speaker.SARA, "Time Clauses Quick Fix", "nachdem + hatte/war ... Partizip II (earlier action). bevor/während + verb end!", listOf(GrammarExample("Nachdem wir gegessen hatten, gingen wir spazieren.", "hatten gegessen", "Khane ke baad hum walk par gaye.")), "Do verbs = order clear!"),
            WeakSkillTag.HOEREN to ReLessonCard(WeakSkillTag.HOEREN, Speaker.HERR_WEBER, "Hören Quick Fix: Salary & Dates", "Brutto = tax se pehle, Netto = tax ke baad, frühestens = jaldi se jaldi.", listOf(GrammarExample("Ich kann ab dem 1. Mai beginnen.", "ab dem 1. Mai", "Main 1 May se start kar sakta hoon.")), "Numbers dhyan se sunain."),
            WeakSkillTag.LESEN to ReLessonCard(WeakSkillTag.LESEN, Speaker.SARA, "Lesen Quick Fix: Job Ads", "'ab sofort' = foran, 'mindestens' = kam az kam, 'Bewerber' = candidate.", listOf(GrammarExample("Deutschkenntnisse sind von Vorteil.", "von Vorteil", "German aana faide-mand hai.")), "Requirements bullet list check karein."),
            WeakSkillTag.SCHREIBEN to ReLessonCard(WeakSkillTag.SCHREIBEN, Speaker.SARA, "Schreiben Quick Fix: Strengths", "'Meine Stärke ist Zuverlässigkeit.' / 'Ich arbeite gern im Team.'", listOf(GrammarExample("Ich lerne schnell neue Aufgaben.", "schnell", "Main naye kaam jaldi seekh leta hoon.")), "Chhotay aur positive jumlay likhein."),
            WeakSkillTag.SPRECHEN to ReLessonCard(WeakSkillTag.SPRECHEN, Speaker.ALI, "Sprechen Quick Fix: Long Words", "'Vor-stel-lungs-ge-spräch' — har syllable ko break kar ke bolein!", listOf(GrammarExample("Danke für Ihre Zeit!", "Ihre Zeit", "Aapke waqt ka shukriya!")), "Skip bina marks katwaye allowed hai."),
            WeakSkillTag.VOCAB to ReLessonCard(WeakSkillTag.VOCAB, Speaker.SARA, "Vocabulary Quick Fix: Bewerbung", "der Lebenslauf, das Anschreiben, das Zeugnis, das Gehalt, die Stärke.", listOf(GrammarExample("Mein Lebenslauf ist aktuell.", "aktuell", "Mera CV up-to-date hai.")), "Gender articles ke saath repeat karein.")
        )
    )
}
