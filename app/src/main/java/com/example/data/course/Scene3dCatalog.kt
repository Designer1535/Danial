package com.example.data.course

data class Scene3dSpec(
    val id: String,
    val titleGerman: String,
    val titleEnglish: String,
    val boardTitle: String,
    val levelTag: String,
    val primarySpeaker: Speaker,
    val secondarySpeaker: Speaker,
    val objects: List<CafeObjectItem>,
    val dialogueLines: List<DialogueLine>,
    val respondPrompts: List<CafeRespondPrompt>,
    val testQuestions: List<CafeTestQuestion>
) {
    val primary3dId: String get() = speakerToSceneId(primarySpeaker)
    val secondary3dId: String get() = speakerToSceneId(secondarySpeaker)

    fun objectById(objId: String): CafeObjectItem? = objects.firstOrNull { it.id == objId }

    companion object {
        fun speakerToSceneId(speaker: Speaker): String = when (speaker) {
            Speaker.SARA -> "sara"
            Speaker.ALI -> "ali"
            Speaker.HERR_WEBER -> "weber"
            Speaker.LENA -> "lena"
            Speaker.OMAR -> "omar"
            Speaker.BRUNO -> "bruno"
        }

        fun sceneIdToSpeaker(id: String): Speaker = when (id) {
            "ali" -> Speaker.ALI
            "weber" -> Speaker.HERR_WEBER
            "lena" -> Speaker.LENA
            "omar" -> Speaker.OMAR
            "bruno" -> Speaker.BRUNO
            else -> Speaker.SARA
        }
    }
}

object Scene3dCatalog {

    val cafe: Scene3dSpec = Scene3dSpec(
        id = "cafe",
        titleGerman = "Im Café",
        titleEnglish = "Tap 8 café objects, talk with Lena & Ali, order politely, and pass the 70% test.",
        boardTitle = "CAFÉ FALCO",
        levelTag = "A1–A2",
        primarySpeaker = Speaker.LENA,
        secondarySpeaker = Speaker.ALI,
        objects = Cafe3dLessonData.objects,
        dialogueLines = listOf(
            DialogueLine(
                speaker = Speaker.LENA,
                german = "Hallo! Willkommen im Café Falco. Was möchten Sie bestellen?",
                romanUrdu = "Hello! Welcome to Café Falco. What would you like to order?"
            ),
            DialogueLine(
                speaker = Speaker.ALI,
                german = "Guten Tag! Kann ich bitte die Speisekarte sehen?",
                romanUrdu = "Good day! Can I please see the menu?"
            ),
            DialogueLine(
                speaker = Speaker.LENA,
                german = "Natürlich, hier ist die Speisekarte. Wir haben heute frischen Kuchen!",
                romanUrdu = "Of course, here is the menu. We have fresh cake today!"
            ),
            DialogueLine(
                speaker = Speaker.ALI,
                german = "Super! Ich nehme einen Kaffee, ein Stück Kuchen und ein Glas Wasser.",
                romanUrdu = "Great! I will take a coffee, a piece of cake, and a glass of water."
            ),
            DialogueLine(
                speaker = Speaker.LENA,
                german = "Sehr gerne! Ich bringe alles sofort an Ihren Tisch.",
                romanUrdu = "Gladly! I will bring everything to your table right away."
            )
        ),
        respondPrompts = Cafe3dLessonData.respondPrompts.map {
            it.copy(
                speaker = Speaker.LENA,
                sadHintEnglish = it.sadHintEnglish.replace("Sara", "Lena")
            )
        },
        testQuestions = Cafe3dLessonData.testQuestions.map {
            it.copy(promptEnglish = it.promptEnglish.replace("Sara", "Lena"))
        }
    )

    val supermarket: Scene3dSpec = Scene3dSpec(
        id = "supermarket",
        titleGerman = "Im Supermarkt",
        titleEnglish = "Learn 8 grocery words, ask prices with Sara & Ali, and pay at the register.",
        boardTitle = "SUPERMARKT",
        levelTag = "A2",
        primarySpeaker = Speaker.SARA,
        secondarySpeaker = Speaker.ALI,
        objects = listOf(
            CafeObjectItem("milch", "Milch", WordGender.DIE, "milk", "Ich brauche eine Packung Milch.", "I need a carton of milk.", "🥛"),
            CafeObjectItem("brot", "Brot", WordGender.DAS, "bread", "Das Brot ist heute frisch.", "The bread is fresh today.", "🍞"),
            CafeObjectItem("apfel", "Apfel", WordGender.DER, "apple", "Ein roter Apfel, bitte.", "One red apple, please.", "🍎"),
            CafeObjectItem("wasser", "Wasser", WordGender.DAS, "water", "Wo steht das Wasser?", "Where is the water?", "💧"),
            CafeObjectItem("korb", "Korb", WordGender.DER, "basket", "Ich nehme einen Korb.", "I am taking a basket.", "🧺"),
            CafeObjectItem("kasse", "Kasse", WordGender.DIE, "cash register", "Wir zahlen an der Kasse.", "We pay at the register.", "💳"),
            CafeObjectItem("tuete", "Tüte", WordGender.DIE, "bag", "Brauchen Sie eine Tüte?", "Do you need a bag?", "🛍️"),
            CafeObjectItem("preis", "Preis", WordGender.DER, "price", "Wie hoch ist der Preis?", "How much is the price?", "🏷️")
        ),
        dialogueLines = listOf(
            DialogueLine(Speaker.SARA, "Hallo! Suchst du etwas Bestimmtes?", "Hello! Are you looking for something specific?"),
            DialogueLine(Speaker.ALI, "Ja, ich brauche Milch, Brot und drei Äpfel.", "Yes, I need milk, bread, and three apples."),
            DialogueLine(Speaker.SARA, "Die Milch ist dort links und das Brot liegt vorne.", "The milk is over there on the left and the bread is in front."),
            DialogueLine(Speaker.ALI, "Danke! Brauche ich an der Kasse eine Tüte?", "Thanks! Do I need a bag at the register?"),
            DialogueLine(Speaker.SARA, "Wenn du keinen Korb hast, ist eine Tüte sehr praktisch.", "If you don't have a basket, a bag is very useful.")
        ),
        respondPrompts = listOf(
            CafeRespondPrompt(
                id = "sm_r1",
                speaker = Speaker.SARA,
                promptGerman = "Was möchtest du heute einkaufen?",
                promptEnglish = "What would you like to buy today?",
                targetSpeakGerman = "Ich brauche Milch und Brot.",
                options = listOf("Ich brauche Milch und Brot.", "Der Zug fährt ab.", "Mein Bein tut weh."),
                correctIndex = 0,
                happyReplyGerman = "Super, beides findest du hier ganz frisch!",
                happyReplyEnglish = "Great, you will find both very fresh here!",
                sadHintEnglish = "Tell Sara which grocery items you need."
            ),
            CafeRespondPrompt(
                id = "sm_r2",
                speaker = Speaker.SARA,
                promptGerman = "Möchten Sie mit Karte oder bar zahlen?",
                promptEnglish = "Would you like to pay by card or cash?",
                targetSpeakGerman = "Mit Karte, bitte.",
                options = listOf("Das Auto ist blau.", "Mit Karte, bitte.", "Gute Nacht!"),
                correctIndex = 1,
                happyReplyGerman = "Alles klar, halten Sie die Karte bitte hier dran.",
                happyReplyEnglish = "All right, please tap your card here.",
                sadHintEnglish = "Choose how to pay politely: 'Mit Karte, bitte.'"
            ),
            CafeRespondPrompt(
                id = "sm_r3",
                speaker = Speaker.SARA,
                promptGerman = "Brauchen Sie noch eine Tüte?",
                promptEnglish = "Do you also need a bag?",
                targetSpeakGerman = "Ja, eine Tüte bitte.",
                options = listOf("Nein, der Tisch ist frei.", "Wo ist das Gleis?", "Ja, eine Tüte bitte."),
                correctIndex = 2,
                happyReplyGerman = "Hier bitte, das macht zwanzig Cent extra.",
                happyReplyEnglish = "Here you go, that is twenty cents extra.",
                sadHintEnglish = "Answer politely for the bag: 'Ja, eine Tüte bitte.'"
            )
        ),
        testQuestions = listOf(
            CafeTestQuestion(
                id = "sm_t1",
                kind = CafeTestKind.VOCAB,
                promptEnglish = "Look at the highlighted item. What is it in German (with article)?",
                highlightObjectId = "brot",
                options = listOf("das Brot", "die Milch", "die Kasse"),
                correctIndex = 0,
                explanationEnglish = "'das Brot' means bread (neuter noun)."
            ),
            CafeTestQuestion(
                id = "sm_t2",
                kind = CafeTestKind.LISTEN,
                promptEnglish = "Listen to Sara. What do you need to pay?",
                audioGerman = "Bitte zahlen Sie an der Kasse mit Karte.",
                highlightObjectId = "kasse",
                options = listOf("Go home first", "Pay by card at the register", "Buy a train ticket"),
                correctIndex = 1,
                explanationEnglish = "'an der Kasse mit Karte zahlen' means pay by card at the register."
            ),
            CafeTestQuestion(
                id = "sm_t3",
                kind = CafeTestKind.SITUATION,
                promptEnglish = "You have too many groceries in your hands. What do you ask for?",
                highlightObjectId = "tuete",
                options = listOf("Den Stuhl, bitte.", "Den Reifen, bitte.", "Eine Tüte, bitte."),
                correctIndex = 2,
                explanationEnglish = "Say 'Eine Tüte, bitte.' to ask for a shopping bag."
            ),
            CafeTestQuestion(
                id = "sm_t4",
                kind = CafeTestKind.SPEAK,
                promptEnglish = "Say out loud to pay by card (or skip with no penalty):",
                audioGerman = "Mit Karte, bitte.",
                highlightObjectId = "kasse",
                targetSpeakGerman = "Mit Karte, bitte.",
                explanationEnglish = "'Mit Karte, bitte.' is polite and very useful in German stores."
            )
        )
    )

    val clinic: Scene3dSpec = Scene3dSpec(
        id = "clinic",
        titleGerman = "Beim Arzt",
        titleEnglish = "Explore 8 clinic words, describe symptoms to Herr Weber, and get your prescription.",
        boardTitle = "BEIM ARZT",
        levelTag = "A2–B1",
        primarySpeaker = Speaker.HERR_WEBER,
        secondarySpeaker = Speaker.ALI,
        objects = listOf(
            CafeObjectItem("liege", "Liege", WordGender.DIE, "exam bed", "Bitte legen Sie sich auf die Liege.", "Please lie down on the exam bed.", "🛏️"),
            CafeObjectItem("arztkoffer", "Arztkoffer", WordGender.DER, "medical bag", "Der Arztkoffer ist weiß.", "The medical bag is white.", "🧰"),
            CafeObjectItem("medizin", "Medizin", WordGender.DIE, "medicine", "Nehmen Sie die Medizin zweimal täglich.", "Take the medicine twice a day.", "💊"),
            CafeObjectItem("rezept", "Rezept", WordGender.DAS, "prescription", "Hier ist Ihr Rezept für die Apotheke.", "Here is your prescription for the pharmacy.", "📄"),
            CafeObjectItem("thermometer", "Thermometer", WordGender.DAS, "thermometer", "Ich messe Fieber mit dem Thermometer.", "I check the fever with the thermometer.", "🌡️"),
            CafeObjectItem("stethoskop", "Stethoskop", WordGender.DAS, "stethoscope", "Der Arzt benutzt ein Stethoskop.", "The doctor uses a stethoscope.", "🩺"),
            CafeObjectItem("stuhl", "Stuhl", WordGender.DER, "chair", "Bitte setzen Sie sich auf den Stuhl.", "Please sit down on the chair.", "💺"),
            CafeObjectItem("uhr", "Uhr", WordGender.DIE, "clock", "Der Termin ist um zehn Uhr.", "The appointment is at ten o'clock.", "🕙")
        ),
        dialogueLines = listOf(
            DialogueLine(Speaker.HERR_WEBER, "Guten Tag, Herr Ali. Was fehlt Ihnen heute?", "Good day, Mr. Ali. What is bothering you today?"),
            DialogueLine(Speaker.ALI, "Ich habe seit gestern Fieber und Halsschmerzen.", "I have had a fever and sore throat since yesterday."),
            DialogueLine(Speaker.HERR_WEBER, "Verstehe. Setzen Sie sich bitte kurz auf die Liege.", "I see. Please sit on the exam bed for a moment."),
            DialogueLine(Speaker.HERR_WEBER, "Ich gebe Ihnen ein Rezept für die Medizin.", "I will give you a prescription for the medicine."),
            DialogueLine(Speaker.ALI, "Vielen Dank, Herr Doktor! Wie oft nehme ich sie?", "Thank you, doctor! How often do I take it?")
        ),
        respondPrompts = listOf(
            CafeRespondPrompt(
                id = "cl_r1",
                speaker = Speaker.HERR_WEBER,
                promptGerman = "Guten Tag! Wo tut es Ihnen weh?",
                promptEnglish = "Good day! Where does it hurt?",
                targetSpeakGerman = "Ich habe Kopfschmerzen.",
                options = listOf("Ich habe Kopfschmerzen.", "Einen Kaffee, bitte.", "Wo ist das Gleis?"),
                correctIndex = 0,
                happyReplyGerman = "Danke, ich untersuche das sofort mit dem Thermometer.",
                happyReplyEnglish = "Thank you, I will check it right away with the thermometer.",
                sadHintEnglish = "Tell the doctor what hurts: 'Ich habe Kopfschmerzen.'"
            ),
            CafeRespondPrompt(
                id = "cl_r2",
                speaker = Speaker.HERR_WEBER,
                promptGerman = "Haben Sie schon Fieber gemessen?",
                promptEnglish = "Have you already checked your temperature?",
                targetSpeakGerman = "Ja, ich habe Fieber.",
                options = listOf("Der Apfel ist rot.", "Ja, ich habe Fieber.", "Die Rechnung, bitte."),
                correctIndex = 1,
                happyReplyGerman = "Gut zu wissen. Trinken Sie viel Wasser und ruhen Sie sich aus.",
                happyReplyEnglish = "Good to know. Drink lots of water and get some rest.",
                sadHintEnglish = "Answer honestly about your fever."
            ),
            CafeRespondPrompt(
                id = "cl_r3",
                speaker = Speaker.HERR_WEBER,
                promptGerman = "Hier ist Ihr Rezept für die Apotheke.",
                promptEnglish = "Here is your prescription for the pharmacy.",
                targetSpeakGerman = "Vielen Dank, Herr Doktor.",
                options = listOf("Ich nehme einen Kuchen.", "Ist der Zug pünktlich?", "Vielen Dank, Herr Doktor."),
                correctIndex = 2,
                happyReplyGerman = "Gute Besserung! Bis zum nächsten Termin.",
                happyReplyEnglish = "Get well soon! See you at the next appointment.",
                sadHintEnglish = "Thank the doctor politely: 'Vielen Dank, Herr Doktor.'"
            )
        ),
        testQuestions = listOf(
            CafeTestQuestion(
                id = "cl_t1",
                kind = CafeTestKind.VOCAB,
                promptEnglish = "Look at the highlighted item. What do you take to the pharmacy?",
                highlightObjectId = "rezept",
                options = listOf("das Rezept", "der Stuhl", "die Uhr"),
                correctIndex = 0,
                explanationEnglish = "'das Rezept' means prescription (neuter noun)."
            ),
            CafeTestQuestion(
                id = "cl_t2",
                kind = CafeTestKind.LISTEN,
                promptEnglish = "Listen carefully. What did the doctor say?",
                audioGerman = "Nehmen Sie die Medizin zweimal täglich.",
                highlightObjectId = "medizin",
                options = listOf("Lie on the bed now", "Take the medicine twice a day", "Wait outside for one hour"),
                correctIndex = 1,
                explanationEnglish = "'zweimal täglich' means twice a day."
            ),
            CafeTestQuestion(
                id = "cl_t3",
                kind = CafeTestKind.SITUATION,
                promptEnglish = "The doctor asks what is wrong. What is the best answer?",
                highlightObjectId = "thermometer",
                options = listOf("Ich möchte Brot kaufen.", "Mein Auto ist kaputt.", "Ich habe Fieber."),
                correctIndex = 2,
                explanationEnglish = "'Ich habe Fieber.' tells the doctor you have a fever."
            ),
            CafeTestQuestion(
                id = "cl_t4",
                kind = CafeTestKind.SPEAK,
                promptEnglish = "Say out loud to describe your symptom (or skip with no penalty):",
                audioGerman = "Ich habe Kopfschmerzen.",
                highlightObjectId = "liege",
                targetSpeakGerman = "Ich habe Kopfschmerzen.",
                explanationEnglish = "'Ich habe Kopfschmerzen.' means 'I have a headache.'"
            )
        )
    )

    val station: Scene3dSpec = Scene3dSpec(
        id = "station",
        titleGerman = "Am Bahnhof",
        titleEnglish = "Tap 8 station items, buy a ticket, check the platform, and catch your train.",
        boardTitle = "AM BAHNHOF",
        levelTag = "A2–B1",
        primarySpeaker = Speaker.SARA,
        secondarySpeaker = Speaker.ALI,
        objects = listOf(
            CafeObjectItem("automat", "Automat", WordGender.DER, "ticket machine", "Ich kaufe das Ticket am Automat.", "I buy the ticket at the machine.", "🏧"),
            CafeObjectItem("tafel", "Tafel", WordGender.DIE, "departure board", "Schau auf die Tafel für die Abfahrt!", "Look at the board for the departure!", "📺"),
            CafeObjectItem("bank", "Bank", WordGender.DIE, "bench", "Wir warten auf der Bank.", "We are waiting on the bench.", "🪑"),
            CafeObjectItem("koffer", "Koffer", WordGender.DER, "suitcase", "Mein Koffer ist sehr schwer.", "My suitcase is very heavy.", "🧳"),
            CafeObjectItem("gleis", "Gleis", WordGender.DAS, "platform / track", "Der Zug fährt auf Gleis vier ab.", "The train leaves from platform four.", "🚉"),
            CafeObjectItem("uhr", "Uhr", WordGender.DIE, "clock", "Die Uhr zeigt zwölf Uhr.", "The clock shows twelve o'clock.", "🕛"),
            CafeObjectItem("fahrkarte", "Fahrkarte", WordGender.DIE, "train ticket", "Eine Fahrkarte nach Hamburg, bitte.", "One ticket to Hamburg, please.", "🎫"),
            CafeObjectItem("rucksack", "Rucksack", WordGender.DER, "backpack", "Mein Rucksack steht auf der Bank.", "My backpack is on the bench.", "🎒")
        ),
        dialogueLines = listOf(
            DialogueLine(Speaker.ALI, "Entschuldigung! Wo finde ich den Zug nach Hamburg?", "Excuse me! Where do I find the train to Hamburg?"),
            DialogueLine(Speaker.SARA, "Schau oben auf die Tafel. Er fährt auf Gleis vier ab.", "Look up at the board. It leaves from platform four."),
            DialogueLine(Speaker.ALI, "Danke! Kann ich hier am Automat eine Fahrkarte kaufen?", "Thanks! Can I buy a ticket here at the machine?"),
            DialogueLine(Speaker.SARA, "Ja, genau. Der Zug kommt in zehn Minuten.", "Yes, exactly. The train arrives in ten minutes."),
            DialogueLine(Speaker.ALI, "Super, ich nehme meinen Koffer und meinen Rucksack!", "Great, I will grab my suitcase and my backpack!")
        ),
        respondPrompts = listOf(
            CafeRespondPrompt(
                id = "st_r1",
                speaker = Speaker.SARA,
                promptGerman = "Wohin möchten Sie fahren?",
                promptEnglish = "Where would you like to travel?",
                targetSpeakGerman = "Nach Hamburg, bitte.",
                options = listOf("Nach Hamburg, bitte.", "Ein Stück Kuchen.", "Mit Karte, bitte."),
                correctIndex = 0,
                happyReplyGerman = "Alles klar! Der nächste Zug fährt von Gleis vier.",
                happyReplyEnglish = "All right! The next train leaves from platform four.",
                sadHintEnglish = "Tell Sara your destination: 'Nach Hamburg, bitte.'"
            ),
            CafeRespondPrompt(
                id = "st_r2",
                speaker = Speaker.SARA,
                promptGerman = "Haben Sie schon eine Fahrkarte?",
                promptEnglish = "Do you already have a train ticket?",
                targetSpeakGerman = "Nein, ich kaufe sie am Automat.",
                options = listOf("Das Brot ist frisch.", "Nein, ich kaufe sie am Automat.", "Ich habe Fieber."),
                correctIndex = 1,
                happyReplyGerman = "Perfekt, der blaue Automat ist direkt dort drüben.",
                happyReplyEnglish = "Perfect, the blue machine is right over there.",
                sadHintEnglish = "Say you will buy a ticket at the machine."
            ),
            CafeRespondPrompt(
                id = "st_r3",
                speaker = Speaker.SARA,
                promptGerman = "Vergessen Sie Ihr Gepäck nicht!",
                promptEnglish = "Don't forget your luggage!",
                targetSpeakGerman = "Danke, ich habe meinen Koffer.",
                options = listOf("Die Medizin, bitte.", "Der Kaffee ist heiß.", "Danke, ich habe meinen Koffer."),
                correctIndex = 2,
                happyReplyGerman = "Gute Reise und viel Spaß!",
                happyReplyEnglish = "Have a good trip and have fun!",
                sadHintEnglish = "Say thanks and mention your suitcase ('mein Koffer')."
            )
        ),
        testQuestions = listOf(
            CafeTestQuestion(
                id = "st_t1",
                kind = CafeTestKind.VOCAB,
                promptEnglish = "Look at the highlighted item. What is this in German (with article)?",
                highlightObjectId = "fahrkarte",
                options = listOf("die Fahrkarte", "der Koffer", "die Bank"),
                correctIndex = 0,
                explanationEnglish = "'die Fahrkarte' means train ticket (feminine noun)."
            ),
            CafeTestQuestion(
                id = "st_t2",
                kind = CafeTestKind.LISTEN,
                promptEnglish = "Listen to Sara. Which platform does the train leave from?",
                audioGerman = "Der Zug nach Hamburg fährt auf Gleis vier ab.",
                highlightObjectId = "gleis",
                options = listOf("Platform 2", "Platform 4", "Platform 8"),
                correctIndex = 1,
                explanationEnglish = "'auf Gleis vier' means on platform four."
            ),
            CafeTestQuestion(
                id = "st_t3",
                kind = CafeTestKind.SITUATION,
                promptEnglish = "You want to know if your train is on time. What do you look at?",
                highlightObjectId = "tafel",
                options = listOf("den Rucksack", "die Bank", "die Tafel"),
                correctIndex = 2,
                explanationEnglish = "'die Tafel' is the departure board."
            ),
            CafeTestQuestion(
                id = "st_t4",
                kind = CafeTestKind.SPEAK,
                promptEnglish = "Say out loud to ask for your ticket (or skip with no penalty):",
                audioGerman = "Eine Fahrkarte nach Hamburg, bitte.",
                highlightObjectId = "automat",
                targetSpeakGerman = "Eine Fahrkarte nach Hamburg, bitte.",
                explanationEnglish = "'Eine Fahrkarte nach Hamburg, bitte.' buys a ticket to Hamburg."
            )
        )
    )

    val workshop: Scene3dSpec = Scene3dSpec(
        id = "workshop",
        titleGerman = "In der Autowerkstatt",
        titleEnglish = "Explore 8 car workshop items with Omar & Ali, report a problem, and book pickup.",
        boardTitle = "AUTOWERKSTATT",
        levelTag = "B1–B2",
        primarySpeaker = Speaker.OMAR,
        secondarySpeaker = Speaker.ALI,
        objects = listOf(
            CafeObjectItem("auto", "Auto", WordGender.DAS, "car", "Mein Auto startet heute nicht.", "My car won't start today.", "🚗"),
            CafeObjectItem("reifen", "Reifen", WordGender.DER, "tire", "Der linke Reifen hat wenig Luft.", "The left tire has low air.", "🛞"),
            CafeObjectItem("werkzeug", "Werkzeug", WordGender.DAS, "toolbox / tools", "Das Werkzeug liegt auf der Bank.", "The toolbox is on the bench.", "🧰"),
            CafeObjectItem("oel", "Öl", WordGender.DAS, "motor oil", "Wir müssen das Öl wechseln.", "We need to change the oil.", "🛢️"),
            CafeObjectItem("schluessel", "Schlüssel", WordGender.DER, "wrench / key", "Gib mir bitte den Schlüssel.", "Please pass me the wrench.", "🔧"),
            CafeObjectItem("lampe", "Lampe", WordGender.DIE, "work lamp", "Die Lampe macht das Licht hell.", "The lamp makes the light bright.", "💡"),
            CafeObjectItem("batterie", "Batterie", WordGender.DIE, "car battery", "Die Batterie ist fast leer.", "The battery is almost empty.", "🔋"),
            CafeObjectItem("checkliste", "Checkliste", WordGender.DIE, "checklist", "Ich prüfe alles mit der Checkliste.", "I check everything with the checklist.", "📋")
        ),
        dialogueLines = listOf(
            DialogueLine(Speaker.OMAR, "Hallo Ali! Was ist das Problem mit deinem Auto?", "Hello Ali! What is the problem with your car?"),
            DialogueLine(Speaker.ALI, "Es macht ein lautes Geräusch und der Reifen verliert Luft.", "It makes a loud noise and the tire is losing air."),
            DialogueLine(Speaker.OMAR, "Kein Problem. Ich hole mein Werkzeug und prüfe auch das Öl.", "No problem. I will grab my tools and also check the oil."),
            DialogueLine(Speaker.OMAR, "Oh, die Batterie ist schwach. Wir tragen das auf die Checkliste ein.", "Oh, the battery is weak. We will note that on the checklist."),
            DialogueLine(Speaker.ALI, "Super, wann kann ich das Auto abholen?", "Great, when can I pick up the car?")
        ),
        respondPrompts = listOf(
            CafeRespondPrompt(
                id = "ws_r1",
                speaker = Speaker.OMAR,
                promptGerman = "Was funktioniert am Auto nicht?",
                promptEnglish = "What is not working on the car?",
                targetSpeakGerman = "Die Batterie ist leer.",
                options = listOf("Die Batterie ist leer.", "Ich brauche Brot.", "Wo ist Gleis vier?"),
                correctIndex = 0,
                happyReplyGerman = "Verstanden! Ich teste die Batterie sofort.",
                happyReplyEnglish = "Understood! I will test the battery right away.",
                sadHintEnglish = "Tell Omar what is wrong with the car."
            ),
            CafeRespondPrompt(
                id = "ws_r2",
                speaker = Speaker.OMAR,
                promptGerman = "Sollen wir auch das Öl wechseln?",
                promptEnglish = "Should we also change the oil?",
                targetSpeakGerman = "Ja, bitte wechseln Sie das Öl.",
                options = listOf("Nein, ich trinke Kaffee.", "Ja, bitte wechseln Sie das Öl.", "Ich habe Kopfschmerzen."),
                correctIndex = 1,
                happyReplyGerman = "Alles klar, ich schreibe es auf die Checkliste.",
                happyReplyEnglish = "All right, I will put it on the checklist.",
                sadHintEnglish = "Confirm politely that Omar should change the oil."
            ),
            CafeRespondPrompt(
                id = "ws_r3",
                speaker = Speaker.OMAR,
                promptGerman = "Passt morgen um sechzehn Uhr für die Abholung?",
                promptEnglish = "Does tomorrow at 4 PM work for pickup?",
                targetSpeakGerman = "Ja, das passt perfekt!",
                options = listOf("Die Speisekarte, bitte.", "Mein Koffer ist rot.", "Ja, das passt perfekt!"),
                correctIndex = 2,
                happyReplyGerman = "Super! Bis morgen um sechzehn Uhr.",
                happyReplyEnglish = "Awesome! See you tomorrow at 4 PM.",
                sadHintEnglish = "Confirm the pickup time politely."
            )
        ),
        testQuestions = listOf(
            CafeTestQuestion(
                id = "ws_t1",
                kind = CafeTestKind.VOCAB,
                promptEnglish = "Look at the highlighted item. What is it in German (with article)?",
                highlightObjectId = "reifen",
                options = listOf("der Reifen", "das Öl", "die Lampe"),
                correctIndex = 0,
                explanationEnglish = "'der Reifen' means tire (masculine noun)."
            ),
            CafeTestQuestion(
                id = "ws_t2",
                kind = CafeTestKind.LISTEN,
                promptEnglish = "Listen to Omar. What needs to be changed?",
                audioGerman = "Wir müssen heute das Öl wechseln.",
                highlightObjectId = "oel",
                options = listOf("The train ticket", "The motor oil", "The menu"),
                correctIndex = 1,
                explanationEnglish = "'das Öl wechseln' means to change the oil."
            ),
            CafeTestQuestion(
                id = "ws_t3",
                kind = CafeTestKind.SITUATION,
                promptEnglish = "Your car will not start at all. What is likely empty?",
                highlightObjectId = "batterie",
                options = listOf("die Checkliste", "der Korb", "die Batterie"),
                correctIndex = 2,
                explanationEnglish = "'die Batterie' is the car battery."
            ),
            CafeTestQuestion(
                id = "ws_t4",
                kind = CafeTestKind.SPEAK,
                promptEnglish = "Say out loud when picking up your car (or skip with no penalty):",
                audioGerman = "Wann kann ich das Auto abholen?",
                highlightObjectId = "auto",
                targetSpeakGerman = "Wann kann ich das Auto abholen?",
                explanationEnglish = "'Wann kann ich das Auto abholen?' means 'When can I pick up the car?'"
            )
        )
    )

    val allScenes: List<Scene3dSpec> = listOf(cafe, supermarket, clinic, station, workshop)

    fun sceneFor(sceneId: String): Scene3dSpec = allScenes.firstOrNull { it.id == sceneId } ?: cafe
}
