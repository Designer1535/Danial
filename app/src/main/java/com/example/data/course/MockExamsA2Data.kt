package com.example.data.course

object MockExamsA2Data {
    val all: List<MockExamSpec> = listOf(
        MockExamSpec(
            id = "a2_mock_1",
            level = MockExamLevel.A2,
            number = 1,
            title = "A2 Mock 1: Daily Routine & Time",
            topicSummary = "Mornings, work schedule, telling time, short email",
            durationMinutes = 15,
            questions = listOf(
                MockExamQuestion(
                    id = "a2m1_l1",
                    skill = ExamSkill.LISTENING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "Listen to Ali. What time does he wake up?",
                    audioGerman = "Hallo! Ich stehe jeden Tag um halb sieben auf und trinke Kaffee.",
                    speaker = Speaker.ALI,
                    options = listOf("At 6:00", "At 6:30", "At 7:30"),
                    correctIndex = 1,
                    explanationEnglish = "'halb sieben' in German means 6:30 (half an hour before seven)."
                ),
                MockExamQuestion(
                    id = "a2m1_l2",
                    skill = ExamSkill.LISTENING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "When does the meeting with Herr Weber start?",
                    audioGerman = "Guten Morgen, Ali. Unser Termin beginnt heute erst um zehn Uhr fünfzehn.",
                    speaker = Speaker.HERR_WEBER,
                    options = listOf("10:15", "10:45", "9:15"),
                    correctIndex = 0,
                    explanationEnglish = "'zehn Uhr fünfzehn' means 10:15."
                ),
                MockExamQuestion(
                    id = "a2m1_l3",
                    skill = ExamSkill.LISTENING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "What does Sara do in the evening?",
                    audioGerman = "Nach der Arbeit gehe ich einkaufen und dann koche ich Nudeln zu Hause.",
                    speaker = Speaker.SARA,
                    options = listOf("She goes to bed", "She visits Berlin", "She shops and cooks pasta"),
                    correctIndex = 2,
                    explanationEnglish = "'einkaufen' = shop, 'koche Nudeln' = cook pasta."
                ),
                MockExamQuestion(
                    id = "a2m1_r1",
                    skill = ExamSkill.READING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "Read the SMS. Why is Ali coming later?",
                    passageGerman = "Hallo Sara, mein Bus hat zwanzig Minuten Verspätung. Ich komme um neun Uhr zwanzig ins Büro. Bis gleich! Ali",
                    options = listOf("He is sick", "His bus is 20 minutes late", "He forgot his keys"),
                    correctIndex = 1,
                    explanationEnglish = "'Verspätung' means delay."
                ),
                MockExamQuestion(
                    id = "a2m1_r2",
                    skill = ExamSkill.READING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "Read the café sign. When is it open on Saturday?",
                    passageGerman = "Café Danial — Öffnungszeiten: Montag–Freitag 8:00–18:00 Uhr, Samstag 9:00–15:00 Uhr, Sonntag geschlossen.",
                    options = listOf("9:00 to 15:00", "8:00 to 18:00", "Closed all day"),
                    correctIndex = 0,
                    explanationEnglish = "Saturday ('Samstag') is 9:00–15:00; Sunday is closed."
                ),
                MockExamQuestion(
                    id = "a2m1_r3",
                    skill = ExamSkill.READING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "What does the notice say?",
                    passageGerman = "Bitte schalten Sie im Unterricht Ihr Handy aus. Danke!",
                    options = listOf("Bring your laptop", "Turn off your phone in class", "Leave early today"),
                    correctIndex = 1,
                    explanationEnglish = "'schalten Sie ... aus' means turn off."
                ),
                MockExamQuestion(
                    id = "a2m1_w1",
                    skill = ExamSkill.WRITING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "Choose the correct separable verb sentence:",
                    options = listOf("Ich aufstehe um sieben Uhr.", "Ich stehe um sieben Uhr auf.", "Ich um sieben Uhr aufstehe."),
                    correctIndex = 1,
                    explanationEnglish = "With separable verbs, the prefix 'auf' goes to the very end."
                ),
                MockExamQuestion(
                    id = "a2m1_w2",
                    skill = ExamSkill.WRITING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "Which greeting fits a message to your friend Sara?",
                    options = listOf("Sehr geehrte Damen und Herren,", "Liebe Sara,", "Mit freundlichen Grüßen,"),
                    correctIndex = 1,
                    explanationEnglish = "Use 'Liebe Sara,' for a friendly informal message."
                ),
                MockExamQuestion(
                    id = "a2m1_w3",
                    skill = ExamSkill.WRITING,
                    type = MockQuestionType.WRITING_TEXT,
                    promptEnglish = "Write a short German SMS to Ali saying you will meet him tomorrow at 10 o'clock at the café.",
                    requiredKeywords = listOf("morgen", "zehn", "café", "10"),
                    minWords = 5,
                    sampleAnswerGerman = "Hallo Ali, wir treffen uns morgen um zehn Uhr im Café. Bis bald!",
                    explanationEnglish = "Include when ('morgen'), the time ('10'/'zehn'), and where ('Café')."
                ),
                MockExamQuestion(
                    id = "a2m1_s1",
                    skill = ExamSkill.SPEAKING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "How do you ask politely for the time in German?",
                    options = listOf("Wie spät ist es, bitte?", "Wo wohnt das Auto?", "Ich habe Hunger."),
                    correctIndex = 0,
                    explanationEnglish = "'Wie spät ist es, bitte?' means 'What time is it, please?'"
                ),
                MockExamQuestion(
                    id = "a2m1_s2",
                    skill = ExamSkill.SPEAKING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "Someone asks 'Wann beginnt deine Arbeit?' What is the best reply?",
                    options = listOf("In der Küche.", "Um neun Uhr.", "Sehr lecker!"),
                    correctIndex = 1,
                    explanationEnglish = "Answer 'wann' (when) with 'um + time'."
                ),
                MockExamQuestion(
                    id = "a2m1_s3",
                    skill = ExamSkill.SPEAKING,
                    type = MockQuestionType.SPEAKING_MIC,
                    promptEnglish = "Say this sentence out loud to introduce your routine:",
                    targetSpeakGerman = "Ich stehe um sieben Uhr auf.",
                    audioGerman = "Ich stehe um sieben Uhr auf.",
                    speaker = Speaker.ALI,
                    explanationEnglish = "Clear practice for separable verb word order ('stehe ... auf')."
                )
            )
        ),
        MockExamSpec(
            id = "a2_mock_2",
            level = MockExamLevel.A2,
            number = 2,
            title = "A2 Mock 2: Apartment & City",
            topicSummary = "Renting a flat, rooms, furniture, giving directions",
            durationMinutes = 15,
            questions = listOf(
                MockExamQuestion(
                    id = "a2m2_l1",
                    skill = ExamSkill.LISTENING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "How many rooms does the apartment have?",
                    audioGerman = "Meine neue Wohnung hat drei Zimmer, eine kleine Küche und einen Balkon.",
                    speaker = Speaker.LENA,
                    options = listOf("Two rooms", "Three rooms", "Four rooms"),
                    correctIndex = 1,
                    explanationEnglish = "'drei Zimmer' means three rooms."
                ),
                MockExamQuestion(
                    id = "a2m2_l2",
                    skill = ExamSkill.LISTENING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "Where is the pharmacy?",
                    audioGerman = "Gehen Sie geradeaus und dann die erste Straße links. Dort ist die Apotheke.",
                    speaker = Speaker.OMAR,
                    options = listOf("Straight ahead, then first street left", "Behind the train station", "On the second floor"),
                    correctIndex = 0,
                    explanationEnglish = "'geradeaus' = straight ahead, 'links' = left."
                ),
                MockExamQuestion(
                    id = "a2m2_l3",
                    skill = ExamSkill.LISTENING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "How much is the monthly rent (warm)?",
                    audioGerman = "Die Miete kostet warm achthundert Euro im Monat.",
                    speaker = Speaker.HERR_WEBER,
                    options = listOf("600 Euro", "700 Euro", "800 Euro"),
                    correctIndex = 2,
                    explanationEnglish = "'achthundert Euro' means 800 Euro."
                ),
                MockExamQuestion(
                    id = "a2m2_r1",
                    skill = ExamSkill.READING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "Read the flat ad. What is allowed?",
                    passageGerman = "2-Zimmer-Wohnung in Altona, 650 € kalt, ab sofort frei. Balkon vorhanden. Keine Haustiere.",
                    options = listOf("Pets are allowed", "Available immediately", "Rent includes heating"),
                    correctIndex = 1,
                    explanationEnglish = "'ab sofort frei' means available immediately."
                ),
                MockExamQuestion(
                    id = "a2m2_r2",
                    skill = ExamSkill.READING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "Where is the key?",
                    passageGerman = "Lieber Ali, ich bin kurz im Supermarkt. Der Schlüssel liegt auf dem Tisch neben der Lampe. Sara",
                    options = listOf("Under the bed", "In the kitchen drawer", "On the table next to the lamp"),
                    correctIndex = 2,
                    explanationEnglish = "'auf dem Tisch neben der Lampe' = on the table next to the lamp."
                ),
                MockExamQuestion(
                    id = "a2m2_r3",
                    skill = ExamSkill.READING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "Which sign is about quiet hours?",
                    passageGerman = "Hausordnung: Bitte vermeiden Sie laute Musik nach 22 Uhr.",
                    options = listOf("No loud music after 10 PM", "Lock the door at 8 PM", "No bicycles inside"),
                    correctIndex = 0,
                    explanationEnglish = "'laute Musik nach 22 Uhr' refers to loud music after 10 PM."
                ),
                MockExamQuestion(
                    id = "a2m2_w1",
                    skill = ExamSkill.WRITING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "Pick the correct Dative location sentence:",
                    options = listOf("Das Buch liegt auf dem Tisch.", "Das Buch liegt auf den Tisch.", "Das Buch liegt auf die Tisch."),
                    correctIndex = 0,
                    explanationEnglish = "Location ('wo?') takes Dative: 'auf dem Tisch'."
                ),
                MockExamQuestion(
                    id = "a2m2_w2",
                    skill = ExamSkill.WRITING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "Pick the correct word for 'balcony':",
                    options = listOf("die Balkon", "der Balkon", "das Balkon"),
                    correctIndex = 1,
                    explanationEnglish = "'der Balkon' is masculine."
                ),
                MockExamQuestion(
                    id = "a2m2_w3",
                    skill = ExamSkill.WRITING,
                    type = MockQuestionType.WRITING_TEXT,
                    promptEnglish = "Write a short message asking about the apartment rent and when you can visit it.",
                    requiredKeywords = listOf("wohnung", "miete", "besichtigen", "termin"),
                    minWords = 5,
                    sampleAnswerGerman = "Hallo, wie hoch ist die Miete für die Wohnung? Wann kann ich sie besichtigen?",
                    explanationEnglish = "Ask about 'Wohnung', 'Miete', and a visit ('besichtigen'/'Termin')."
                ),
                MockExamQuestion(
                    id = "a2m2_s1",
                    skill = ExamSkill.SPEAKING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "How do you ask a stranger where the supermarket is?",
                    options = listOf("Entschuldigung, wo ist der Supermarkt?", "Wie heißt der Supermarkt?", "Ich kaufe Brot."),
                    correctIndex = 0,
                    explanationEnglish = "Start politely with 'Entschuldigung, wo ist ...?'"
                ),
                MockExamQuestion(
                    id = "a2m2_s2",
                    skill = ExamSkill.SPEAKING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "A friend asks 'Hast du einen Garten?' What fits?",
                    options = listOf("Nein, aber ich habe einen Balkon.", "Der Tisch ist neu.", "Bis Montag!"),
                    correctIndex = 0,
                    explanationEnglish = "Natural A2 contrast using 'aber'."
                ),
                MockExamQuestion(
                    id = "a2m2_s3",
                    skill = ExamSkill.SPEAKING,
                    type = MockQuestionType.SPEAKING_MIC,
                    promptEnglish = "Say out loud to ask for the way to the station:",
                    targetSpeakGerman = "Wo ist der Bahnhof, bitte?",
                    audioGerman = "Wo ist der Bahnhof, bitte?",
                    speaker = Speaker.ALI,
                    explanationEnglish = "A core A2 travel and city question."
                )
            )
        ),
        MockExamSpec(
            id = "a2_mock_3",
            level = MockExamLevel.A2,
            number = 3,
            title = "A2 Mock 3: Shopping & Prices",
            topicSummary = "Stores, clothing sizes, paying, comparing items",
            durationMinutes = 15,
            questions = listOf(
                MockExamQuestion(
                    id = "a2m3_l1",
                    skill = ExamSkill.LISTENING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "How much does the jacket cost?",
                    audioGerman = "Die blaue Jacke kostet heute nur neunundvierzig Euro.",
                    speaker = Speaker.LENA,
                    options = listOf("39 Euro", "49 Euro", "59 Euro"),
                    correctIndex = 1,
                    explanationEnglish = "'neunundvierzig' = 49."
                ),
                MockExamQuestion(
                    id = "a2m3_l2",
                    skill = ExamSkill.LISTENING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "How would the customer like to pay?",
                    audioGerman = "Ich bezahle lieber mit Karte, ich habe nicht genug Bargeld dabei.",
                    speaker = Speaker.ALI,
                    options = listOf("By card", "In cash", "Next week"),
                    correctIndex = 0,
                    explanationEnglish = "'mit Karte' = by card."
                ),
                MockExamQuestion(
                    id = "a2m3_l3",
                    skill = ExamSkill.LISTENING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "Which size does Sara need?",
                    audioGerman = "Haben Sie diesen Pullover auch in Größe M?",
                    speaker = Speaker.SARA,
                    options = listOf("Small", "Large", "Medium"),
                    correctIndex = 2,
                    explanationEnglish = "'Größe M' = size Medium."
                ),
                MockExamQuestion(
                    id = "a2m3_r1",
                    skill = ExamSkill.READING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "Read the store sign. What is on sale?",
                    passageGerman = "SOMMERSCHLUSSVERKAUF: Alle Schuhe und T-Shirts 30% günstiger!",
                    options = listOf("Bread and milk", "Shoes and T-shirts", "Books and pens"),
                    correctIndex = 1,
                    explanationEnglish = "'Schuhe und T-Shirts 30% günstiger' = 30% cheaper."
                ),
                MockExamQuestion(
                    id = "a2m3_r2",
                    skill = ExamSkill.READING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "What does the receipt note say about returns?",
                    passageGerman = "Umtausch nur mit Kassenbon innerhalb von 14 Tagen möglich.",
                    options = listOf("Exchange within 14 days with receipt", "No exchanges ever", "Call after 30 days"),
                    correctIndex = 0,
                    explanationEnglish = "'Kassenbon' = receipt, '14 Tagen' = 14 days."
                ),
                MockExamQuestion(
                    id = "a2m3_r3",
                    skill = ExamSkill.READING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "What did Ali forget to buy?",
                    passageGerman = "Einkaufsliste: Milch ✓, Brot ✓, Äpfel ✓, Kaffee (nicht gefunden).",
                    options = listOf("Milk", "Apples", "Coffee"),
                    correctIndex = 2,
                    explanationEnglish = "Only coffee says 'nicht gefunden' (not found)."
                ),
                MockExamQuestion(
                    id = "a2m3_w1",
                    skill = ExamSkill.WRITING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "Pick the correct comparative sentence:",
                    options = listOf("Dieser Mantel ist billiger als der andere.", "Dieser Mantel ist mehr billig als der andere.", "Dieser Mantel ist billigst als der andere."),
                    correctIndex = 0,
                    explanationEnglish = "Comparative uses '-er + als' ('billiger als')."
                ),
                MockExamQuestion(
                    id = "a2m3_w2",
                    skill = ExamSkill.WRITING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "Choose the right Akkusativ article:",
                    options = listOf("Ich kaufe einen Apfel.", "Ich kaufe ein Apfel.", "Ich kaufe einem Apfel."),
                    correctIndex = 0,
                    explanationEnglish = "'der Apfel' becomes 'einen Apfel' as a direct object (Akkusativ)."
                ),
                MockExamQuestion(
                    id = "a2m3_w3",
                    skill = ExamSkill.WRITING,
                    type = MockQuestionType.WRITING_TEXT,
                    promptEnglish = "Write a short German note saying your new shoes are too small and you want to exchange them.",
                    requiredKeywords = listOf("schuhe", "klein", "umtauschen", "größe"),
                    minWords = 5,
                    sampleAnswerGerman = "Hallo, die Schuhe sind leider zu klein. Kann ich sie umtauschen?",
                    explanationEnglish = "Mention 'Schuhe', 'klein', and 'umtauschen' (exchange)."
                ),
                MockExamQuestion(
                    id = "a2m3_s1",
                    skill = ExamSkill.SPEAKING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "How do you ask the price of something?",
                    options = listOf("Was kostet das?", "Wo ist der Arzt?", "Wie alt bist du?"),
                    correctIndex = 0,
                    explanationEnglish = "'Was kostet das?' means 'How much does this cost?'"
                ),
                MockExamQuestion(
                    id = "a2m3_s2",
                    skill = ExamSkill.SPEAKING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "Cashier: 'Brauchen Sie eine Tüte?' Best answer:",
                    options = listOf("Ja, gerne eine Tüte.", "Ich fahre Zug.", "Es ist kalt."),
                    correctIndex = 0,
                    explanationEnglish = "Polite reply to offer of a shopping bag."
                ),
                MockExamQuestion(
                    id = "a2m3_s3",
                    skill = ExamSkill.SPEAKING,
                    type = MockQuestionType.SPEAKING_MIC,
                    promptEnglish = "Say out loud to pay by card:",
                    targetSpeakGerman = "Ich zahle mit Karte, bitte.",
                    audioGerman = "Ich zahle mit Karte, bitte.",
                    speaker = Speaker.ALI,
                    explanationEnglish = "Everyday polite checkout phrase."
                )
            )
        ),
        MockExamSpec(
            id = "a2_mock_4",
            level = MockExamLevel.A2,
            number = 4,
            title = "A2 Mock 4: Health & Doctor",
            topicSummary = "Doctor visit, symptoms, medicine, sick note",
            durationMinutes = 15,
            questions = listOf(
                MockExamQuestion(
                    id = "a2m4_l1",
                    skill = ExamSkill.LISTENING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "What problem does Ali have?",
                    audioGerman = "Herr Doktor, ich habe seit gestern starke Kopfschmerzen und Fieber.",
                    speaker = Speaker.ALI,
                    options = listOf("Broken leg", "Headache and fever", "Toothache"),
                    correctIndex = 1,
                    explanationEnglish = "'Kopfschmerzen und Fieber' = headache and fever."
                ),
                MockExamQuestion(
                    id = "a2m4_l2",
                    skill = ExamSkill.LISTENING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "How often should the patient take the medicine?",
                    audioGerman = "Nehmen Sie die Tabletten dreimal täglich nach dem Essen.",
                    speaker = Speaker.HERR_WEBER,
                    options = listOf("Three times a day after eating", "Once before sleep", "Twice a week"),
                    correctIndex = 0,
                    explanationEnglish = "'dreimal täglich nach dem Essen' = three times daily after meals."
                ),
                MockExamQuestion(
                    id = "a2m4_l3",
                    skill = ExamSkill.LISTENING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "How long must Ali rest at home?",
                    audioGerman = "Ich schreibe Sie für drei Tage krank. Trinken Sie viel Tee.",
                    speaker = Speaker.HERR_WEBER,
                    options = listOf("One day", "Two days", "Three days"),
                    correctIndex = 2,
                    explanationEnglish = "'für drei Tage krank' = sick leave for three days."
                ),
                MockExamQuestion(
                    id = "a2m4_r1",
                    skill = ExamSkill.READING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "Read the clinic notice. When is the doctor back?",
                    passageGerman = "Unsere Praxis ist vom 5. bis 9. Mai geschlossen. Ab dem 10. Mai sind wir wieder für Sie da.",
                    options = listOf("May 5", "May 10", "May 15"),
                    correctIndex = 1,
                    explanationEnglish = "'Ab dem 10. Mai' = from May 10 onward."
                ),
                MockExamQuestion(
                    id = "a2m4_r2",
                    skill = ExamSkill.READING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "What should Ali bring to his appointment?",
                    passageGerman = "Erinnerung: Ihr Zahnarzt-Termin ist morgen um 11 Uhr. Bitte bringen Sie Ihre Krankenkassenkarte mit.",
                    options = listOf("Health insurance card", "Passport photo", "Driving license"),
                    correctIndex = 0,
                    explanationEnglish = "'Krankenkassenkarte' = health insurance card."
                ),
                MockExamQuestion(
                    id = "a2m4_r3",
                    skill = ExamSkill.READING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "What is the advice in the health tip?",
                    passageGerman = "Bei Erkältung sollten Sie viel Wasser trinken und früh schlafen gehen.",
                    options = listOf("Run a marathon", "Eat cold ice cream", "Drink water and sleep early"),
                    correctIndex = 2,
                    explanationEnglish = "'viel Wasser trinken und früh schlafen' = drink lots of water and sleep early."
                ),
                MockExamQuestion(
                    id = "a2m4_w1",
                    skill = ExamSkill.WRITING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "Choose the right modal verb for doctor's advice:",
                    options = listOf("Sie sollen im Bett bleiben.", "Sie tanzen im Bett bleiben.", "Sie haben im Bett bleiben."),
                    correctIndex = 0,
                    explanationEnglish = "'sollen' is used to pass on advice or recommendations."
                ),
                MockExamQuestion(
                    id = "a2m4_w2",
                    skill = ExamSkill.WRITING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "Choose the correct polite imperative:",
                    options = listOf("Trinken Sie viel Tee!", "Trinkt du viel Tee!", "Sie trinken viel Tee!"),
                    correctIndex = 0,
                    explanationEnglish = "Polite command puts verb first before 'Sie': 'Trinken Sie ...'"
                ),
                MockExamQuestion(
                    id = "a2m4_w3",
                    skill = ExamSkill.WRITING,
                    type = MockQuestionType.WRITING_TEXT,
                    promptEnglish = "Write a short German email to Herr Weber saying you are sick today and cannot come to work.",
                    requiredKeywords = listOf("krank", "heute", "arbeit", "nicht"),
                    minWords = 5,
                    sampleAnswerGerman = "Hallo Herr Weber, ich bin heute leider krank und kann nicht zur Arbeit kommen.",
                    explanationEnglish = "Include 'krank', 'heute', and 'Arbeit'."
                ),
                MockExamQuestion(
                    id = "a2m4_s1",
                    skill = ExamSkill.SPEAKING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "How do you say 'Good recovery / Get well soon' in German?",
                    options = listOf("Gute Besserung!", "Guten Appetit!", "Viel Spaß!"),
                    correctIndex = 0,
                    explanationEnglish = "'Gute Besserung!' is the warm German wish when someone is ill."
                ),
                MockExamQuestion(
                    id = "a2m4_s2",
                    skill = ExamSkill.SPEAKING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "Reception: 'Haben Sie einen Termin?' Good answer:",
                    options = listOf("Ja, um zehn Uhr.", "Der Kaffee ist heiß.", "Im Supermarkt."),
                    correctIndex = 0,
                    explanationEnglish = "Confirm your appointment time clearly."
                ),
                MockExamQuestion(
                    id = "a2m4_s3",
                    skill = ExamSkill.SPEAKING,
                    type = MockQuestionType.SPEAKING_MIC,
                    promptEnglish = "Say out loud to request a doctor appointment:",
                    targetSpeakGerman = "Ich brauche einen Termin beim Arzt.",
                    audioGerman = "Ich brauche einen Termin beim Arzt.",
                    speaker = Speaker.ALI,
                    explanationEnglish = "Useful phrase when calling a clinic."
                )
            )
        ),
        MockExamSpec(
            id = "a2_mock_5",
            level = MockExamLevel.A2,
            number = 5,
            title = "A2 Mock 5: Work & Office Emails",
            topicSummary = "Boss meetings, deadlines, past tense (Perfekt)",
            durationMinutes = 15,
            questions = listOf(
                MockExamQuestion(
                    id = "a2m5_l1",
                    skill = ExamSkill.LISTENING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "What did Herr Weber ask Ali to send?",
                    audioGerman = "Ali, haben Sie die E-Mail an den Kunden schon geschickt?",
                    speaker = Speaker.HERR_WEBER,
                    options = listOf("A postcard", "An email to the client", "A coffee mug"),
                    correctIndex = 1,
                    explanationEnglish = "'E-Mail an den Kunden' = email to the client."
                ),
                MockExamQuestion(
                    id = "a2m5_l2",
                    skill = ExamSkill.LISTENING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "When did Omar finish fixing the company car?",
                    audioGerman = "Ich habe das Auto gestern Nachmittag repariert.",
                    speaker = Speaker.OMAR,
                    options = listOf("Yesterday afternoon", "Last month", "Tomorrow morning"),
                    correctIndex = 0,
                    explanationEnglish = "'gestern Nachmittag' = yesterday afternoon."
                ),
                MockExamQuestion(
                    id = "a2m5_l3",
                    skill = ExamSkill.LISTENING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "Where is the team lunch today?",
                    audioGerman = "Wir treffen uns um zwölf Uhr dreißig im Café neben dem Büro.",
                    speaker = Speaker.SARA,
                    options = listOf("At home", "At the airport", "At the café next to the office"),
                    correctIndex = 2,
                    explanationEnglish = "'im Café neben dem Büro' = in the café next to the office."
                ),
                MockExamQuestion(
                    id = "a2m5_r1",
                    skill = ExamSkill.READING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "Read the work email. What happens on Friday?",
                    passageGerman = "Liebe Kolleginnen und Kollegen, am Freitag findet um 14 Uhr unsere Teamsitzung in Raum B statt. Bitte pünktlich kommen!",
                    options = listOf("Office closes", "Team meeting in Room B at 2 PM", "Holiday party"),
                    correctIndex = 1,
                    explanationEnglish = "'Teamsitzung' = team meeting; '14 Uhr' = 2 PM."
                ),
                MockExamQuestion(
                    id = "a2m5_r2",
                    skill = ExamSkill.READING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "What does 'pünktlich' mean in the message?",
                    passageGerman = "Unser Chef legt großen Wert darauf, dass wir pünktlich beginnen.",
                    options = listOf("On time", "Slowly", "Quietly"),
                    correctIndex = 0,
                    explanationEnglish = "'pünktlich' means punctual / on time."
                ),
                MockExamQuestion(
                    id = "a2m5_r3",
                    skill = ExamSkill.READING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "Who is on vacation?",
                    passageGerman = "Abwesenheitsnotiz: Lena ist bis zum 20. Juni im Urlaub. Bei Fragen schreiben Sie bitte an Omar.",
                    options = listOf("Omar", "Ali", "Lena"),
                    correctIndex = 2,
                    explanationEnglish = "Lena is 'im Urlaub' (on vacation) until June 20."
                ),
                MockExamQuestion(
                    id = "a2m5_w1",
                    skill = ExamSkill.WRITING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "Choose the correct Perfekt sentence:",
                    options = listOf("Ich habe gestern gearbeitet.", "Ich bin gestern gearbeitet.", "Ich habe gestern arbeiten."),
                    correctIndex = 0,
                    explanationEnglish = "'arbeiten' uses 'haben' + 'gearbeitet'."
                ),
                MockExamQuestion(
                    id = "a2m5_w2",
                    skill = ExamSkill.WRITING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "Choose the right ending for a formal email:",
                    options = listOf("Mit freundlichen Grüßen,", "Tschüssi,", "Bis gleich!"),
                    correctIndex = 0,
                    explanationEnglish = "'Mit freundlichen Grüßen,' is the standard formal closing."
                ),
                MockExamQuestion(
                    id = "a2m5_w3",
                    skill = ExamSkill.WRITING,
                    type = MockQuestionType.WRITING_TEXT,
                    promptEnglish = "Write a short reply confirming you can join the meeting on Monday at 9 AM.",
                    requiredKeywords = listOf("montag", "neun", "9", "termin", "danke"),
                    minWords = 5,
                    sampleAnswerGerman = "Danke für die Einladung! Ich komme am Montag um 9 Uhr zum Termin.",
                    explanationEnglish = "Confirm the day ('Montag'), time ('9'/'neun'), and polite thanks ('Danke')."
                ),
                MockExamQuestion(
                    id = "a2m5_s1",
                    skill = ExamSkill.SPEAKING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "How do you ask your boss to repeat something politely?",
                    options = listOf("Können Sie das bitte wiederholen?", "Mach schnell!", "Was willst du?"),
                    correctIndex = 0,
                    explanationEnglish = "Use formal 'Sie' + 'bitte wiederholen'."
                ),
                MockExamQuestion(
                    id = "a2m5_s2",
                    skill = ExamSkill.SPEAKING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "Colleague: 'Wo hast du früher gearbeitet?' Good reply:",
                    options = listOf("Ich habe in einer Bäckerei gearbeitet.", "Um acht Uhr.", "Auf dem Tisch."),
                    correctIndex = 0,
                    explanationEnglish = "Simple Perfekt answer describing past work."
                ),
                MockExamQuestion(
                    id = "a2m5_s3",
                    skill = ExamSkill.SPEAKING,
                    type = MockQuestionType.SPEAKING_MIC,
                    promptEnglish = "Say out loud to confirm you will be on time:",
                    targetSpeakGerman = "Ich bin morgen pünktlich im Büro.",
                    audioGerman = "Ich bin morgen pünktlich im Büro.",
                    speaker = Speaker.ALI,
                    explanationEnglish = "Confident workplace sentence."
                )
            )
        ),
        MockExamSpec(
            id = "a2_mock_6",
            level = MockExamLevel.A2,
            number = 6,
            title = "A2 Mock 6: Travel & Leisure",
            topicSummary = "Train tickets, hotels, hobbies, weil/dass clauses",
            durationMinutes = 15,
            questions = listOf(
                MockExamQuestion(
                    id = "a2m6_l1",
                    skill = ExamSkill.LISTENING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "Which platform does the train to Munich leave from?",
                    audioGerman = "Achtung! Der ICE nach München fährt heute von Gleis sieben ab.",
                    speaker = Speaker.SARA,
                    options = listOf("Platform 5", "Platform 7", "Platform 9"),
                    correctIndex = 1,
                    explanationEnglish = "'Gleis sieben' = platform 7."
                ),
                MockExamQuestion(
                    id = "a2m6_l2",
                    skill = ExamSkill.LISTENING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "Why does Ali like traveling by train?",
                    audioGerman = "Ich fahre gern mit dem Zug, weil ich dabei lesen und entspannen kann.",
                    speaker = Speaker.ALI,
                    options = listOf("He can read and relax", "It is faster than flying", "He hates cafés"),
                    correctIndex = 0,
                    explanationEnglish = "'lesen und entspannen' = read and relax."
                ),
                MockExamQuestion(
                    id = "a2m6_l3",
                    skill = ExamSkill.LISTENING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "What is included in the hotel price?",
                    audioGerman = "Ein Doppelzimmer kostet neunzig Euro pro Nacht, inklusive Frühstück.",
                    speaker = Speaker.LENA,
                    options = listOf("Car rental", "Train pass", "Breakfast"),
                    correctIndex = 2,
                    explanationEnglish = "'inklusive Frühstück' = breakfast included."
                ),
                MockExamQuestion(
                    id = "a2m6_r1",
                    skill = ExamSkill.READING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "Read the invitation. What should guests bring?",
                    passageGerman = "Ich feiere am Samstag meinen Geburtstag im Park. Bringt bitte gute Laune und etwas zu trinken mit!",
                    options = listOf("Umbrellas only", "Good mood and something to drink", "A winter coat"),
                    correctIndex = 1,
                    explanationEnglish = "'etwas zu trinken' = something to drink."
                ),
                MockExamQuestion(
                    id = "a2m6_r2",
                    skill = ExamSkill.READING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "Read the hotel message. What time is breakfast?",
                    passageGerman = "Herzlich willkommen im Hotel Sonne! Frühstück gibt es täglich von 7:00 bis 10:00 Uhr.",
                    options = listOf("7:00 to 10:00", "8:00 to 11:00", "6:00 to 9:00"),
                    correctIndex = 0,
                    explanationEnglish = "'von 7:00 bis 10:00 Uhr' = 7:00 AM to 10:00 AM."
                ),
                MockExamQuestion(
                    id = "a2m6_r3",
                    skill = ExamSkill.READING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "What happened to the train?",
                    passageGerman = "Wegen einer Reparatur hält der Regionalzug heute nicht in Bergdorf.",
                    options = listOf("It is free today", "It arrives early", "It does not stop in Bergdorf"),
                    correctIndex = 2,
                    explanationEnglish = "'hält ... nicht' = does not stop."
                ),
                MockExamQuestion(
                    id = "a2m6_w1",
                    skill = ExamSkill.WRITING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "Pick the correct 'weil' word order:",
                    options = listOf("Ich bleibe zu Hause, weil ich müde bin.", "Ich bleibe zu Hause, weil ich bin müde.", "Ich bleibe zu Hause, weil müde ich bin."),
                    correctIndex = 0,
                    explanationEnglish = "After 'weil', the conjugated verb moves to the end."
                ),
                MockExamQuestion(
                    id = "a2m6_w2",
                    skill = ExamSkill.WRITING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "Pick the right Dative verb sentence:",
                    options = listOf("Das Buch gefällt mir gut.", "Das Buch gefällt mich gut.", "Das Buch gefällt ich gut."),
                    correctIndex = 0,
                    explanationEnglish = "'gefallen' takes Dative ('mir')."
                ),
                MockExamQuestion(
                    id = "a2m6_w3",
                    skill = ExamSkill.WRITING,
                    type = MockQuestionType.WRITING_TEXT,
                    promptEnglish = "Write a short invitation to a friend for a coffee or cinema on the weekend.",
                    requiredKeywords = listOf("wochenende", "samstag", "sonntag", "kaffee", "kino", "lust"),
                    minWords = 5,
                    sampleAnswerGerman = "Hallo Lena, hast du am Wochenende Lust auf Kaffee oder Kino?",
                    explanationEnglish = "Invite for the weekend and suggest an activity ('Kaffee'/'Kino')."
                ),
                MockExamQuestion(
                    id = "a2m6_s1",
                    skill = ExamSkill.SPEAKING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "How do you buy a one-way ticket to Hamburg?",
                    options = listOf("Eine Fahrkarte nach Hamburg, einfach bitte.", "Ein Brot nach Hamburg.", "Gute Besserung!"),
                    correctIndex = 0,
                    explanationEnglish = "'einfach' = one-way ticket; 'hin und zurück' = round trip."
                ),
                MockExamQuestion(
                    id = "a2m6_s2",
                    skill = ExamSkill.SPEAKING,
                    type = MockQuestionType.MCQ,
                    promptEnglish = "Friend: 'Möchtest du am Sonntag schwimmen gehen?' Positive reply:",
                    options = listOf("Ja, das klingt super!", "Auf dem Gleis.", "Ich bin müde gestern."),
                    correctIndex = 0,
                    explanationEnglish = "'Ja, das klingt super!' means 'Yes, that sounds great!'"
                ),
                MockExamQuestion(
                    id = "a2m6_s3",
                    skill = ExamSkill.SPEAKING,
                    type = MockQuestionType.SPEAKING_MIC,
                    promptEnglish = "Say out loud to check your train platform:",
                    targetSpeakGerman = "Von welchem Gleis fährt der Zug ab?",
                    audioGerman = "Von welchem Gleis fährt der Zug ab?",
                    speaker = Speaker.ALI,
                    explanationEnglish = "Essential station question for A2 travelers."
                )
            )
        )
    )
}
