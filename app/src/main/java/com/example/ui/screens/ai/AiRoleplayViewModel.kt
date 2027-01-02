package com.example.ui.screens.ai

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.course.Speaker
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.Content
import com.google.firebase.ai.type.QuotaExceededException
import com.google.firebase.ai.type.RequestTimeoutException
import com.google.firebase.ai.type.ServerException
import com.google.firebase.ai.type.ThinkingLevel
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeout

private const val TAG = "AiRoleplayViewModel"
private const val PRIMARY_TIMEOUT_MS = 25_000L
private const val FALLBACK_TIMEOUT_MS = 35_000L

private val TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:429|503|504)\\b")
private val NON_TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:400|401|403)\\b")
private val TRANSIENT_SERVER_ERROR_PHRASES = listOf(
    "unavailable",
    "overloaded",
    "high demand",
    "resource exhausted",
    "resource_exhausted",
    "quota",
    "rate limit",
    "too many requests",
    "deadline exceeded",
)

data class RoleplayScenario(
    val id: String,
    val title: String,
    val subtitle: String,
    val levelTag: String,
    val speaker: Speaker,
    val roleDescription: String,
    val openingGerman: String,
    val openingEnglish: String,
    val quickReplies: List<String>
)

object RoleplayScenarios {
    val all: List<RoleplayScenario> = listOf(
        RoleplayScenario(
            id = "cafe_lena",
            title = "Berlin Café Order",
            subtitle = "Order coffee, cake, and ask for the bill",
            levelTag = "A1–A2",
            speaker = Speaker.LENA,
            roleDescription = "You are Lena, a friendly barista in a Berlin café.",
            openingGerman = "Hallo und willkommen im Café Sonnenschein! Was darf ich dir heute bringen?",
            openingEnglish = "Hello and welcome to Café Sonnenschein! What can I bring you today?",
            quickReplies = listOf(
                "Ich möchte bitte einen Cappuccino.",
                "Haben Sie auch Käsekuchen?",
                "Die Rechnung, bitte!"
            )
        ),
        RoleplayScenario(
            id = "workshop_omar",
            title = "Car Workshop Check",
            subtitle = "Explain a car problem and agree on a repair time",
            levelTag = "A2–B1",
            speaker = Speaker.OMAR,
            roleDescription = "You are Omar, a helpful car mechanic in a German workshop.",
            openingGerman = "Hallo! Schön, dass du da bist. Was stimmt denn mit deinem Auto nicht?",
            openingEnglish = "Hello! Glad you're here. What seems to be wrong with your car?",
            quickReplies = listOf(
                "Die Bremsen machen ein komisches Geräusch.",
                "Wie viel kostet die Reparatur ungefähr?",
                "Wann kann ich das Auto abholen?"
            )
        ),
        RoleplayScenario(
            id = "clinic_weber",
            title = "Doctor's Clinic Visit",
            subtitle = "Describe symptoms and ask about medicine",
            levelTag = "A2–B1",
            speaker = Speaker.HERR_WEBER,
            roleDescription = "You are Herr Weber, a calm and polite doctor at a clinic in Germany.",
            openingGerman = "Guten Tag, nehmen Sie bitte Platz. Welche Beschwerden haben Sie heute?",
            openingEnglish = "Good day, please have a seat. What symptoms do you have today?",
            quickReplies = listOf(
                "Ich habe seit gestern Kopfschmerzen und Fieber.",
                "Brauche ich ein Rezept für die Apotheke?",
                "Können Sie mich bitte krankschreiben?"
            )
        ),
        RoleplayScenario(
            id = "interview_weber",
            title = "Job Interview",
            subtitle = "Introduce yourself, strengths, and work hours",
            levelTag = "B1–B2",
            speaker = Speaker.HERR_WEBER,
            roleDescription = "You are Herr Weber, a hiring manager interviewing an applicant in Germany.",
            openingGerman = "Guten Tag und danke für Ihr Kommen. Erzählen Sie mir bitte kurz etwas über sich.",
            openingEnglish = "Good day and thank you for coming. Please tell me briefly about yourself.",
            quickReplies = listOf(
                "Ich habe drei Jahre Erfahrung in diesem Beruf.",
                "Ich arbeite sehr zuverlässig und gern im Team.",
                "Wie sind die Arbeitszeiten in Ihrem Team?"
            )
        ),
        RoleplayScenario(
            id = "apartment_sara",
            title = "Apartment Viewing",
            subtitle = "Ask about rent, utilities, and move-in date",
            levelTag = "A2–B1",
            speaker = Speaker.SARA,
            roleDescription = "You are Sara, helping a student rent a small apartment in Germany.",
            openingGerman = "Hallo! Das ist die Zwei-Zimmer-Wohnung im zweiten Stock. Hast du schon Fragen?",
            openingEnglish = "Hello! This is the two-room apartment on the second floor. Do you have questions already?",
            quickReplies = listOf(
                "Wie hoch ist die Warmmiete pro Monat?",
                "Sind die Nebenkosten und Internet inklusive?",
                "Ab wann ist die Wohnung frei?"
            )
        ),
        RoleplayScenario(
            id = "station_sara",
            title = "Train Station Help",
            subtitle = "Find the right platform, ticket, and delay info",
            levelTag = "A1–A2",
            speaker = Speaker.SARA,
            roleDescription = "You are Sara, a helpful travel assistant at a German train station.",
            openingGerman = "Hallo! Wohin möchtest du fahren? Ich helfe dir gern mit dem Zug.",
            openingEnglish = "Hello! Where would you like to travel? I'm happy to help you with the train.",
            quickReplies = listOf(
                "Wann fährt der nächste Zug nach München?",
                "Von welchem Gleis fährt der ICE ab?",
                "Muss ich auf dem Weg umsteigen?"
            )
        ),
        RoleplayScenario(
            id = "bruno_grammar",
            title = "Bruno's Grammar Fix",
            subtitle = "Practice der/die/das & beginner sentences with Bruno",
            levelTag = "A1–A2",
            speaker = Speaker.BRUNO,
            roleDescription = "You are Bruno, a grumpy-but-warm brown bear who coaches German articles and beginner grammar.",
            openingGerman = "Brumm! Hallo! Sag mir einen Satz auf Deutsch — ich prüfe deine Artikel!",
            openingEnglish = "Grumble! Hello! Tell me a sentence in German — I will check your articles!",
            quickReplies = listOf(
                "Ich trinke einen Kaffee im Café.",
                "Das ist mein neues Buch.",
                "Wo ist der Bahnhof, bitte?"
            )
        )
    )

    fun byId(id: String): RoleplayScenario = all.firstOrNull { it.id == id } ?: all.first()
}

data class RoleplayMessage(
    val id: String,
    val isUser: Boolean,
    val text: String,
    val isStreaming: Boolean = false
)

sealed interface AiSendState {
    data object Idle : AiSendState
    data object Loading : AiSendState
    data class Streaming(val partialText: String) : AiSendState
    data class Error(val message: String) : AiSendState
}

class AiRoleplayViewModel : ViewModel() {

    private val _selectedScenario = MutableStateFlow(RoleplayScenarios.all.first())
    val selectedScenario: StateFlow<RoleplayScenario> = _selectedScenario.asStateFlow()

    private val _messages = MutableStateFlow<List<RoleplayMessage>>(emptyList())
    val messages: StateFlow<List<RoleplayMessage>> = _messages.asStateFlow()

    private val _sendState = MutableStateFlow<AiSendState>(AiSendState.Idle)
    val sendState: StateFlow<AiSendState> = _sendState.asStateFlow()

    private val chatHistory = mutableListOf<Content>()
    private var modelPairScenarioId: String? = null
    private var cachedPrimaryModel: GenerativeModel? = null
    private var cachedFallbackModel: GenerativeModel? = null
    private var msgCounter = 0

    init {
        selectScenario(RoleplayScenarios.all.first())
    }

    private fun buildSystemInstruction(scenario: RoleplayScenario): Content = content {
        text(
            """
            ${scenario.roleDescription}
            Language learner level: ${scenario.levelTag}.
            Rules for every reply:
            1. Reply naturally in short, friendly German (1–3 sentences) staying in character.
            2. On a new line, add "English: " with a simple English translation of your German reply.
            3. If the learner made a grammar/article mistake, said broken/wrong words, or mixed English/Urdu, add one short line "Tip: " in the style: Don't say "<wrong phrase>"! Say "<full simple correct German sentence>" — <short plain-English reason>.
            4. Never break character and never use markdown headings or code blocks.
            """.trimIndent()
        )
    }

    private fun createModel(
        modelName: String,
        level: ThinkingLevel,
        systemInstruction: Content
    ): GenerativeModel = Firebase.ai.generativeModel(
        modelName = modelName,
        generationConfig = generationConfig {
            thinkingConfig = thinkingConfig {
                thinkingLevel = level
            }
            maxOutputTokens = 1024
        },
        systemInstruction = systemInstruction
    )

    private fun ensureModelsFor(scenario: RoleplayScenario): Pair<GenerativeModel, GenerativeModel> {
        val currentPrimary = cachedPrimaryModel
        val currentFallback = cachedFallbackModel
        if (modelPairScenarioId == scenario.id && currentPrimary != null && currentFallback != null) {
            return currentPrimary to currentFallback
        }
        val sys = buildSystemInstruction(scenario)
        // gemini-4-hydrogen defaults to HIGH and rejects MINIMAL with HTTP 400; LOW minimizes latency safely.
        val primary = createModel("gemini-4-hydrogen", ThinkingLevel.LOW, sys)
        val fallback = createModel("gemini-3.5-flash-lite", ThinkingLevel.MINIMAL, sys)
        cachedPrimaryModel = primary
        cachedFallbackModel = fallback
        modelPairScenarioId = scenario.id
        return primary to fallback
    }

    private fun isTransientAiFailure(e: Exception): Boolean {
        if (e is RequestTimeoutException || e is QuotaExceededException) {
            return true
        }
        if (e is ServerException) {
            val message = e.message.orEmpty().lowercase()
            if ("app check" in message || NON_TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message)) {
                return false
            }
            return TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message) ||
                TRANSIENT_SERVER_ERROR_PHRASES.any { phrase -> phrase in message }
        }
        return false
    }

    private suspend fun <T> runWithFallback(
        scenario: RoleplayScenario,
        block: suspend (GenerativeModel) -> T
    ): T {
        val (primary, fallback) = ensureModelsFor(scenario)
        try {
            return withTimeout(PRIMARY_TIMEOUT_MS) { block(primary) }
        } catch (e: TimeoutCancellationException) {
            currentCoroutineContext().ensureActive()
            Log.w(TAG, "Primary model timed out after ${PRIMARY_TIMEOUT_MS}ms; falling back", e)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            if (!isTransientAiFailure(e)) {
                throw e
            }
            Log.w(TAG, "Primary model hit transient error; falling back", e)
        }
        return withTimeout(FALLBACK_TIMEOUT_MS) { block(fallback) }
    }

    fun selectScenario(scenario: RoleplayScenario) {
        _selectedScenario.value = scenario
        _sendState.value = AiSendState.Idle
        chatHistory.clear()
        modelPairScenarioId = null
        cachedPrimaryModel = null
        cachedFallbackModel = null

        val openingFull = "${scenario.openingGerman}\nEnglish: ${scenario.openingEnglish}"
        chatHistory.add(content("model") { text(openingFull) })
        _messages.value = listOf(
            RoleplayMessage(
                id = nextMsgId(),
                isUser = false,
                text = openingFull
            )
        )
    }

    fun dismissError() {
        if (_sendState.value is AiSendState.Error) {
            _sendState.value = AiSendState.Idle
        }
    }

    fun sendMessage(rawText: String, onTurnCompleted: (germanReply: String) -> Unit = {}) {
        val userText = rawText.trim()
        if (userText.isEmpty()) return
        if (_sendState.value is AiSendState.Loading || _sendState.value is AiSendState.Streaming) return

        val scenario = _selectedScenario.value
        val userMsg = RoleplayMessage(id = nextMsgId(), isUser = true, text = userText)
        val streamingId = nextMsgId()
        _messages.value = _messages.value + userMsg
        _sendState.value = AiSendState.Loading

        val historySnapshot = chatHistory.toList()

        viewModelScope.launch {
            try {
                val replyText = runWithFallback(scenario) { model ->
                    val chat = model.startChat(history = historySnapshot)
                    val buffer = StringBuilder()
                    chat.sendMessageStream(userText).collect { chunk ->
                        val delta = chunk.text
                        if (!delta.isNullOrEmpty()) {
                            buffer.append(delta)
                            val partial = buffer.toString()
                            _sendState.value = AiSendState.Streaming(partial)
                            updateOrAppendStreamingMessage(streamingId, partial)
                        }
                    }
                    buffer.toString().trim()
                }

                if (replyText.isNotBlank()) {
                    chatHistory.add(content("user") { text(userText) })
                    chatHistory.add(content("model") { text(replyText) })
                    finalizeStreamingMessage(streamingId, replyText)
                    _sendState.value = AiSendState.Idle
                    onTurnCompleted(extractGermanLine(replyText))
                } else {
                    removeStreamingPlaceholder(streamingId)
                    _sendState.value = AiSendState.Error("The AI returned an empty reply. Please try again.")
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Role-play streaming timed out after fallback", e)
                removeStreamingPlaceholder(streamingId)
                _sendState.value = AiSendState.Error("Connection timed out. Please try sending your message again.")
            } catch (e: CancellationException) {
                removeStreamingPlaceholder(streamingId)
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Firebase AI role-play failed", e)
                removeStreamingPlaceholder(streamingId)
                _sendState.value = AiSendState.Error(
                    e.localizedMessage ?: "Could not reach AI role-play right now. Check your connection and try again."
                )
            }
        }
    }

    private fun updateOrAppendStreamingMessage(id: String, text: String) {
        val current = _messages.value
        val idx = current.indexOfFirst { it.id == id }
        _messages.value = if (idx >= 0) {
            current.toMutableList().apply {
                set(idx, RoleplayMessage(id = id, isUser = false, text = text, isStreaming = true))
            }
        } else {
            current + RoleplayMessage(id = id, isUser = false, text = text, isStreaming = true)
        }
    }

    private fun finalizeStreamingMessage(id: String, text: String) {
        val current = _messages.value
        val idx = current.indexOfFirst { it.id == id }
        _messages.value = if (idx >= 0) {
            current.toMutableList().apply {
                set(idx, RoleplayMessage(id = id, isUser = false, text = text, isStreaming = false))
            }
        } else {
            current + RoleplayMessage(id = id, isUser = false, text = text, isStreaming = false)
        }
    }

    private fun removeStreamingPlaceholder(id: String) {
        _messages.value = _messages.value.filterNot { it.id == id }
    }

    private fun nextMsgId(): String = "msg_${++msgCounter}"

    companion object {
        fun extractGermanLine(fullReply: String): String {
            return fullReply
                .lineSequence()
                .map { it.trim() }
                .takeWhile { line ->
                    !line.startsWith("English:", ignoreCase = true) &&
                        !line.startsWith("Tip:", ignoreCase = true)
                }
                .joinToString(" ")
                .ifBlank { fullReply }
        }
    }
}
