package com.example.data.course

data class CafeObjectItem(
    val id: String,
    val german: String,
    val gender: WordGender,
    val english: String,
    val exampleGerman: String,
    val exampleEnglish: String,
    val emojiFallback: String
) {
    val withArticle: String
        get() = if (gender == WordGender.NONE) german else "${gender.article} $german"
}

data class CafeRespondPrompt(
    val id: String,
    val speaker: Speaker,
    val promptGerman: String,
    val promptEnglish: String,
    val targetSpeakGerman: String,
    val options: List<String>,
    val correctIndex: Int,
    val happyReplyGerman: String,
    val happyReplyEnglish: String,
    val sadHintEnglish: String
)

enum class CafeTestKind {
    VOCAB,
    LISTEN,
    SITUATION,
    SPEAK
}

data class CafeTestQuestion(
    val id: String,
    val kind: CafeTestKind,
    val promptEnglish: String,
    val audioGerman: String? = null,
    val highlightObjectId: String? = null,
    val targetSpeakGerman: String? = null,
    val options: List<String> = emptyList(),
    val correctIndex: Int = 0,
    val explanationEnglish: String
)

object Cafe3dLessonData {
    val objects: List<CafeObjectItem> = listOf(
        CafeObjectItem(
            id = "kaffee",
            german = "Kaffee",
            gender = WordGender.DER,
            english = "coffee",
            exampleGerman = "Ich möchte einen Kaffee, bitte.",
            exampleEnglish = "I would like a coffee, please.",
            emojiFallback = "☕"
        ),
        CafeObjectItem(
            id = "tasse",
            german = "Tasse",
            gender = WordGender.DIE,
            english = "cup",
            exampleGerman = "Die Tasse ist noch warm.",
            exampleEnglish = "The cup is still warm.",
            emojiFallback = "🍵"
        ),
        CafeObjectItem(
            id = "kuchen",
            german = "Kuchen",
            gender = WordGender.DER,
            english = "cake",
            exampleGerman = "Der Kuchen schmeckt sehr gut!",
            exampleEnglish = "The cake tastes very good!",
            emojiFallback = "🍰"
        ),
        CafeObjectItem(
            id = "speisekarte",
            german = "Speisekarte",
            gender = WordGender.DIE,
            english = "menu",
            exampleGerman = "Kann ich die Speisekarte haben?",
            exampleEnglish = "Can I have the menu?",
            emojiFallback = "📋"
        ),
        CafeObjectItem(
            id = "tisch",
            german = "Tisch",
            gender = WordGender.DER,
            english = "table",
            exampleGerman = "Der Tisch am Fenster ist frei.",
            exampleEnglish = "The table by the window is free.",
            emojiFallback = "🪑"
        ),
        CafeObjectItem(
            id = "stuhl",
            german = "Stuhl",
            gender = WordGender.DER,
            english = "chair",
            exampleGerman = "Ist dieser Stuhl noch frei?",
            exampleEnglish = "Is this chair still free?",
            emojiFallback = "💺"
        ),
        CafeObjectItem(
            id = "wasser",
            german = "Wasser",
            gender = WordGender.DAS,
            english = "water",
            exampleGerman = "Ein Glas Wasser, bitte.",
            exampleEnglish = "A glass of water, please.",
            emojiFallback = "💧"
        ),
        CafeObjectItem(
            id = "rechnung",
            german = "Rechnung",
            gender = WordGender.DIE,
            english = "bill / check",
            exampleGerman = "Die Rechnung, bitte!",
            exampleEnglish = "The bill, please!",
            emojiFallback = "🧾"
        )
    )

    val dialogueLines: List<DialogueLine> = listOf(
        DialogueLine(
            speaker = Speaker.SARA,
            german = "Hallo! Willkommen im Café Danial. Was möchten Sie bestellen?",
            romanUrdu = "Hello! Welcome to Café Danial. What would you like to order?"
        ),
        DialogueLine(
            speaker = Speaker.ALI,
            german = "Guten Tag! Kann ich bitte die Speisekarte sehen?",
            romanUrdu = "Good day! Can I please see the menu?"
        ),
        DialogueLine(
            speaker = Speaker.SARA,
            german = "Natürlich, hier ist die Speisekarte. Wir haben heute frischen Kuchen!",
            romanUrdu = "Of course, here is the menu. We have fresh cake today!"
        ),
        DialogueLine(
            speaker = Speaker.ALI,
            german = "Super! Ich nehme einen Kaffee, ein Stück Kuchen und ein Glas Wasser.",
            romanUrdu = "Great! I will take a coffee, a piece of cake, and a glass of water."
        ),
        DialogueLine(
            speaker = Speaker.SARA,
            german = "Sehr gerne! Ich bringe alles sofort an Ihren Tisch.",
            romanUrdu = "Gladly! I will bring everything to your table right away."
        )
    )

    val respondPrompts: List<CafeRespondPrompt> = listOf(
        CafeRespondPrompt(
            id = "r1",
            speaker = Speaker.SARA,
            promptGerman = "Guten Tag! Was möchten Sie trinken?",
            promptEnglish = "Good day! What would you like to drink?",
            targetSpeakGerman = "Einen Kaffee, bitte.",
            options = listOf(
                "Einen Kaffee, bitte.",
                "Der Stuhl ist groß.",
                "Auf Wiedersehen!"
            ),
            correctIndex = 0,
            happyReplyGerman = "Sehr gerne! Ein Kaffee kommt sofort.",
            happyReplyEnglish = "With pleasure! One coffee coming right up.",
            sadHintEnglish = "Sara is asking what you want to drink. Try ordering a coffee politely."
        ),
        CafeRespondPrompt(
            id = "r2",
            speaker = Speaker.SARA,
            promptGerman = "Möchten Sie auch ein Stück Kuchen?",
            promptEnglish = "Would you also like a piece of cake?",
            targetSpeakGerman = "Ja, gerne ein Stück Kuchen.",
            options = listOf(
                "Nein, ich wohne in Berlin.",
                "Ja, gerne ein Stück Kuchen.",
                "Wo ist der Bahnhof?"
            ),
            correctIndex = 1,
            happyReplyGerman = "Gute Wahl! Unser Kuchen ist frisch.",
            happyReplyEnglish = "Great choice! Our cake is fresh.",
            sadHintEnglish = "Say yes politely to the cake: 'Ja, gerne ein Stück Kuchen.'"
        ),
        CafeRespondPrompt(
            id = "r3",
            speaker = Speaker.SARA,
            promptGerman = "Hat alles geschmeckt? Kann ich noch etwas bringen?",
            promptEnglish = "Did everything taste good? Can I bring anything else?",
            targetSpeakGerman = "Die Rechnung, bitte.",
            options = listOf(
                "Die Tasse ist blau.",
                "Ich bin müde.",
                "Die Rechnung, bitte."
            ),
            correctIndex = 2,
            happyReplyGerman = "Klar, ich bringe sofort die Rechnung. Vielen Dank!",
            happyReplyEnglish = "Sure, I'll bring the bill right away. Thank you!",
            sadHintEnglish = "To finish your café visit and pay, ask for the bill: 'Die Rechnung, bitte.'"
        )
    )

    val testQuestions: List<CafeTestQuestion> = listOf(
        CafeTestQuestion(
            id = "t1",
            kind = CafeTestKind.VOCAB,
            promptEnglish = "Look at the highlighted item. What is it in German (with article)?",
            highlightObjectId = "kuchen",
            options = listOf("der Kuchen", "die Speisekarte", "das Wasser"),
            correctIndex = 0,
            explanationEnglish = "'der Kuchen' means cake (masculine noun)."
        ),
        CafeTestQuestion(
            id = "t2",
            kind = CafeTestKind.LISTEN,
            promptEnglish = "Listen to Sara. What did the customer ask for?",
            audioGerman = "Ein Glas Wasser und einen Kaffee, bitte.",
            highlightObjectId = "wasser",
            options = listOf(
                "A table and a chair",
                "A glass of water and a coffee",
                "The menu and the bill"
            ),
            correctIndex = 1,
            explanationEnglish = "'Ein Glas Wasser und einen Kaffee' means a glass of water and a coffee."
        ),
        CafeTestQuestion(
            id = "t3",
            kind = CafeTestKind.SITUATION,
            promptEnglish = "You are ready to pay and leave the café. What do you say?",
            highlightObjectId = "rechnung",
            options = listOf(
                "Die Speisekarte, bitte.",
                "Ist der Stuhl frei?",
                "Die Rechnung, bitte."
            ),
            correctIndex = 2,
            explanationEnglish = "Use 'Die Rechnung, bitte.' when asking for the bill."
        ),
        CafeTestQuestion(
            id = "t4",
            kind = CafeTestKind.SPEAK,
            promptEnglish = "Say out loud to order coffee (or skip with no penalty if your mic is busy):",
            audioGerman = "Einen Kaffee, bitte.",
            highlightObjectId = "kaffee",
            targetSpeakGerman = "Einen Kaffee, bitte.",
            explanationEnglish = "'Einen Kaffee, bitte.' is the polite way to order a coffee."
        )
    )

    fun objectById(id: String): CafeObjectItem? = objects.firstOrNull { it.id == id }
}
