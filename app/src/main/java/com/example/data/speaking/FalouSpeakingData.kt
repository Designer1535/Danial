package com.example.data.speaking

import com.example.data.course.Speaker
import java.util.Locale
import kotlin.math.max
import kotlin.math.min

data class WordFeedback(
    val word: String,
    val matched: Boolean
)

data class PronunciationResult(
    val scorePercent: Int,
    val matchedCount: Int,
    val totalWords: Int,
    val words: List<WordFeedback>,
    val verdictTitle: String,
    val verdictTip: String
)

data class SpeakingDialogueTurn(
    val partnerSpeaker: Speaker,
    val partnerGerman: String,
    val partnerEnglish: String,
    val userTargetGerman: String,
    val userEnglishMeaning: String,
    val pronunciationTip: String
)

data class SpeakingScenario(
    val id: String,
    val title: String,
    val subtitle: String,
    val levelTag: String,
    val partnerSpeaker: Speaker,
    val turns: List<SpeakingDialogueTurn>
)

data class SoundLabItem(
    val id: String,
    val soundLabel: String,
    val ruleSummary: String,
    val targetPhrase: String,
    val englishMeaning: String,
    val contrastHint: String,
    val tip: String,
    val speaker: Speaker
)

data class ShadowingPhrase(
    val id: String,
    val levelTag: String,
    val german: String,
    val english: String,
    val speaker: Speaker
)

object FalouSpeakingData {

    fun normalizeWord(raw: String): String {
        return raw.lowercase(Locale.GERMAN)
            .replace("ä", "ae")
            .replace("ö", "oe")
            .replace("ü", "ue")
            .replace("ß", "ss")
            .replace(Regex("[^a-z0-9]"), "")
    }

    private fun levenshtein(a: String, b: String): Int {
        if (a == b) return 0
        if (a.isEmpty()) return b.length
        if (b.isEmpty()) return a.length
        val prev = IntArray(b.length + 1) { it }
        val curr = IntArray(b.length + 1)
        for (i in a.indices) {
            curr[0] = i + 1
            for (j in b.indices) {
                val cost = if (a[i] == b[j]) 0 else 1
                curr[j + 1] = min(min(curr[j] + 1, prev[j + 1] + 1), prev[j] + cost)
            }
            for (j in prev.indices) prev[j] = curr[j]
        }
        return prev[b.length]
    }

    fun scorePronunciation(targetGerman: String, spokenText: String): PronunciationResult {
        val targetTokens = targetGerman.split(Regex("\\s+")).filter { it.isNotBlank() }
        val spokenNormalized = spokenText.split(Regex("\\s+"))
            .map(::normalizeWord)
            .filter { it.isNotBlank() }

        if (targetTokens.isEmpty()) {
            return PronunciationResult(100, 0, 0, emptyList(), "Perfect!", "")
        }

        val usedIndices = mutableSetOf<Int>()
        val feedback = targetTokens.map { rawWord ->
            val normTarget = normalizeWord(rawWord)
            var foundIdx = -1
            for (i in spokenNormalized.indices) {
                if (i in usedIndices) continue
                val normSpoken = spokenNormalized[i]
                val maxLen = max(normTarget.length, normSpoken.length).coerceAtLeast(1)
                val dist = levenshtein(normTarget, normSpoken)
                if (normTarget == normSpoken || (normTarget.length >= 4 && dist.toFloat() / maxLen <= 0.34f)) {
                    foundIdx = i
                    break
                }
            }
            if (foundIdx >= 0) {
                usedIndices.add(foundIdx)
                WordFeedback(word = rawWord, matched = true)
            } else {
                WordFeedback(word = rawWord, matched = false)
            }
        }

        val matchedCount = feedback.count { it.matched }
        val recall = matchedCount.toFloat() / targetTokens.size.toFloat()
        val extraWords = (spokenNormalized.size - usedIndices.size - 1).coerceAtLeast(0)
        val pct = if (extraWords == 0) {
            (recall * 100f).toInt().coerceIn(0, 100)
        } else {
            val totalSpoken = (matchedCount + extraWords).coerceAtLeast(1)
            val precision = matchedCount.toFloat() / totalSpoken.toFloat()
            val f1 = if (precision + recall > 0f) (2f * precision * recall) / (precision + recall) else 0f
            (f1 * 100f).toInt().coerceIn(0, 100)
        }
        val (title, tip) = when {
            pct >= 90 -> "Native Rhythm!" to "Amazing clarity — move to the next line."
            pct >= 70 -> "Great Speaking!" to "Clear pronunciation! Check any red words once more."
            pct >= 45 -> "Good Try!" to "Tap Slow Audio and repeat the missed words calmly."
            else -> "Listen & Retry" to "Play the sentence slowly once, then speak close to the mic."
        }
        return PronunciationResult(
            scorePercent = pct,
            matchedCount = matchedCount,
            totalWords = targetTokens.size,
            words = feedback,
            verdictTitle = title,
            verdictTip = tip
        )
    }

    val scenarios: List<SpeakingScenario> = listOf(
        SpeakingScenario(
            id = "airport_checkin",
            title = "Airport Check-In",
            subtitle = "Passport, window seat & baggage",
            levelTag = "A1",
            partnerSpeaker = Speaker.LENA,
            turns = listOf(
                SpeakingDialogueTurn(
                    Speaker.LENA,
                    "Guten Tag! Ihren Reisepass und Ihr Ticket, bitte.",
                    "Good day! Your passport and ticket, please.",
                    "Guten Tag! Hier ist mein Reisepass.",
                    "Good day! Here is my passport.",
                    "Say 'Reisepass' smoothly: RYE-zuh-pass."
                ),
                SpeakingDialogueTurn(
                    Speaker.LENA,
                    "Möchten Sie einen Fensterplatz oder einen Gangplatz?",
                    "Would you like a window seat or an aisle seat?",
                    "Ich möchte bitte einen Fensterplatz.",
                    "I would like a window seat, please.",
                    "Round your lips gently for 'ö' in 'möchte'."
                ),
                SpeakingDialogueTurn(
                    Speaker.LENA,
                    "Haben Sie einen Koffer zum Aufgeben?",
                    "Do you have a suitcase to check in?",
                    "Ja, ich habe einen großen Koffer.",
                    "Yes, I have one big suitcase.",
                    "'ß' in 'großen' sounds like a sharp 'ss'."
                )
            )
        ),
        SpeakingScenario(
            id = "hotel_checkin",
            title = "Hotel Reception",
            subtitle = "Reservation, breakfast & Wi-Fi",
            levelTag = "A1",
            partnerSpeaker = Speaker.HERR_WEBER,
            turns = listOf(
                SpeakingDialogueTurn(
                    Speaker.HERR_WEBER,
                    "Willkommen im Hotel Berlin! Wie kann ich Ihnen helfen?",
                    "Welcome to Hotel Berlin! How can I help you?",
                    "Hallo, ich habe ein Zimmer reserviert.",
                    "Hello, I reserved a room.",
                    "'Zimmer' starts with a sharp 'ts' sound."
                ),
                SpeakingDialogueTurn(
                    Speaker.HERR_WEBER,
                    "Auf welchen Namen, bitte?",
                    "Under what name, please?",
                    "Mein Name ist Ali. Wann gibt es Frühstück?",
                    "My name is Ali. When is breakfast?",
                    "Say 'Frühstück' with rounded 'ü' twice."
                )
            )
        ),
        SpeakingScenario(
            id = "cafe_fast",
            title = "Café Berlin Order",
            subtitle = "Order coffee, cake & pay card",
            levelTag = "A1",
            partnerSpeaker = Speaker.LENA,
            turns = listOf(
                SpeakingDialogueTurn(
                    Speaker.LENA,
                    "Hallo! Was darf es heute sein?",
                    "Hello! What may I get you today?",
                    "Ich hätte gern einen Cappuccino, bitte.",
                    "I would like a cappuccino, please.",
                    "Soft 'h' and crisp 'ä' in 'hätte'."
                ),
                SpeakingDialogueTurn(
                    Speaker.LENA,
                    "Sehr gern! Möchten Sie bar oder mit Karte zahlen?",
                    "Gladly! Would you like to pay cash or by card?",
                    "Mit Karte, bitte. Die Rechnung, bitte.",
                    "By card, please. The bill, please.",
                    "In 'Rechnung', the 'ch' is soft like a breathy 'h'."
                )
            )
        ),
        SpeakingScenario(
            id = "doctor_clinic",
            title = "Doctor's Clinic",
            subtitle = "Explain symptoms clearly",
            levelTag = "A2",
            partnerSpeaker = Speaker.SARA,
            turns = listOf(
                SpeakingDialogueTurn(
                    Speaker.SARA,
                    "Guten Tag! Was fehlt Ihnen heute?",
                    "Good day! What's bothering you today?",
                    "Ich habe seit gestern Kopfschmerzen und Fieber.",
                    "I have had a headache and fever since yesterday.",
                    "'ie' in 'Fieber' is a long 'ee' sound."
                ),
                SpeakingDialogueTurn(
                    Speaker.SARA,
                    "Haben Sie schon Medikamente genommen?",
                    "Have you already taken any medicine?",
                    "Nein, noch nicht. Können Sie mir helfen?",
                    "No, not yet. Can you help me?",
                    "Pause briefly before 'Können Sie mir helfen?'."
                )
            )
        ),
        SpeakingScenario(
            id = "train_station",
            title = "Train Station",
            subtitle = "Tickets, platform & delay",
            levelTag = "A2",
            partnerSpeaker = Speaker.OMAR,
            turns = listOf(
                SpeakingDialogueTurn(
                    Speaker.OMAR,
                    "Entschuldigung, suchen Sie einen Zug?",
                    "Excuse me, are you looking for a train?",
                    "Ja, wann fährt der nächste Zug nach Hamburg?",
                    "Yes, when does the next train to Hamburg leave?",
                    "'Zug' = TSOOK (short, crisp)."
                ),
                SpeakingDialogueTurn(
                    Speaker.OMAR,
                    "Der ICE fährt auf Gleis vier ab.",
                    "The ICE departs from platform four.",
                    "Vielen Dank! Brauche ich eine Reservierung?",
                    "Many thanks! Do I need a reservation?",
                    "'v' in 'Vielen' sounds like English 'f'."
                )
            )
        ),
        SpeakingScenario(
            id = "job_interview",
            title = "Job & Ausbildung Interview",
            subtitle = "Strengths & polite questions",
            levelTag = "B1",
            partnerSpeaker = Speaker.HERR_WEBER,
            turns = listOf(
                SpeakingDialogueTurn(
                    Speaker.HERR_WEBER,
                    "Erzählen Sie mir bitte kurz etwas über sich.",
                    "Please tell me briefly about yourself.",
                    "Ich lerne schnell und arbeite gern im Team.",
                    "I learn quickly and enjoy working in a team.",
                    "Stress the key words: SCHNELL and TEAM."
                ),
                SpeakingDialogueTurn(
                    Speaker.HERR_WEBER,
                    "Warum möchten Sie bei unserer Firma arbeiten?",
                    "Why would you like to work at our company?",
                    "Weil Ihre Firma sehr modern und international ist.",
                    "Because your company is very modern and international.",
                    "With 'weil', put the verb 'ist' right at the end!"
                )
            )
        ),
        SpeakingScenario(
            id = "apartment_hunt",
            title = "Flat Viewing",
            subtitle = "Rent, utilities & location",
            levelTag = "A2",
            partnerSpeaker = Speaker.BRUNO,
            turns = listOf(
                SpeakingDialogueTurn(
                    Speaker.BRUNO,
                    "Brumm! Die Wohnung hat zwei Zimmer und eine Küche.",
                    "Grumble! The flat has two rooms and a kitchen.",
                    "Wie hoch ist die Miete mit Nebenkosten?",
                    "How much is the rent including utilities?",
                    "Link 'wie hoch' smoothly — 'ch' is throaty after 'o'."
                ),
                SpeakingDialogueTurn(
                    Speaker.BRUNO,
                    "Siebenhundert Euro warm. Nicht schlecht, oder?",
                    "700 euros all included. Not bad, right?",
                    "Das klingt super! Ist die U-Bahn in der Nähe?",
                    "That sounds great! Is the subway nearby?",
                    "Round your lips on 'ä' in 'Nähe' (like 'air')."
                )
            )
        ),
        SpeakingScenario(
            id = "supermarket_talk",
            title = "Supermarket Checkout",
            subtitle = "Bags, change & receipts",
            levelTag = "A1",
            partnerSpeaker = Speaker.ALI,
            turns = listOf(
                SpeakingDialogueTurn(
                    Speaker.ALI,
                    "Brauchen Sie eine Tüte?",
                    "Do you need a bag?",
                    "Nein danke, ich habe meinen eigenen Rucksack.",
                    "No thanks, I have my own backpack.",
                    "Crisp 'ck' in 'Rucksack'."
                ),
                SpeakingDialogueTurn(
                    Speaker.ALI,
                    "Das macht zwölf Euro fünfzig, bitte.",
                    "That comes to twelve euros fifty, please.",
                    "Hier sind fünfzehn Euro. Stimmt so!",
                    "Here are fifteen euros. Keep the change!",
                    "'Stimmt so!' starts with a 'sh' sound ('shtimt')."
                )
            )
        )
    )

    val soundLabItems: List<SoundLabItem> = listOf(
        SoundLabItem(
            "ch_ich",
            "ch (ich-Laut)",
            "After e, i, ä, ö, ü, say a soft whispery 'h' (like in 'huge').",
            "Ich möchte dich wirklich sprechen.",
            "I really want to speak with you.",
            "Compare: ich (soft) vs. Buch (throaty)",
            "Smile slightly and blow air gently over the middle of your tongue.",
            Speaker.SARA
        ),
        SoundLabItem(
            "ch_ach",
            "ch (ach-Laut)",
            "After a, o, u, au, say a deeper back-of-throat 'kh' sound.",
            "Ich mache noch einen Kuchen auch.",
            "I am also making another cake.",
            "Soft after 'i', deep after 'a / o / u'",
            "Relax the back of your throat like clearing it very softly.",
            Speaker.BRUNO
        ),
        SoundLabItem(
            "umlaut_ue",
            "ü (rounded ee)",
            "Say 'ee' while tightly rounding your lips like whistling.",
            "Fünf grüne Äpfel für die Küche.",
            "Five green apples for the kitchen.",
            "Do NOT say 'oo' — keep the tongue forward like 'ee'.",
            "Hold 'ee', then push lips forward into a small circle.",
            Speaker.LENA
        ),
        SoundLabItem(
            "umlaut_oe",
            "ö (rounded eh)",
            "Say 'eh' (as in 'bed') while rounding your lips into an O.",
            "Schön, dass ich öffnen und hören kann.",
            "Nice that I can open and listen.",
            "schön = nice • hören = to hear",
            "Keep jaw relaxed and lips rounded.",
            Speaker.SARA
        ),
        SoundLabItem(
            "ei_vs_ie",
            "ei vs. ie",
            "'ei' = 'eye' (zwei, mein). 'ie' = long 'ee' (wie, sieben).",
            "Mein Freund liebt sieben kleine Lieder.",
            "My friend loves seven little songs.",
            "Second letter wins: e-I = EYE, i-E = EE!",
            "Pause cleanly on 'liebt' (ee) vs. 'kleine' (eye).",
            Speaker.ALI
        ),
        SoundLabItem(
            "sp_st",
            "sp / st at start",
            "At the start of a syllable, 'sp' = 'shp' and 'st' = 'sht'.",
            "Wir spielen später auf der Straße.",
            "We are playing later on the street.",
            "später = SHPAY-ter • Straße = SHTRAH-seh",
            "Never say a plain English 's' before p/t at word start.",
            Speaker.OMAR
        ),
        SoundLabItem(
            "z_vs_w",
            "z = 'ts' & w = 'v'",
            "German 'z' is always 'ts'. German 'w' is always English 'v'.",
            "Zehn weiße Züge warten auf Wasser.",
            "Ten white trains wait for water.",
            "zehn = TSAYN • Wasser = VAH-ser",
            "Touch tongue behind top teeth sharply for 'z'.",
            Speaker.HERR_WEBER
        ),
        SoundLabItem(
            "eu_aeu",
            "eu / äu = 'oy'",
            "Both 'eu' and 'äu' always sound like English 'oy' in 'boy'.",
            "Heute kaufen die Leute neue Häuser.",
            "Today people are buying new houses.",
            "heute = HOY-teh • Häuser = HOY-zer",
            "Keep it crisp and relaxed.",
            Speaker.SARA
        )
    )

    val shadowingPhrases: List<ShadowingPhrase> = listOf(
        ShadowingPhrase("sh1", "A1", "Wie geht es Ihnen heute?", "How are you today? (formal)", Speaker.HERR_WEBER),
        ShadowingPhrase("sh2", "A1", "Können Sie das bitte wiederholen?", "Can you please repeat that?", Speaker.SARA),
        ShadowingPhrase("sh3", "A1", "Ich spreche nur ein bisschen Deutsch.", "I only speak a little German.", Speaker.ALI),
        ShadowingPhrase("sh4", "A1", "Wo ist der Bahnhof, bitte?", "Where is the train station, please?", Speaker.OMAR),
        ShadowingPhrase("sh5", "A2", "Es tut mir leid, ich habe Verspätung.", "I am sorry, I am running late.", Speaker.LENA),
        ShadowingPhrase("sh6", "A2", "Haben wir morgen Zeit für einen Kaffee?", "Do we have time for a coffee tomorrow?", Speaker.SARA),
        ShadowingPhrase("sh7", "A2", "Ich habe eine Frage zum Vertrag.", "I have a question about the contract.", Speaker.HERR_WEBER),
        ShadowingPhrase("sh8", "A2", "Das Wetter ist heute viel besser als gestern.", "The weather is much better today than yesterday.", Speaker.BRUNO),
        ShadowingPhrase("sh9", "B1", "Meiner Meinung nach ist das eine gute Idee.", "In my opinion that is a good idea.", Speaker.OMAR),
        ShadowingPhrase("sh10", "B1", "Obwohl es regnet, gehen wir spazieren.", "Although it is raining, we are going for a walk.", Speaker.LENA),
        ShadowingPhrase("sh11", "B1", "Ich würde mich sehr über Ihre Antwort freuen.", "I would be very happy about your reply.", Speaker.HERR_WEBER),
        ShadowingPhrase("sh12", "B1", "Könnten wir den Termin auf Freitag verschieben?", "Could we move the appointment to Friday?", Speaker.SARA)
    )
}
