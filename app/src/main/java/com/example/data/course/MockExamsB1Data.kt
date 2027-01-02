package com.example.data.course

object MockExamsB1Data {
    val all: List<MockExamSpec> = listOf(
        MockExamSpec(
            id = "b1_mock_1",
            level = MockExamLevel.B1,
            number = 1,
            title = "B1 Mock 1: Future Plans & Study",
            topicSummary = "Career goals, Futur I, um...zu, planning ahead",
            durationMinutes = 20,
            questions = listOf(
                MockExamQuestion(
                    id = "b1m1_l1",
                    skill = ExamSkill.LISTENING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "Why is Ali studying German intensively right now?",
                    audioGerman = "Ich lerne jeden Abend zwei Stunden Deutsch, um nächstes Jahr eine Ausbildung als Mechatroniker zu machen.",
                    speaker = Speaker.ALI,
                    options = listOf("For a short holiday", "To start vocational training next year", "To open a café"),
                    correctIndex = 1,
                    explanationEnglish = "'um ... zu machen' expresses purpose (vocational training = 'Ausbildung')."
                ),
                MockExamQuestion(
                    id = "b1m1_l2",
                    skill = ExamSkill.LISTENING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "What will Sara do after her contract ends?",
                    audioGerman = "Im Oktober werde ich einen Online-Kurs für Projektmanagement beginnen.",
                    speaker = Speaker.SARA,
                    options = listOf("Start an online project management course", "Move back to school", "Buy a new car"),
                    correctIndex = 0,
                    explanationEnglish = "'werde ... beginnen' is Futur I for future plans."
                ),
                MockExamQuestion(
                    id = "b1m1_l3",
                    skill = ExamSkill.LISTENING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "What advice does Omar give about exams?",
                    audioGerman = "Wenn man regelmäßig übt, fühlt man sich vor der Prüfung viel sicherer.",
                    speaker = Speaker.OMAR,
                    options = listOf("Study only at night", "Skip speaking practice", "Practice regularly to feel confident"),
                    correctIndex = 2,
                    explanationEnglish = "'regelmäßig üben' = practice regularly."
                ),
                MockExamQuestion(
                    id = "b1m1_r1",
                    skill = ExamSkill.READING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "Read the article excerpt. What is the main benefit of evening courses?",
                    passageGerman = "Viele Berufstätige entscheiden sich für Abendkurse, weil sie tagsüber arbeiten müssen und sich trotzdem weiterbilden möchten.",
                    options = listOf("They are always free", "Working adults can learn while keeping their job", "There are no exams"),
                    correctIndex = 1,
                    explanationEnglish = "'trotzdem weiterbilden' = continue learning despite working."
                ),
                MockExamQuestion(
                    id = "b1m1_r2",
                    skill = ExamSkill.READING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "What is required to apply for the workshop?",
                    passageGerman = "Für unseren Bewerbungsworkshop senden Sie bitte bis Freitag eine kurze E-Mail mit Ihrem Namen und Ihrem Sprachniveau.",
                    options = listOf("Name and language level by email", "Original passport", "Cash deposit"),
                    correctIndex = 0,
                    explanationEnglish = "'Name und Sprachniveau' = name and language level."
                ),
                MockExamQuestion(
                    id = "b1m1_r3",
                    skill = ExamSkill.READING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "Why was the seminar room changed?",
                    passageGerman = "Aufgrund der hohen Teilnehmerzahl findet das Seminar nicht in Raum 12, sondern in der Aula statt.",
                    options = listOf("Heating broke", "High number of participants", "Trainer is late"),
                    correctIndex = 1,
                    explanationEnglish = "'hohe Teilnehmerzahl' = large number of participants."
                ),
                MockExamQuestion(
                    id = "b1m1_w1",
                    skill = ExamSkill.WRITING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "Choose the correct 'um...zu' sentence:",
                    options = listOf("Ich lerne viel, um die Prüfung zu bestehen.", "Ich lerne viel, um bestehen die Prüfung.", "Ich lerne viel, zu um die Prüfung bestehen."),
                    correctIndex = 0,
                    explanationEnglish = "'zu + infinitive' goes at the end of the 'um...zu' clause."
                ),
                MockExamQuestion(
                    id = "b1m1_w2",
                    skill = ExamSkill.WRITING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "Pick the right Futur I form:",
                    options = listOf("Ich werde nächstes Jahr in Hamburg arbeiten.", "Ich werde nächstes Jahr in Hamburg gearbeitet.", "Ich habe nächstes Jahr in Hamburg arbeiten."),
                    correctIndex = 0,
                    explanationEnglish = "Futur I = 'werden' + infinitive at the end."
                ),
                MockExamQuestion(
                    id = "b1m1_w3",
                    skill = ExamSkill.WRITING,
                    type = MockQuestionType.WRITING_TEXT,
                    promptEnglish = "Write 1–2 German sentences about your plan after B1 (use 'werden' or 'möchten').",
                    requiredKeywords = listOf("ich", "werde", "möchte", "b2", "arbeit", "deutsch"),
                    minWords = 6,
                    sampleAnswerGerman = "Nach der B1-Prüfung werde ich B2 lernen und eine gute Arbeit in Deutschland suchen.",
                    explanationEnglish = "Express your future goal clearly with 'werde'/'möchte'."
                ),
                MockExamQuestion(
                    id = "b1m1_s1",
                    skill = ExamSkill.SPEAKING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "How do you introduce a B1 presentation topic smoothly?",
                    options = listOf("Heute möchte ich über das Thema ... sprechen.", "Tschüss, das war's!", "Ich weiß nicht."),
                    correctIndex = 0,
                    explanationEnglish = "Classic Goethe B1 Vortrag opening phrase."
                ),
                MockExamQuestion(
                    id = "b1m1_s2",
                    skill = ExamSkill.SPEAKING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "Which phrase makes a polite suggestion while planning together?",
                    options = listOf("Wir könnten uns am Samstag treffen.", "Du musst jetzt kommen!", "Nein, niemals."),
                    correctIndex = 0,
                    explanationEnglish = "'Wir könnten ...' uses Konjunktiv II for polite suggestions."
                ),
                MockExamQuestion(
                    id = "b1m1_s3",
                    skill = ExamSkill.SPEAKING,
                    type = MockQuestionType.SPEAKING_MIC,
                    promptEnglish = "Say out loud to describe your future goal:",
                    targetSpeakGerman = "Ich lerne Deutsch, um in Deutschland zu arbeiten.",
                    audioGerman = "Ich lerne Deutsch, um in Deutschland zu arbeiten.",
                    speaker = Speaker.ALI,
                    explanationEnglish = "Strong B1 goal statement with 'um ... zu'."
                )
            )
        ),
        MockExamSpec(
            id = "b1_mock_2",
            level = MockExamLevel.B1,
            number = 2,
            title = "B1 Mock 2: Media & Environment",
            topicSummary = "Passive voice, obwohl/trotzdem, eco-friendly habits",
            durationMinutes = 20,
            questions = listOf(
                MockExamQuestion(
                    id = "b1m2_l1",
                    skill = ExamSkill.LISTENING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "How does Lena reduce plastic waste?",
                    audioGerman = "Obwohl Plastiktüten praktisch sind, nehme ich immer meine eigene Stofftasche mit.",
                    speaker = Speaker.LENA,
                    options = listOf("She throws them outside", "She brings her own cloth bag", "She buys more bottles"),
                    correctIndex = 1,
                    explanationEnglish = "'eigene Stofftasche' = own cloth bag."
                ),
                MockExamQuestion(
                    id = "b1m2_l2",
                    skill = ExamSkill.LISTENING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "What happens in the city every Friday?",
                    audioGerman = "In unserer Stadt wird der Biomüll jeden Freitagvormittag abgeholt.",
                    speaker = Speaker.HERR_WEBER,
                    options = listOf("Organic waste is collected", "Shops stay closed", "Buses are free"),
                    correctIndex = 0,
                    explanationEnglish = "Passive voice: 'wird ... abgeholt' = is picked up."
                ),
                MockExamQuestion(
                    id = "b1m2_l3",
                    skill = ExamSkill.LISTENING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "What is Sara's concern about social media?",
                    audioGerman = "Ich finde soziale Medien nützlich, trotzdem verbringt man leicht zu viel Zeit damit.",
                    speaker = Speaker.SARA,
                    options = listOf("Nobody uses it", "It is only for old people", "People easily spend too much time on it"),
                    correctIndex = 2,
                    explanationEnglish = "'zu viel Zeit' = too much time."
                ),
                MockExamQuestion(
                    id = "b1m2_r1",
                    skill = ExamSkill.READING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "Why do more commuters ride bikes according to the text?",
                    passageGerman = "Obwohl es morgens oft kühl ist, fahren immer mehr Menschen mit dem Fahrrad zur Arbeit, um die Umwelt zu schützen und fit zu bleiben.",
                    options = listOf("To protect the environment and stay fit", "Because trains no longer run", "Because bikes are banned"),
                    correctIndex = 0,
                    explanationEnglish = "'die Umwelt schützen' = protect the environment."
                ),
                MockExamQuestion(
                    id = "b1m2_r2",
                    skill = ExamSkill.READING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "What does the recycling poster tell residents?",
                    passageGerman = "Bitte trennen Sie Papier, Glas und Plastik sauber. Nur so können Materialien wiederverwertet werden.",
                    options = listOf("Put everything in one bin", "Separate paper, glass, and plastic", "Throw glass into paper bins"),
                    correctIndex = 1,
                    explanationEnglish = "'trennen' = separate; 'wiederverwertet' = recycled."
                ),
                MockExamQuestion(
                    id = "b1m2_r3",
                    skill = ExamSkill.READING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "What is the writer's conclusion about online news?",
                    passageGerman = "Online-Nachrichten sind sehr schnell, deshalb sollte man Informationen immer mit einer zweiten Quelle prüfen.",
                    options = listOf("Never read online news", "Delete your phone", "Verify info with a second source"),
                    correctIndex = 2,
                    explanationEnglish = "'mit einer zweiten Quelle prüfen' = check with a second source."
                ),
                MockExamQuestion(
                    id = "b1m2_w1",
                    skill = ExamSkill.WRITING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "Pick the correct 'obwohl' clause:",
                    options = listOf("Obwohl es regnet, gehen wir spazieren.", "Obwohl regnet es, wir gehen spazieren.", "Obwohl es regnet, wir gehen spazieren."),
                    correctIndex = 0,
                    explanationEnglish = "After the subordinate clause, the main verb comes immediately: 'gehen wir'."
                ),
                MockExamQuestion(
                    id = "b1m2_w2",
                    skill = ExamSkill.WRITING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "Choose the passive present form:",
                    options = listOf("Das Papier wird recycelt.", "Das Papier hat recycelt.", "Das Papier ist recycelt gehen."),
                    correctIndex = 0,
                    explanationEnglish = "Present passive = 'wird' + Partizip II."
                ),
                MockExamQuestion(
                    id = "b1m2_w3",
                    skill = ExamSkill.WRITING,
                    type = MockQuestionType.WRITING_TEXT,
                    promptEnglish = "Write a short opinion on protecting the environment using 'weil', 'obwohl', or 'deshalb'.",
                    requiredKeywords = listOf("umwelt", "weil", "deshalb", "obwohl", "fahrrad", "müll"),
                    minWords = 6,
                    sampleAnswerGerman = "Ich fahre oft Fahrrad, weil ich die Umwelt schützen möchte.",
                    explanationEnglish = "Include an environmental idea with a B1 connector."
                ),
                MockExamQuestion(
                    id = "b1m2_s1",
                    skill = ExamSkill.SPEAKING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "Which phrase introduces a disadvantage in a discussion?",
                    options = listOf("Ein Nachteil ist, dass...", "Erstens bin ich müde.", "Das Café schließt."),
                    correctIndex = 0,
                    explanationEnglish = "'Ein Nachteil ist, dass...' introduces a disadvantage."
                ),
                MockExamQuestion(
                    id = "b1m2_s2",
                    skill = ExamSkill.SPEAKING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "How do you express partial agreement politely?",
                    options = listOf("Da hast du recht, aber...", "Das ist komplett falsch!", "Sag nichts mehr."),
                    correctIndex = 0,
                    explanationEnglish = "Balanced B1 discussion phrase."
                ),
                MockExamQuestion(
                    id = "b1m2_s3",
                    skill = ExamSkill.SPEAKING,
                    type = MockQuestionType.SPEAKING_MIC,
                    promptEnglish = "Say out loud to share your eco habit:",
                    targetSpeakGerman = "Man sollte weniger Plastik benutzen.",
                    audioGerman = "Man sollte weniger Plastik benutzen.",
                    speaker = Speaker.LENA,
                    explanationEnglish = "Clear opinion using Konjunktiv II ('sollte')."
                )
            )
        ),
        MockExamSpec(
            id = "b1_mock_3",
            level = MockExamLevel.B1,
            number = 3,
            title = "B1 Mock 3: Society & Polite Advice",
            topicSummary = "Relative clauses, Konjunktiv II, giving friendly advice",
            durationMinutes = 20,
            questions = listOf(
                MockExamQuestion(
                    id = "b1m3_l1",
                    skill = ExamSkill.LISTENING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "What polite request did the speaker make?",
                    audioGerman = "Könnten Sie bitte das Fenster etwas öffnen? Es ist hier ziemlich warm.",
                    speaker = Speaker.SARA,
                    options = listOf("Close the door", "Turn off the lamp", "Open the window a bit"),
                    correctIndex = 2,
                    explanationEnglish = "'das Fenster etwas öffnen' = open the window slightly."
                ),
                MockExamQuestion(
                    id = "b1m3_l2",
                    skill = ExamSkill.LISTENING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "Who is Omar describing?",
                    audioGerman = "Das ist der Kollege, der mir gestern beim Reifenwechsel geholfen hat.",
                    speaker = Speaker.OMAR,
                    options = listOf("The colleague who helped change the tire", "His neighbor from Spain", "His German teacher"),
                    correctIndex = 0,
                    explanationEnglish = "Relative clause: 'der ... geholfen hat' = who helped."
                ),
                MockExamQuestion(
                    id = "b1m3_l3",
                    skill = ExamSkill.LISTENING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "What would Herr Weber do in Ali's place?",
                    audioGerman = "An deiner Stelle würde ich zuerst mit dem Teamleiter offen sprechen.",
                    speaker = Speaker.HERR_WEBER,
                    options = listOf("Quit immediately", "Talk openly with the team lead first", "Ignore the message"),
                    correctIndex = 1,
                    explanationEnglish = "'An deiner Stelle würde ich ...' = In your place I would..."
                ),
                MockExamQuestion(
                    id = "b1m3_r1",
                    skill = ExamSkill.READING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "What is the main topic of the forum post?",
                    passageGerman = "Ich bin neu in der Stadt und suche Menschen, die am Wochenende gern wandern oder im Café Deutsch üben.",
                    options = listOf("Selling furniture", "Finding new friends/language partners", "Booking a flight"),
                    correctIndex = 1,
                    explanationEnglish = "The writer wants to meet people to hike or practice German."
                ),
                MockExamQuestion(
                    id = "b1m3_r2",
                    skill = ExamSkill.READING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "What advice does the reply give?",
                    passageGerman = "Am besten meldest du dich in einem Sportverein an. Dort lernt man schnell nette Leute kennen.",
                    options = listOf("Join a sports club", "Stay indoors alone", "Watch more TV"),
                    correctIndex = 0,
                    explanationEnglish = "'Sportverein' = sports club."
                ),
                MockExamQuestion(
                    id = "b1m3_r3",
                    skill = ExamSkill.READING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "When is the community dinner?",
                    passageGerman = "Unser Nachbarschaftstreffen findet jeden ersten Sonntag im Monat um 17 Uhr statt.",
                    options = listOf("Every Monday", "Every Friday evening", "First Sunday of the month at 5 PM"),
                    correctIndex = 2,
                    explanationEnglish = "'jeden ersten Sonntag im Monat um 17 Uhr'."
                ),
                MockExamQuestion(
                    id = "b1m3_w1",
                    skill = ExamSkill.WRITING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "Pick the right relative pronoun for 'die Frau':",
                    options = listOf("Die Frau, die dort arbeitet, ist sehr nett.", "Die Frau, der dort arbeitet, ist sehr nett.", "Die Frau, das dort arbeitet, ist sehr nett."),
                    correctIndex = 0,
                    explanationEnglish = "'die Frau' is feminine singular -> relative pronoun 'die'."
                ),
                MockExamQuestion(
                    id = "b1m3_w2",
                    skill = ExamSkill.WRITING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "Pick the polite Konjunktiv II request:",
                    options = listOf("Hätten Sie kurz Zeit für mich?", "Haben Sie sofort Zeit!", "Du gibst mir Zeit."),
                    correctIndex = 0,
                    explanationEnglish = "'Hätten Sie ...?' is polite and formal."
                ),
                MockExamQuestion(
                    id = "b1m3_w3",
                    skill = ExamSkill.WRITING,
                    type = MockQuestionType.WRITING_TEXT,
                    promptEnglish = "Write a friendly German message giving advice to a friend who feels stressed before an exam.",
                    requiredKeywords = listOf("würde", "solltest", "pause", "üben", "prüfung", "viel erfolg"),
                    minWords = 6,
                    sampleAnswerGerman = "An deiner Stelle würde ich eine kurze Pause machen und ruhig weiter üben. Viel Erfolg!",
                    explanationEnglish = "Use 'würde'/'solltest' and warm encouragement."
                ),
                MockExamQuestion(
                    id = "b1m3_s1",
                    skill = ExamSkill.SPEAKING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "How do you ask a neighbor politely for help?",
                    options = listOf("Würden Sie mir bitte kurz helfen?", "Hilf mir jetzt!", "Was machst du?"),
                    correctIndex = 0,
                    explanationEnglish = "Polite formal request using 'Würden Sie ...?'"
                ),
                MockExamQuestion(
                    id = "b1m3_s2",
                    skill = ExamSkill.SPEAKING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "Friend asks for advice on sleep. Best reply:",
                    options = listOf("Du solltest vor dem Schlafen kein Handy benutzen.", "Das Auto ist rot.", "Auf Wiedersehen."),
                    correctIndex = 0,
                    explanationEnglish = "Practical advice with 'solltest'."
                ),
                MockExamQuestion(
                    id = "b1m3_s3",
                    skill = ExamSkill.SPEAKING,
                    type = MockQuestionType.SPEAKING_MIC,
                    promptEnglish = "Say out loud to give polite advice:",
                    targetSpeakGerman = "An deiner Stelle würde ich kurz Pause machen.",
                    audioGerman = "An deiner Stelle würde ich kurz Pause machen.",
                    speaker = Speaker.SARA,
                    explanationEnglish = "Useful B1 speaking pattern."
                )
            )
        ),
        MockExamSpec(
            id = "b1_mock_4",
            level = MockExamLevel.B1,
            number = 4,
            title = "B1 Mock 4: Job Application & Interview",
            topicSummary = "CV, cover letter, Plusquamperfekt, nachdem/bevor",
            durationMinutes = 20,
            questions = listOf(
                MockExamQuestion(
                    id = "b1m4_l1",
                    skill = ExamSkill.LISTENING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "What did Ali do after finishing school?",
                    audioGerman = "Nachdem ich die Schule abgeschlossen hatte, machte ich ein Praktikum in einer Werkstatt.",
                    speaker = Speaker.ALI,
                    options = listOf("An internship in a workshop", "Opened a restaurant", "Moved to Paris"),
                    correctIndex = 0,
                    explanationEnglish = "'Praktikum in einer Werkstatt' = workshop internship."
                ),
                MockExamQuestion(
                    id = "b1m4_l2",
                    skill = ExamSkill.LISTENING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "What strength does Herr Weber ask about?",
                    audioGerman = "Erzählen Sie bitte kurz, warum Sie gut im Team arbeiten können.",
                    speaker = Speaker.HERR_WEBER,
                    options = listOf("Salary expectations", "Teamwork skills", "Cooking skills"),
                    correctIndex = 1,
                    explanationEnglish = "'gut im Team arbeiten' = good teamwork."
                ),
                MockExamQuestion(
                    id = "b1m4_l3",
                    skill = ExamSkill.LISTENING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "When will the candidate hear back?",
                    audioGerman = "Vielen Dank für das Gespräch. Wir melden uns bis nächsten Mittwoch bei Ihnen.",
                    speaker = Speaker.HERR_WEBER,
                    options = listOf("Tonight", "In two months", "By next Wednesday"),
                    correctIndex = 2,
                    explanationEnglish = "'bis nächsten Mittwoch' = by next Wednesday."
                ),
                MockExamQuestion(
                    id = "b1m4_r1",
                    skill = ExamSkill.READING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "What documents must be attached to the application?",
                    passageGerman = "Bitte schicken Sie Ihre vollständige Bewerbung mit Lebenslauf und Zeugnissen per E-Mail.",
                    options = listOf("CV and certificates", "Vacation photos", "Bank card"),
                    correctIndex = 0,
                    explanationEnglish = "'Lebenslauf' = CV, 'Zeugnisse' = certificates."
                ),
                MockExamQuestion(
                    id = "b1m4_r2",
                    skill = ExamSkill.READING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "What does the company offer?",
                    passageGerman = "Wir bieten flexible Arbeitszeiten, ein junges Team und bezahlte Weiterbildungsmöglichkeiten.",
                    options = listOf("Unpaid overtime only", "Flexible hours and paid training", "Night shifts only"),
                    correctIndex = 1,
                    explanationEnglish = "'flexible Arbeitszeiten' and 'bezahlte Weiterbildung'."
                ),
                MockExamQuestion(
                    id = "b1m4_r3",
                    skill = ExamSkill.READING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "Which language level is preferred?",
                    passageGerman = "Für Kundenkontakt sind Deutschkenntnisse mindestens auf B1-Niveau erforderlich.",
                    options = listOf("A1", "A2", "At least B1"),
                    correctIndex = 2,
                    explanationEnglish = "'mindestens auf B1-Niveau' = at least B1 level."
                ),
                MockExamQuestion(
                    id = "b1m4_w1",
                    skill = ExamSkill.WRITING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "Pick the correct 'nachdem' sequence:",
                    options = listOf("Nachdem ich gegessen hatte, ging ich spazieren.", "Nachdem ich esse hatte, ging ich spazieren.", "Nachdem ich hatte gegessen, ich ging spazieren."),
                    correctIndex = 0,
                    explanationEnglish = "With past main clause, 'nachdem' uses Plusquamperfekt ('hatte gegessen')."
                ),
                MockExamQuestion(
                    id = "b1m4_w2",
                    skill = ExamSkill.WRITING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "Choose the right cover letter phrase:",
                    options = listOf("Hiermit bewerbe ich mich um die Stelle als...", "Gib mir den Job bitte.", "Ich will Geld sofort."),
                    correctIndex = 0,
                    explanationEnglish = "Standard formal German job application opening."
                ),
                MockExamQuestion(
                    id = "b1m4_w3",
                    skill = ExamSkill.WRITING,
                    type = MockQuestionType.WRITING_TEXT,
                    promptEnglish = "Write a short formal sentence applying for a job as mechanic or assistant.",
                    requiredKeywords = listOf("bewerbe", "stelle", "erfahrung", "freue", "sehr geehrte"),
                    minWords = 6,
                    sampleAnswerGerman = "Hiermit bewerbe ich mich um die Stelle. Ich habe zwei Jahre Erfahrung und freue mich auf ein Gespräch.",
                    explanationEnglish = "Use formal application words like 'bewerbe' and 'Stelle'."
                ),
                MockExamQuestion(
                    id = "b1m4_s1",
                    skill = ExamSkill.SPEAKING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "Best reply to 'Was sind Ihre Stärken?'",
                    options = listOf("Ich bin zuverlässig und lerne schnell.", "Ich schlafe gern.", "Keine Ahnung."),
                    correctIndex = 0,
                    explanationEnglish = "'zuverlässig' = reliable; 'lerne schnell' = fast learner."
                ),
                MockExamQuestion(
                    id = "b1m4_s2",
                    skill = ExamSkill.SPEAKING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "How do you end an interview politely?",
                    options = listOf("Vielen Dank für Ihre Zeit und das nette Gespräch!", "Ich muss rennen!", "Bis nie."),
                    correctIndex = 0,
                    explanationEnglish = "Polite and professional closing."
                ),
                MockExamQuestion(
                    id = "b1m4_s3",
                    skill = ExamSkill.SPEAKING,
                    type = MockQuestionType.SPEAKING_MIC,
                    promptEnglish = "Say out loud to highlight your strength:",
                    targetSpeakGerman = "Ich bin zuverlässig und arbeite gern im Team.",
                    audioGerman = "Ich bin zuverlässig und arbeite gern im Team.",
                    speaker = Speaker.ALI,
                    explanationEnglish = "Strong German job interview answer."
                )
            )
        ),
        MockExamSpec(
            id = "b1_mock_5",
            level = MockExamLevel.B1,
            number = 5,
            title = "B1 Mock 5: Opinions & Discussion",
            topicSummary = "Two-part connectors, pros & cons, presenting viewpoints",
            durationMinutes = 20,
            questions = listOf(
                MockExamQuestion(
                    id = "b1m5_l1",
                    skill = ExamSkill.LISTENING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "What does Sara like about working from home?",
                    audioGerman = "Einerseits spare ich im Homeoffice viel Zeit, andererseits vermisse ich die Gespräche im Büro.",
                    speaker = Speaker.SARA,
                    options = listOf("It saves time", "There is free coffee", "She never talks to anyone"),
                    correctIndex = 0,
                    explanationEnglish = "'Einerseits spare ich viel Zeit' = on one hand I save time."
                ),
                MockExamQuestion(
                    id = "b1m5_l2",
                    skill = ExamSkill.LISTENING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "Which two languages does the speaker mention?",
                    audioGerman = "Im Kurs sprechen wir sowohl Deutsch als auch ein wenig Englisch zur Hilfe.",
                    speaker = Speaker.LENA,
                    options = listOf("German and French", "Both German and English", "Only Spanish"),
                    correctIndex = 1,
                    explanationEnglish = "'sowohl ... als auch' = both ... and."
                ),
                MockExamQuestion(
                    id = "b1m5_l3",
                    skill = ExamSkill.LISTENING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "What is Ali's final opinion on electric cars?",
                    audioGerman = "Meiner Meinung nach sind Elektroautos die beste Lösung für große Städte.",
                    speaker = Speaker.ALI,
                    options = listOf("They are too slow", "Nobody needs cars", "They are the best solution for big cities"),
                    correctIndex = 2,
                    explanationEnglish = "'Meiner Meinung nach' = In my opinion."
                ),
                MockExamQuestion(
                    id = "b1m5_r1",
                    skill = ExamSkill.READING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "What does the writer think about learning languages with apps?",
                    passageGerman = "Apps helfen nicht nur beim Wortschatz, sondern auch bei der täglichen Gewohnheit. Trotzdem sollte man auch echte Gespräche führen.",
                    options = listOf("Apps are useless", "Apps build habits, plus real speaking matters", "Never talk to people"),
                    correctIndex = 1,
                    explanationEnglish = "'nicht nur ... sondern auch' = not only ... but also."
                ),
                MockExamQuestion(
                    id = "b1m5_r2",
                    skill = ExamSkill.READING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "What is the drawback of city life in the text?",
                    passageGerman = "In Großstädten gibt es zwar viele Arbeitsplätze, jedoch sind die Mieten oft sehr hoch.",
                    options = listOf("High rents", "No jobs", "Too few buses"),
                    correctIndex = 0,
                    explanationEnglish = "'jedoch sind die Mieten sehr hoch' = however rents are very high."
                ),
                MockExamQuestion(
                    id = "b1m5_r3",
                    skill = ExamSkill.READING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "What does 'entweder ... oder' mean here?",
                    passageGerman = "Wir können entweder im Park picknicken oder bei Regen ins Museum gehen.",
                    options = listOf("Never go out", "Either picnic in the park or visit the museum", "Go to both at once"),
                    correctIndex = 1,
                    explanationEnglish = "'entweder ... oder' means 'either ... or'."
                ),
                MockExamQuestion(
                    id = "b1m5_w1",
                    skill = ExamSkill.WRITING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "Complete the connector: 'Er spricht ___ Deutsch als auch Englisch.'",
                    options = listOf("sowohl", "weder", "entweder"),
                    correctIndex = 0,
                    explanationEnglish = "'sowohl ... als auch' always pairs together."
                ),
                MockExamQuestion(
                    id = "b1m5_w2",
                    skill = ExamSkill.WRITING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "Pick the right opinion phrase:",
                    options = listOf("Meiner Meinung nach ist das wichtig.", "Meinung nach ist das wichtig.", "Meiner Meinung ist nach wichtig."),
                    correctIndex = 0,
                    explanationEnglish = "Fixed phrase: 'Meiner Meinung nach' (verb second!)."
                ),
                MockExamQuestion(
                    id = "b1m5_w3",
                    skill = ExamSkill.WRITING,
                    type = MockQuestionType.WRITING_TEXT,
                    promptEnglish = "Write a short opinion on working from home using 'einerseits/andererseits' or 'meiner Meinung nach'.",
                    requiredKeywords = listOf("meinung", "homeoffice", "vorteil", "nachteil", "einerseits", "zeit"),
                    minWords = 6,
                    sampleAnswerGerman = "Meiner Meinung nach ist Homeoffice praktisch, weil man viel Zeit spart.",
                    explanationEnglish = "Give a balanced or clear opinion using a B1 opinion marker."
                ),
                MockExamQuestion(
                    id = "b1m5_s1",
                    skill = ExamSkill.SPEAKING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "How do you wrap up your short B1 talk?",
                    options = listOf("Vielen Dank für Ihre Aufmerksamkeit! Haben Sie Fragen?", "Ich gehe jetzt.", "Alles egal."),
                    correctIndex = 0,
                    explanationEnglish = "Standard Goethe B1 presentation ending."
                ),
                MockExamQuestion(
                    id = "b1m5_s2",
                    skill = ExamSkill.SPEAKING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "How do you disagree politely?",
                    options = listOf("Ich sehe das ein bisschen anders, weil...", "Du redest Unsinn.", "Nein!"),
                    correctIndex = 0,
                    explanationEnglish = "'Ich sehe das ein bisschen anders' keeps tone respectful."
                ),
                MockExamQuestion(
                    id = "b1m5_s3",
                    skill = ExamSkill.SPEAKING,
                    type = MockQuestionType.SPEAKING_MIC,
                    promptEnglish = "Say out loud to state your viewpoint:",
                    targetSpeakGerman = "Meiner Meinung nach ist tägliches Üben sehr wichtig.",
                    audioGerman = "Meiner Meinung nach ist tägliches Üben sehr wichtig.",
                    speaker = Speaker.SARA,
                    explanationEnglish = "Classic B1 opinion sentence."
                )
            )
        ),
        MockExamSpec(
            id = "b1_mock_6",
            level = MockExamLevel.B1,
            number = 6,
            title = "B1 Mock 6: Full Final Simulation",
            topicSummary = "Mixed Goethe B1 final covering all 4 modules & connectors",
            durationMinutes = 20,
            questions = listOf(
                MockExamQuestion(
                    id = "b1m6_l1",
                    skill = ExamSkill.LISTENING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "Listen to the announcement. Why is there a change?",
                    audioGerman = "Wegen Bauarbeiten am Hauptbahnhof beginnt Ihre S-Bahn heute bereits am Ostbahnhof.",
                    speaker = Speaker.HERR_WEBER,
                    options = listOf("Construction work at central station", "Bad weather", "Driver strike"),
                    correctIndex = 0,
                    explanationEnglish = "'Bauarbeiten' = construction work."
                ),
                MockExamQuestion(
                    id = "b1m6_l2",
                    skill = ExamSkill.LISTENING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "What did Omar recommend for the car?",
                    audioGerman = "Bevor Sie eine lange Reise machen, sollten Sie den Reifendruck und das Öl prüfen lassen.",
                    speaker = Speaker.OMAR,
                    options = listOf("Buy a radio", "Check tire pressure and oil", "Paint the car"),
                    correctIndex = 1,
                    explanationEnglish = "'Reifendruck und Öl prüfen' = check tire pressure and oil."
                ),
                MockExamQuestion(
                    id = "b1m6_l3",
                    skill = ExamSkill.LISTENING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "How did Lena feel after passing B1?",
                    audioGerman = "Als ich das Ergebnis gesehen habe, war ich unglaublich stolz und erleichtert.",
                    speaker = Speaker.LENA,
                    options = listOf("Angry", "Confused", "Proud and relieved"),
                    correctIndex = 2,
                    explanationEnglish = "'stolz und erleichtert' = proud and relieved."
                ),
                MockExamQuestion(
                    id = "b1m6_r1",
                    skill = ExamSkill.READING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "What does the exam guideline advise?",
                    passageGerman = "Lesen Sie die Aufgaben zuerst genau durch und achten Sie besonders auf die Zeit. Markieren Sie Schlüsselwörter im Text.",
                    options = listOf("Skip the instructions", "Read tasks carefully and underline keywords", "Finish in two minutes"),
                    correctIndex = 1,
                    explanationEnglish = "'Schlüsselwörter markieren' = highlight keywords."
                ),
                MockExamQuestion(
                    id = "b1m6_r2",
                    skill = ExamSkill.READING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "What happens if you pass all four modules?",
                    passageGerman = "Das Zertifikat gilt als bestanden, sobald in jedem der vier Module mindestens 60 Prozent erreicht werden.",
                    options = listOf("Certificate is passed with 60% in each module", "Only listening counts", "You need 95% overall"),
                    correctIndex = 0,
                    explanationEnglish = "'mindestens 60 Prozent in jedem Modul' = Goethe B1 rule."
                ),
                MockExamQuestion(
                    id = "b1m6_r3",
                    skill = ExamSkill.READING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "What should Ali do before replying to the email?",
                    passageGerman = "Bitte prüfen Sie Ihren Kalender, bevor Sie den neuen Kundentermin bestätigen.",
                    options = listOf("Delete the email", "Call the police", "Check his calendar first"),
                    correctIndex = 2,
                    explanationEnglish = "'Kalender prüfen, bevor...' = check calendar before..."
                ),
                MockExamQuestion(
                    id = "b1m6_w1",
                    skill = ExamSkill.WRITING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "Pick the right 'während' clause:",
                    options = listOf("Während ich koche, höre ich einen Podcast.", "Während ich koche, ich höre einen Podcast.", "Während koche ich, höre ich einen Podcast."),
                    correctIndex = 0,
                    explanationEnglish = "Main clause verb immediately follows the comma."
                ),
                MockExamQuestion(
                    id = "b1m6_w2",
                    skill = ExamSkill.WRITING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "Pick the correct polite apology:",
                    options = listOf("Es tut mir sehr leid, dass ich mich verspätet habe.", "Ich bin spät, egal.", "Du hast gewartet."),
                    correctIndex = 0,
                    explanationEnglish = "Formal/polite B1 apology with 'dass'."
                ),
                MockExamQuestion(
                    id = "b1m6_w3",
                    skill = ExamSkill.WRITING,
                    type = MockQuestionType.WRITING_TEXT,
                    promptEnglish = "Write a short German thank-you email to your teacher Sara for helping you prepare for B1.",
                    requiredKeywords = listOf("danke", "prüfung", "deutsch", "hilfe", "sara", "vielen dank"),
                    minWords = 6,
                    sampleAnswerGerman = "Liebe Sara, vielen Dank für deine große Hilfe bei meiner Deutsch-Prüfung!",
                    explanationEnglish = "Thank Sara clearly for her help with the exam."
                ),
                MockExamQuestion(
                    id = "b1m6_s1",
                    skill = ExamSkill.SPEAKING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "What is the best reaction if you forget one word in the exam?",
                    options = listOf("Explain it using simpler German words.", "Stop talking completely.", "Leave the room."),
                    correctIndex = 0,
                    explanationEnglish = "Paraphrasing in simple German earns full communication points."
                ),
                MockExamQuestion(
                    id = "b1m6_s2",
                    skill = ExamSkill.SPEAKING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "How do you ask your partner for their idea in Speaking Part 3?",
                    options = listOf("Was hältst du davon?", "Mir egal.", "Sag nichts."),
                    correctIndex = 0,
                    explanationEnglish = "'Was hältst du davon?' = What do you think about it?"
                ),
                MockExamQuestion(
                    id = "b1m6_s3",
                    skill = ExamSkill.SPEAKING,
                    type = MockQuestionType.SPEAKING_MIC,
                    promptEnglish = "Say out loud to complete your B1 simulation:",
                    targetSpeakGerman = "Vielen Dank für Ihre Aufmerksamkeit!",
                    audioGerman = "Vielen Dank für Ihre Aufmerksamkeit!",
                    speaker = Speaker.SARA,
                    explanationEnglish = "Polite final line of the Goethe B1 speaking presentation."
                )
            )
        )
    )
}
