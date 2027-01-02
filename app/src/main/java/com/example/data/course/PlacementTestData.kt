package com.example.data.course

data class PlacementQuestion(
    val id: String,
    val levelTag: String,
    val prompt: String,
    val germanSnippet: String,
    val options: List<String>,
    val correctIndex: Int
)

data class PlacementResult(
    val correctCount: Int,
    val totalCount: Int,
    val scorePercent: Int,
    val recommendedLevel: String,
    val summary: String
)

object PlacementTestData {
    val questions: List<PlacementQuestion> = listOf(
        PlacementQuestion(
            id = "pl_1",
            levelTag = "A1",
            prompt = "What does this greeting mean?",
            germanSnippet = "Guten Morgen! Wie geht es dir?",
            options = listOf(
                "Good morning! How are you?",
                "Good night! Where do you live?",
                "Thank you! See you tomorrow."
            ),
            correctIndex = 0
        ),
        PlacementQuestion(
            id = "pl_2",
            levelTag = "A1",
            prompt = "Pick the right number for 'sieben'.",
            germanSnippet = "Ich habe sieben Bücher.",
            options = listOf("5", "7", "10"),
            correctIndex = 1
        ),
        PlacementQuestion(
            id = "pl_3",
            levelTag = "A1–A2",
            prompt = "Choose the best word to complete the sentence:",
            germanSnippet = "Ich möchte bitte ___ Kaffee trinken.",
            options = listOf("ein", "einen", "eine"),
            correctIndex = 1
        ),
        PlacementQuestion(
            id = "pl_4",
            levelTag = "A2",
            prompt = "The key is NOT moving. Pick the right phrase:",
            germanSnippet = "Der Schlüssel liegt auf ___ Tisch.",
            options = listOf("den", "dem", "der"),
            correctIndex = 1
        ),
        PlacementQuestion(
            id = "pl_5",
            levelTag = "A2–B1",
            prompt = "Choose the correct past tense (Perfekt):",
            germanSnippet = "Gestern ___ ich mit dem Zug nach Berlin gefahren.",
            options = listOf("habe", "bin", "hatte"),
            correctIndex = 1
        ),
        PlacementQuestion(
            id = "pl_6",
            levelTag = "B1",
            prompt = "Where does the verb go after 'weil'?",
            germanSnippet = "Ich lerne Deutsch, weil ich in Deutschland arbeiten ___.",
            options = listOf(
                "möchte (at the end)",
                "möchte ich (second place)",
                "will nicht hier"
            ),
            correctIndex = 0
        )
    )

    fun evaluate(answers: Map<String, Int>): PlacementResult {
        val total = questions.size
        val correct = questions.count { q -> answers[q.id] == q.correctIndex }
        val percent = ((correct * 100f) / total.coerceAtLeast(1)).toInt()
        val (level, summary) = when {
            correct <= 2 -> "A1" to "Start at A1! Short, slow beginner lessons will help you build a rock-solid foundation."
            correct <= 4 -> "A2" to "Great start! You already know basic German, so A2 is the best launch point for you."
            else -> "B1" to "Impressive! You handle core grammar well — B1 is ready to stretch your fluency."
        }
        return PlacementResult(
            correctCount = correct,
            totalCount = total,
            scorePercent = percent,
            recommendedLevel = level,
            summary = summary
        )
    }
}
