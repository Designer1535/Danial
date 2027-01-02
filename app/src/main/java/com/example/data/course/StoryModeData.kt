package com.example.data.course

import java.util.Locale

data class StoryChoice(
    val id: String,
    val german: String,
    val english: String,
    val keywords: List<String>,
    val nextNodeId: String,
    val xpReward: Int = 10
)

data class StoryNode(
    val id: String,
    val speaker: Speaker,
    val sceneBadge: String,
    val germanLine: String,
    val englishLine: String,
    val narrationNote: String,
    val choices: List<StoryChoice> = emptyList(),
    val isEnding: Boolean = false
)

data class StoryAdventure(
    val id: String,
    val title: String,
    val subtitle: String,
    val levelTag: String,
    val coverSpeaker: Speaker,
    val startNodeId: String,
    val nodes: Map<String, StoryNode>
)

object StoryModeData {

    val adventures: List<StoryAdventure> = listOf(
        StoryAdventure(
            id = "cafe_bruno",
            title = "Morning in the Café",
            subtitle = "Order breakfast with Lena and react to Bruno the bear!",
            levelTag = "A1–A2",
            coverSpeaker = Speaker.BRUNO,
            startNodeId = "c1",
            nodes = mapOf(
                "c1" to StoryNode(
                    id = "c1",
                    speaker = Speaker.LENA,
                    sceneBadge = "Scene 1 • Café Counter",
                    germanLine = "Guten Morgen! Willkommen im Café. Möchtest du Kaffee oder Tee trinken?",
                    englishLine = "Good morning! Welcome to the café. Would you like to drink coffee or tea?",
                    narrationNote = "Speak your order politely using 'Ich möchte bitte...'",
                    choices = listOf(
                        StoryChoice(
                            id = "c1_kaffee",
                            german = "Ich möchte bitte einen Kaffee.",
                            english = "I would like a coffee, please.",
                            keywords = listOf("kaffee", "cappuccino", "espresso", "coffee"),
                            nextNodeId = "c2_kaffee"
                        ),
                        StoryChoice(
                            id = "c1_tee",
                            german = "Ich möchte bitte einen Tee.",
                            english = "I would like a tea, please.",
                            keywords = listOf("tee", "tea", "grün", "schwarz"),
                            nextNodeId = "c2_tee"
                        )
                    )
                ),
                "c2_kaffee" to StoryNode(
                    id = "c2_kaffee",
                    speaker = Speaker.BRUNO,
                    sceneBadge = "Scene 2 • Surprise Guest",
                    germanLine = "Brumm! Guten Morgen! Ich habe gerade das letzte Stück Käsekuchen gegessen. Tut mir leid!",
                    englishLine = "Grumble! Good morning! I just ate the last piece of cheesecake. I am sorry!",
                    narrationNote = "Bruno looks sheepish behind his round glasses. Reply nicely or ask for something else!",
                    choices = listOf(
                        StoryChoice(
                            id = "c2_ok",
                            german = "Kein Problem, Bruno! Guten Appetit!",
                            english = "No problem, Bruno! Enjoy your meal!",
                            keywords = listOf("problem", "appetit", "macht nichts", "egal", "okay", "gut"),
                            nextNodeId = "c3_happy"
                        ),
                        StoryChoice(
                            id = "c2_apfel",
                            german = "Hast du vielleicht einen Apfelkuchen?",
                            english = "Do you maybe have an apple cake?",
                            keywords = listOf("apfel", "kuchen", "croissant", "brötchen", "andere"),
                            nextNodeId = "c3_cake"
                        )
                    )
                ),
                "c2_tee" to StoryNode(
                    id = "c2_tee",
                    speaker = Speaker.LENA,
                    sceneBadge = "Scene 2 • Tea Time",
                    germanLine = "Ein heißer Tee kommt sofort! Möchtest du dazu ein Croissant oder lieber Kuchen?",
                    englishLine = "A hot tea is coming right away! Would you like a croissant or rather cake with it?",
                    narrationNote = "Choose what to eat with your tea.",
                    choices = listOf(
                        StoryChoice(
                            id = "c2_croissant",
                            german = "Ein Croissant, bitte!",
                            english = "A croissant, please!",
                            keywords = listOf("croissant", "brötchen", "brot"),
                            nextNodeId = "c3_cake"
                        ),
                        StoryChoice(
                            id = "c2_kuchen",
                            german = "Lieber ein Stück Kuchen, danke!",
                            english = "Rather a piece of cake, thanks!",
                            keywords = listOf("kuchen", "torte", "käse", "apfel"),
                            nextNodeId = "c3_happy"
                        )
                    )
                ),
                "c3_happy" to StoryNode(
                    id = "c3_happy",
                    speaker = Speaker.BRUNO,
                    sceneBadge = "Scene 3 • Good Mood",
                    germanLine = "Danke! Du bist sehr freundlich. Ich zahle heute deinen Kaffee. Schönen Tag noch!",
                    englishLine = "Thank you! You are very kind. I will pay for your drink today. Have a nice day!",
                    narrationNote = "Say thank you and goodbye to end the story!",
                    choices = listOf(
                        StoryChoice(
                            id = "c3_danke",
                            german = "Vielen Dank! Tschüss und bis bald!",
                            english = "Many thanks! Bye and see you soon!",
                            keywords = listOf("danke", "vielen", "tschüss", "tschuess", "bald", "wiedersehen"),
                            nextNodeId = "c_end"
                        )
                    )
                ),
                "c3_cake" to StoryNode(
                    id = "c3_cake",
                    speaker = Speaker.LENA,
                    sceneBadge = "Scene 3 • Fresh From the Oven",
                    germanLine = "Ja, der Apfelkuchen ist noch warm! Zusammen macht das fünf Euro, bitte.",
                    englishLine = "Yes, the apple cake is still warm! Together that is five euros, please.",
                    narrationNote = "Reply politely to pay and finish.",
                    choices = listOf(
                        StoryChoice(
                            id = "c3_pay",
                            german = "Hier bitte, stimmt so! Danke schön!",
                            english = "Here you go, keep the change! Thank you very much!",
                            keywords = listOf("hier", "bitte", "stimmt", "danke", "karte", "bar"),
                            nextNodeId = "c_end"
                        )
                    )
                ),
                "c_end" to StoryNode(
                    id = "c_end",
                    speaker = Speaker.SARA,
                    sceneBadge = "Story Complete!",
                    germanLine = "Wunderbar gesprochen! Du hast im Café super auf Deutsch bestellt.",
                    englishLine = "Wonderfully spoken! You ordered great in German at the café.",
                    narrationNote = "You finished 'Morning in the Café'!",
                    isEnding = true
                )
            )
        ),
        StoryAdventure(
            id = "workshop_day",
            title = "First Day at the Workshop",
            subtitle = "Practice Ausbildung German with Omar in the garage.",
            levelTag = "A2",
            coverSpeaker = Speaker.OMAR,
            startNodeId = "w1",
            nodes = mapOf(
                "w1" to StoryNode(
                    id = "w1",
                    speaker = Speaker.OMAR,
                    sceneBadge = "Scene 1 • Morning Shift",
                    germanLine = "Hallo! Schön, dass du pünktlich bist. Wollen wir zuerst das Auto prüfen oder das Werkzeug sortieren?",
                    englishLine = "Hello! Nice that you are on time. Shall we check the car first or sort the tools?",
                    narrationNote = "Pick your first task by speaking!",
                    choices = listOf(
                        StoryChoice(
                            id = "w1_car",
                            german = "Lass uns zuerst das Auto prüfen.",
                            english = "Let's check the car first.",
                            keywords = listOf("auto", "prüfen", "pruefen", "wagen", "motor"),
                            nextNodeId = "w2_car"
                        ),
                        StoryChoice(
                            id = "w1_tools",
                            german = "Ich sortiere zuerst das Werkzeug.",
                            english = "I will sort the tools first.",
                            keywords = listOf("werkzeug", "sortieren", "hammer", "schlüssel"),
                            nextNodeId = "w2_tools"
                        )
                    )
                ),
                "w2_car" to StoryNode(
                    id = "w2_car",
                    speaker = Speaker.OMAR,
                    sceneBadge = "Scene 2 • Brake Check",
                    germanLine = "Gute Idee! Der Kunde sagt, die Bremsen machen Geräusche. Kannst du das Licht testen?",
                    englishLine = "Good idea! The customer says the brakes make noise. Can you test the lights?",
                    narrationNote = "Agree and ask a helpful follow-up question.",
                    choices = listOf(
                        StoryChoice(
                            id = "w2_yes",
                            german = "Ja klar, ich mache das sofort!",
                            english = "Yes sure, I will do that right away!",
                            keywords = listOf("ja", "klar", "sofort", "licht", "gerne", "machen"),
                            nextNodeId = "w3_end"
                        )
                    )
                ),
                "w2_tools" to StoryNode(
                    id = "w2_tools",
                    speaker = Speaker.ALI,
                    sceneBadge = "Scene 2 • Teamwork",
                    germanLine = "Super, ich helfe dir! Weißt du, wo der Schraubenschlüssel liegt?",
                    englishLine = "Great, I will help you! Do you know where the wrench is?",
                    narrationNote = "Answer Ali using a location word.",
                    choices = listOf(
                        StoryChoice(
                            id = "w2_table",
                            german = "Er liegt dort auf dem Tisch.",
                            english = "It is lying there on the table.",
                            keywords = listOf("tisch", "dort", "hier", "auf", "liegt", "schrank"),
                            nextNodeId = "w3_end"
                        )
                    )
                ),
                "w3_end" to StoryNode(
                    id = "w3_end",
                    speaker = Speaker.OMAR,
                    sceneBadge = "Story Complete!",
                    germanLine = "Starke Teamarbeit heute! Du lernst wirklich schnell. Bis morgen um acht Uhr!",
                    englishLine = "Strong teamwork today! You really learn fast. See you tomorrow at eight o'clock!",
                    narrationNote = "You finished 'First Day at the Workshop'!",
                    isEnding = true
                )
            )
        ),
        StoryAdventure(
            id = "interview_weber",
            title = "Job Interview with Herr Weber",
            subtitle = "Use polite 'Sie' and talk about your strengths.",
            levelTag = "B1",
            coverSpeaker = Speaker.HERR_WEBER,
            startNodeId = "i1",
            nodes = mapOf(
                "i1" to StoryNode(
                    id = "i1",
                    speaker = Speaker.HERR_WEBER,
                    sceneBadge = "Scene 1 • Meeting Room",
                    germanLine = "Guten Tag und willkommen. Bitte nehmen Sie Platz. Was sind Ihre größten Stärken?",
                    englishLine = "Good day and welcome. Please take a seat. What are your biggest strengths?",
                    narrationNote = "Answer politely in German using 'Ich bin...' or 'Ich arbeite...'",
                    choices = listOf(
                        StoryChoice(
                            id = "i1_team",
                            german = "Ich bin zuverlässig und arbeite gern im Team.",
                            english = "I am reliable and enjoy working in a team.",
                            keywords = listOf("team", "zuverlässig", "zuverlaessig", "pünktlich", "fleißig"),
                            nextNodeId = "i2_hours"
                        ),
                        StoryChoice(
                            id = "i1_fast",
                            german = "Ich lerne schnell und bleibe ruhig.",
                            english = "I learn fast and stay calm.",
                            keywords = listOf("schnell", "lerne", "ruhig", "erfahrung", "lösung"),
                            nextNodeId = "i2_hours"
                        )
                    )
                ),
                "i2_hours" to StoryNode(
                    id = "i2_hours",
                    speaker = Speaker.HERR_WEBER,
                    sceneBadge = "Scene 2 • Final Question",
                    germanLine = "Das klingt sehr überzeugend. Haben Sie noch eine Frage an uns?",
                    englishLine = "That sounds very convincing. Do you still have a question for us?",
                    narrationNote = "Ask about working hours or start date.",
                    choices = listOf(
                        StoryChoice(
                            id = "i2_q_hours",
                            german = "Ja, wie sind die Arbeitszeiten im Team?",
                            english = "Yes, what are the working hours in the team?",
                            keywords = listOf("arbeitszeiten", "stunden", "zeit", "wann", "anfangen", "gehalt"),
                            nextNodeId = "i3_end"
                        )
                    )
                ),
                "i3_end" to StoryNode(
                    id = "i3_end",
                    speaker = Speaker.HERR_WEBER,
                    sceneBadge = "Story Complete!",
                    germanLine = "Vielen Dank für das angenehme Gespräch! Wir melden uns diese Woche bei Ihnen.",
                    englishLine = "Thank you very much for the pleasant interview! We will contact you this week.",
                    narrationNote = "You finished 'Job Interview with Herr Weber'!",
                    isEnding = true
                )
            )
        )
    )

    fun matchChoice(spokenText: String, choices: List<StoryChoice>): StoryChoice? {
        if (spokenText.isBlank() || choices.isEmpty()) return null
        val normalized = normalize(spokenText)
        val tokens = normalized.split(Regex("\\s+")).filter { it.length >= 2 }.toSet()

        var bestChoice: StoryChoice? = null
        var bestScore = 0
        for (choice in choices) {
            var score = 0
            for (kw in choice.keywords) {
                val nkw = normalize(kw)
                if (normalized.contains(nkw)) score += 3
            }
            val choiceTokens = normalize(choice.german).split(Regex("\\s+")).filter { it.length >= 3 }.toSet()
            score += tokens.intersect(choiceTokens).size
            if (score > bestScore) {
                bestScore = score
                bestChoice = choice
            }
        }
        return if (bestScore >= 2) bestChoice else null
    }

    private fun normalize(input: String): String {
        return input.lowercase(Locale.ROOT)
            .replace("ä", "ae")
            .replace("ö", "oe")
            .replace("ü", "ue")
            .replace("ß", "ss")
            .replace(Regex("[^a-z0-9\\s]"), " ")
            .replace(Regex("\\s+"), " ")
            .trim()
    }
}
