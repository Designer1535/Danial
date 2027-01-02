package com.example.data.course.units

import com.example.data.course.*

object UnitB1_4ChapterFlowData {
    val content = ChapterFlowContent(
        unitId = "B1_4",
        code = "B1-4",
        titleGerman = "Bewerbung & Interview",
        subtitleRomanUrdu = "CV, cover letter, and job interview preparation",
        nextUnitTitle = "B1-5: Meinung & Diskussion",
        learnWords = listOf(
            LearnWordSlide("b1_4_lebenslauf", Speaker.HERR_WEBER, "Lebenslauf", WordGender.DER, "die Lebensläufe", "CV / resume", "Bitte senden Sie uns Ihren aktuellen Lebenslauf.", "Please send us your current CV.", "Herr Weber: German CVs list your newest job at the top!", WordVisualKey.WORK_EMAIL),
            LearnWordSlide("b1_4_anschreiben", Speaker.SARA, "Anschreiben", WordGender.DAS, "die Anschreiben", "cover letter", "Im Anschreiben erklären Sie Ihre Motivation.", "In the cover letter, you explain your motivation.", "Sara: A clear, direct one-page Anschreiben works best!", WordVisualKey.WORK_EMAIL),
            LearnWordSlide("b1_4_vorstellungsgespraech", Speaker.ALI, "Vorstellungsgespräch", WordGender.DAS, "die -e", "job interview", "Morgen habe ich mein erstes Vorstellungsgespräch!", "Tomorrow I have my first job interview!", "Ali: Arrive 10 minutes early — punctuality is key!", WordVisualKey.OFFICE_MEETING),
            LearnWordSlide("b1_4_staerke", Speaker.SARA, "Stärke", WordGender.DIE, "die Stärken", "strength", "Eine meiner Stärken ist Teamfähigkeit.", "One of my strengths is teamwork.", "Sara: Always back up your strength with one real example!", WordVisualKey.PUNCTUAL_WATCH),
            LearnWordSlide("b1_4_gehalt", Speaker.HERR_WEBER, "Gehalt", WordGender.DAS, "die Gehälter", "salary", "Über das Gehalt sprechen wir am Ende des Gesprächs.", "We will talk about salary at the end of the interview.", "Herr Weber: 'Brutto' (before tax) and 'Netto' (take-home) are different!", WordVisualKey.PRICE_TAG),
            LearnWordSlide("b1_4_zeugnis", Speaker.ALI, "Zeugnis", WordGender.DAS, "die Zeugnisse", "certificate / transcript", "Alle Zeugnisse lege ich der Bewerbung bei.", "I am attaching all certificates to the application.", "Ali: 'beilegen' = to attach/enclose.", WordVisualKey.BOOK_QUESTION)
        ),
        grammarTip = ShortGrammarTip(
            id = "b1_4_tip_zeit",
            speaker = Speaker.SARA,
            title = "nachdem / bevor / während + Plusquamperfekt",
            oneLineIdeaRomanUrdu = "To show the order of two past events, put the EARLIER event in Plusquamperfekt (hatte/war + Partizip II) with 'nachdem'.",
            formula = "Nachdem ich den Kurs beendet hatte, bewarb ich mich.",
            examples = listOf(
                GrammarExample("Nachdem er studiert hatte, fand er schnell einen Job.", "hatte ... studiert", "After he had graduated, he quickly found a job."),
                GrammarExample("Bevor du ins Gespräch gehst, prüfe die Adresse.", "Bevor ... gehst", "Before you go to the interview, check the address."),
                GrammarExample("Während ich wartete, las ich meine Notizen.", "Während ... wartete", "While I was waiting, I read my notes.")
            ),
            commonMistakeRomanUrdu = "Remember: 'nachdem', 'bevor', and 'während' all send the verb to the END!"
        ),
        dialogueTitle = "Ali's First Job Interview",
        dialogueLines = listOf(
            DialogueLine(Speaker.HERR_WEBER, "Guten Tag, Ali! Schön, dass Sie pünktlich gekommen sind.", "Good day, Ali! Glad you arrived on time."),
            DialogueLine(Speaker.ALI, "Vielen Dank für die Einladung! Ich freue mich sehr über das Gespräch.", "Thank you for the invitation! I am very glad to have this interview."),
            DialogueLine(Speaker.HERR_WEBER, "Was haben Sie gemacht, nachdem Sie den Deutschkurs abgeschlossen hatten?", "What did you do after you had finished the German course?"),
            DialogueLine(Speaker.ALI, "Während ich mein Zeugnis erhielt, habe ich bereits ein Praktikum gesucht.", "While I received my certificate, I was already looking for an internship.")
        ),
        practiceDrills = listOf(
            PracticeDrill.ListenAndChoose("b1_4_p_l1", WeakSkillTag.HOEREN, Speaker.HERR_WEBER, "Schicken Sie bitte Lebenslauf, Anschreiben und Zeugnisse als PDF.", "What should be sent in the application?", listOf("CV, cover letter, and certificates", "Only a photo", "Only a passport"), 0, "All three documents in one PDF!"),
            PracticeDrill.TapTheWords("b1_4_p_t1", WeakSkillTag.GRAMMAR, Speaker.SARA, "Build the time clause: 'Before the interview begins...'", listOf("Bevor", "das", "Gespräch", "beginnt"), listOf("beginnt", "Bevor", "Gespräch", "das", "hat"), "'Bevor' sends the verb to the very END!"),
            PracticeDrill.MatchingPairs("b1_4_p_m1", WeakSkillTag.VOCAB, Speaker.ALI, "Match the interview words:", listOf("der Lebenslauf" to "CV / resume", "das Anschreiben" to "cover letter", "die Stärke" to "strength", "das Gehalt" to "salary"), "Great job! These words are essential in the German job market."),
            PracticeDrill.RepeatAfterCharacter("b1_4_p_s1", WeakSkillTag.SPRECHEN, Speaker.ALI, "Zu meinen Stärken zählen Zuverlässigkeit und Teamgeist.", "My strengths include reliability and team spirit.", "Break 'Zuverlässigkeit' into syllables: Zu-fer-laes-ich-kait!"),
            PracticeDrill.ListenAndChoose("b1_4_p_l2", WeakSkillTag.HOEREN, Speaker.SARA, "Nachdem ich die E-Mail gelesen hatte, rief ich sofort an.", "Which action happened first?", listOf("Read the email", "Made a phone call", "Went to the office"), 0, "'hatte gelesen' (Plusquamperfekt) marks what happened FIRST!")
        ),
        testSetA = listOf(
            ChapterTestItem.ListeningMcq("b1_4_ta_h1", speaker = Speaker.HERR_WEBER, audioGerman = "Das Bruttogehalt liegt bei zweitausendfünfhundert Euro pro Monat.", promptRomanUrdu = "Listening: What is the gross monthly salary?", options = listOf("2,500 Euro", "1,500 Euro", "3,500 Euro"), correctIndex = 0, explanationRomanUrdu = "'zweitausendfünfhundert' = 2,500 Euro!"),
            ChapterTestItem.ListeningMcq("b1_4_ta_h2", speaker = Speaker.ALI, audioGerman = "Während des Gesprächs blieb ich ruhig und lächelte.", promptRomanUrdu = "Listening: How did Ali behave during the interview?", options = listOf("He stayed calm and smiled", "He panicked", "He was angry"), correctIndex = 0, explanationRomanUrdu = "'ruhig und lächelte' = calm and smiled!"),
            ChapterTestItem.SpeakingPromptItem("b1_4_ta_s1", speaker = Speaker.ALI, targetGerman = "Ich bin sehr motiviert und lerne schnell.", romanUrduMeaning = "I am very motivated and learn quickly.", pronunciationTip = "'motiviert' = mo-ti-veert."),
            ChapterTestItem.ReadingMcq("b1_4_ta_l1", speaker = Speaker.SARA, passageGerman = "Stellenanzeige: Wir suchen ab sofort eine freundliche Bürokraft mit guten Deutschkenntnissen (mindestens B1). Bitte senden Sie Ihre Bewerbung per E-Mail.", promptRomanUrdu = "Reading: What minimum German level is required?", options = listOf("A1", "B1", "C2"), correctIndex = 1, explanationRomanUrdu = "'mindestens B1' = at least B1!"),
            ChapterTestItem.WritingPromptItem("b1_4_ta_w1", speaker = Speaker.SARA, promptRomanUrdu = "Writing: Write one sentence using 'bevor', 'nachdem', or 'während'.", hintRomanUrdu = "Include 'bevor/nachdem/während' and a subject like 'ich' (min 5 words).", requiredKeywordsAnyGroup = listOf(listOf("bevor", "nachdem", "während", "waehrend"), listOf("ich", "er", "sie", "wir")), minWords = 5, sampleAnswerGerman = "Bevor ich arbeite, prüfe ich meine E-Mails.", explanationRomanUrdu = "Keep the verb at the END after these three connectors!")
        ),
        testSetB = listOf(
            ChapterTestItem.ListeningMcq("b1_4_tb_h1", speaker = Speaker.SARA, audioGerman = "Vergiss nicht, die Zeugnisse als Anhang beizufügen.", promptRomanUrdu = "Listening: What must be attached to the email?", options = listOf("Certificates (Zeugnisse)", "A video", "A family photo"), correctIndex = 0, explanationRomanUrdu = "'Zeugnisse als Anhang' = certificates as attachment."),
            ChapterTestItem.ListeningMcq("b1_4_tb_h2", speaker = Speaker.HERR_WEBER, audioGerman = "Wann könnten Sie frühestens bei uns anfangen?", promptRomanUrdu = "Listening: What is the manager asking?", options = listOf("What is the earliest date you can start?", "How old are you?", "Where do you live?"), correctIndex = 0, explanationRomanUrdu = "'frühestens anfangen' = earliest start date."),
            ChapterTestItem.SpeakingPromptItem("b1_4_tb_s1", speaker = Speaker.HERR_WEBER, targetGerman = "Vielen Dank für das angenehme Gespräch.", romanUrduMeaning = "Thank you very much for the pleasant interview.", pronunciationTip = "'angenehme' = an-ge-neh-me."),
            ChapterTestItem.ReadingMcq("b1_4_tb_l1", speaker = Speaker.ALI, passageGerman = "Tipp für Bewerber: Informieren Sie sich vor dem Termin über die Firma. Wer Fragen stellt, zeigt echtes Interesse.", promptRomanUrdu = "Reading: What does asking questions in an interview show?", options = listOf("Genuine interest (echtes Interesse)", "Lack of knowledge", "Weakness"), correctIndex = 0, explanationRomanUrdu = "'zeigt echtes Interesse' = shows genuine interest!"),
            ChapterTestItem.WritingPromptItem("b1_4_tb_w1", speaker = Speaker.SARA, promptRomanUrdu = "Writing: Write one of your strengths (Stärke) for a job interview.", hintRomanUrdu = "Include 'ich', 'bin/stärke', and a trait like 'teamfähig/pünktlich/motiviert' (min 4 words).", requiredKeywordsAnyGroup = listOf(listOf("ich"), listOf("bin", "stärke", "staerke", "stärken", "staerken"), listOf("teamfähig", "teamfaehig", "pünktlich", "puenktlich", "motiviert", "zuverlässig", "schnell")), minWords = 4, sampleAnswerGerman = "Ich bin pünktlich, motiviert und teamfähig.", explanationRomanUrdu = "Confidence and clarity matter most in interviews!")
        ),
        reLessonsByTag = mapOf(
            WeakSkillTag.GRAMMAR to ReLessonCard(WeakSkillTag.GRAMMAR, Speaker.SARA, "Time Clauses Quick Fix", "nachdem + hatte/war ... Partizip II (earlier event). bevor/während + verb at the end!", listOf(GrammarExample("Nachdem wir gegessen hatten, gingen wir spazieren.", "hatten gegessen", "After we had eaten, we went for a walk.")), "Two verb forms make the order crystal clear!"),
            WeakSkillTag.HOEREN to ReLessonCard(WeakSkillTag.HOEREN, Speaker.HERR_WEBER, "Listening Quick Fix: Salary & Dates", "Brutto = before tax, Netto = after tax, frühestens = at the earliest.", listOf(GrammarExample("Ich kann ab dem 1. Mai beginnen.", "ab dem 1. Mai", "I can start on May 1st.")), "Listen closely for numbers and dates."),
            WeakSkillTag.LESEN to ReLessonCard(WeakSkillTag.LESEN, Speaker.SARA, "Reading Quick Fix: Job Ads", "'ab sofort' = immediately, 'mindestens' = at least, 'Bewerber' = applicant.", listOf(GrammarExample("Deutschkenntnisse sind von Vorteil.", "von Vorteil", "German skills are an advantage.")), "Scan the bulleted requirements first."),
            WeakSkillTag.SCHREIBEN to ReLessonCard(WeakSkillTag.SCHREIBEN, Speaker.SARA, "Writing Quick Fix: Strengths", "'Meine Stärke ist Zuverlässigkeit.' / 'Ich arbeite gern im Team.'", listOf(GrammarExample("Ich lerne schnell neue Aufgaben.", "schnell", "I learn new tasks quickly.")), "Keep sentences short and positive."),
            WeakSkillTag.SPRECHEN to ReLessonCard(WeakSkillTag.SPRECHEN, Speaker.ALI, "Speaking Quick Fix: Long Words", "'Vor-stel-lungs-ge-spräch' — break long words into clear syllables!", listOf(GrammarExample("Danke für Ihre Zeit!", "Ihre Zeit", "Thank you for your time!")), "You can skip without losing points."),
            WeakSkillTag.VOCAB to ReLessonCard(WeakSkillTag.VOCAB, Speaker.SARA, "Vocabulary Quick Fix: Bewerbung", "der Lebenslauf, das Anschreiben, das Zeugnis, das Gehalt, die Stärke.", listOf(GrammarExample("Mein Lebenslauf ist aktuell.", "aktuell", "My CV is up to date.")), "Practice every word with its article.")
        )
    )
}
