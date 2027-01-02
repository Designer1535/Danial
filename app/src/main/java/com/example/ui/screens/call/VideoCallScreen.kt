package com.example.ui.screens.call

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Call
import androidx.compose.material.icons.rounded.CallEnd
import androidx.compose.material.icons.rounded.ClosedCaption
import androidx.compose.material.icons.rounded.Keyboard
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.SlowMotionVideo
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.Videocam
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.audio.GermanSpeechRecognizer
import com.example.audio.GermanTtsManager
import com.example.audio.SpeechUiState
import com.example.data.course.Speaker
import com.example.ui.components.CharacterMood
import com.example.ui.components.LivingCharacterAvatar
import com.example.ui.components.speakerAccentColor
import android.util.Log
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.QuotaExceededException
import com.google.firebase.ai.type.RequestTimeoutException
import com.google.firebase.ai.type.ServerException
import com.google.firebase.ai.type.ThinkingLevel
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.delay
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeout
import java.util.Locale

private const val CALL_TAG = "VideoCallScreen"
private const val CALL_PRIMARY_TIMEOUT_MS = 12_000L
private const val CALL_FALLBACK_TIMEOUT_MS = 20_000L
private val CALL_TRANSIENT_HTTP_REGEX = Regex("\\b(?:429|503|504)\\b")
private val CALL_NON_TRANSIENT_HTTP_REGEX = Regex("\\b(?:400|401|403)\\b")
private val CALL_TRANSIENT_PHRASES = listOf(
    "unavailable", "overloaded", "high demand", "resource exhausted",
    "resource_exhausted", "quota", "rate limit", "too many requests", "deadline exceeded"
)

internal data class ParsedCallReply(
    val german: String,
    val english: String,
    val correction: String,
    val betterGerman: String = ""
)

private val SAY_QUOTED_REGEX = Regex(
    "(?<!don't\\s)(?<!don\u2019t\\s)(?<!do not\\s)(?<!nicht\\s)\\b(?:say|sag(?:\\s+lieber)?|better|besser)\\s*[:\\-]?\\s*[\"\u201C\u201E]([^\"\u201D]{2,140})[\"\u201D]",
    RegexOption.IGNORE_CASE
)

internal fun parseCallReply(raw: String): ParsedCallReply {
    val lines = raw.lines()
        .map { line -> line.trim().removePrefix("- ").removePrefix("* ").trim() }
        .filter { it.isNotBlank() }

    val labelRegex = Regex(
        "^\\*{0,2}(german|deutsch|english|englisch|correction|korrektur|tip|better|besser|say)\\*{0,2}\\s*:\\s*(.*)$",
        RegexOption.IGNORE_CASE
    )

    var german = ""
    var english = ""
    var correction = ""
    var betterGerman = ""
    var currentSection = ""

    fun cleanVal(s: String): String = s.trim().removePrefix("**").removeSuffix("**").trim().trim('*').trim()

    for (line in lines) {
        val m = labelRegex.matchEntire(line)
        if (m != null) {
            val label = m.groupValues[1].lowercase(Locale.ROOT)
            val rest = cleanVal(m.groupValues[2])
            currentSection = when (label) {
                "german", "deutsch" -> {
                    if (rest.isNotBlank()) german = listOf(german, rest).filter { it.isNotBlank() }.joinToString(" ")
                    "german"
                }
                "english", "englisch" -> {
                    if (rest.isNotBlank()) english = listOf(english, rest).filter { it.isNotBlank() }.joinToString(" ")
                    "english"
                }
                "better", "besser", "say" -> {
                    if (rest.isNotBlank()) betterGerman = listOf(betterGerman, rest).filter { it.isNotBlank() }.joinToString(" ")
                    "better"
                }
                else -> {
                    if (rest.isNotBlank()) correction = listOf(correction, rest).filter { it.isNotBlank() }.joinToString(" ")
                    "correction"
                }
            }
        } else {
            val cleaned = cleanVal(line)
            if (cleaned.isNotBlank()) {
                when (currentSection) {
                    "german" -> german = listOf(german, cleaned).filter { it.isNotBlank() }.joinToString(" ")
                    "english" -> english = listOf(english, cleaned).filter { it.isNotBlank() }.joinToString(" ")
                    "better" -> betterGerman = listOf(betterGerman, cleaned).filter { it.isNotBlank() }.joinToString(" ")
                    "correction" -> correction = listOf(correction, cleaned).filter { it.isNotBlank() }.joinToString(" ")
                    else -> if (german.isBlank()) german = cleaned
                }
            }
        }
    }

    if (german.isBlank()) {
        german = cleanVal(lines.firstOrNull().orEmpty())
    }
    if (betterGerman.equals("none", ignoreCase = true) ||
        betterGerman.equals("n/a", ignoreCase = true) ||
        betterGerman == "-"
    ) {
        betterGerman = ""
    }
    betterGerman = betterGerman.trim('"', '\u201C', '\u201D', '\u201E', '\'').trim()
    val isPerfectCorrection = correction.contains("Perfekt", ignoreCase = true) ||
        correction.contains("Keine Korrektur", ignoreCase = true) ||
        correction.contains("Great sentence", ignoreCase = true)
    if (betterGerman.isBlank() && correction.isNotBlank() && !isPerfectCorrection) {
        betterGerman = SAY_QUOTED_REGEX.find(correction)?.groupValues?.get(1)?.trim().orEmpty()
    }
    return ParsedCallReply(
        german = german,
        english = english,
        correction = correction,
        betterGerman = betterGerman
    )
}

private fun describeCallAiError(e: Exception): String {
    val msg = e.message.orEmpty().lowercase(Locale.ROOT)
    return when {
        "app check" in msg || "appcheck" in msg || Regex("\\b403\\b").containsMatchIn(msg) ->
            "AI blocked by Firebase App Check (403). Use the AI Studio preview or register this phone's debug token in Firebase App Check."
        e is QuotaExceededException || Regex("\\b429\\b").containsMatchIn(msg) || "quota" in msg ->
            "AI quota temporarily full — wait a few seconds and tap Retry Send."
        "unknownhost" in msg || "unable to resolve host" in msg || "failed to connect" in msg || "network" in msg ->
            "No internet connection — check Wi-Fi/mobile data and tap Retry Send."
        e is RequestTimeoutException || e is TimeoutCancellationException ->
            "AI reply timed out — tap Retry Send."
        else ->
            e.localizedMessage?.take(150)?.takeIf { it.isNotBlank() }
                ?: "Could not get AI reply — check internet and tap Retry Send."
    }
}

private fun isTransientCallAiFailure(e: Exception): Boolean {
    if (e is RequestTimeoutException || e is QuotaExceededException) return true
    if (e is ServerException) {
        val msg = e.message.orEmpty().lowercase(Locale.ROOT)
        if ("app check" in msg || CALL_NON_TRANSIENT_HTTP_REGEX.containsMatchIn(msg)) return false
        return CALL_TRANSIENT_HTTP_REGEX.containsMatchIn(msg) ||
            CALL_TRANSIENT_PHRASES.any { it in msg }
    }
    return false
}

private const val MAX_CALL_SECONDS = 300 // 5-minute limit per call

private data class CallPartner(
    val speaker: Speaker,
    val topic: String,
    val levelTag: String,
    val openingGerman: String,
    val openingEnglish: String,
    val systemPrompt: String
)

private val callPartners = listOf(
    CallPartner(
        speaker = Speaker.SARA,
        topic = "Daily German Check-in",
        levelTag = "A1–B1",
        openingGerman = "Hallo! Schön, dass du anrufst. Wie war dein Tag heute?",
        openingEnglish = "Hello! Nice that you're calling. How was your day today?",
        systemPrompt = "You are Sara, a warm German teacher on a friendly 5-minute video call."
    ),
    CallPartner(
        speaker = Speaker.BRUNO,
        topic = "Grumpy Grammar Coaching",
        levelTag = "A1–A2",
        openingGerman = "Brumm! Ja, hallo! Hast du heute schon Deutsch geübt?",
        openingEnglish = "Grumble! Yes, hello! Did you already practice German today?",
        systemPrompt = "You are Bruno, a grumpy-but-kind bear who coaches German articles and beginner sentences on a video call."
    ),
    CallPartner(
        speaker = Speaker.LENA,
        topic = "Café Small Talk",
        levelTag = "A1–A2",
        openingGerman = "Hey! Ich habe gerade Pause im Café. Was trinkst du gern?",
        openingEnglish = "Hey! I am on a break at the café right now. What do you like to drink?",
        systemPrompt = "You are Lena, a friendly barista chatting casually during a café break on a video call."
    ),
    CallPartner(
        speaker = Speaker.OMAR,
        topic = "Ausbildung & Workshop",
        levelTag = "A2–B1",
        openingGerman = "Hallo! Grüße aus der Werkstatt. Wie läuft deine Ausbildung?",
        openingEnglish = "Hello! Greetings from the workshop. How is your training going?",
        systemPrompt = "You are Omar, a calm car mechanic talking about everyday workshop German and Ausbildung."
    ),
    CallPartner(
        speaker = Speaker.HERR_WEBER,
        topic = "Formal Interview Practice",
        levelTag = "B1–B2",
        openingGerman = "Guten Tag! Danke für das Videogespräch. Können Sie sich kurz vorstellen?",
        openingEnglish = "Good day! Thank you for the video call. Can you briefly introduce yourself?",
        systemPrompt = "You are Herr Weber, a polite German hiring manager practicing a formal 'Sie' interview on a video call."
    )
)

private enum class CallPhase {
    PICKER,
    ACTIVE,
    SUMMARY
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VideoCallScreen(
    ttsManager: GermanTtsManager,
    speechRecognizer: GermanSpeechRecognizer,
    remainingAiToday: Int,
    dailyAiLimit: Int,
    onAiTurnUsed: () -> Unit,
    onAwardXp: (Int, String) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    var phase by remember { mutableStateOf(CallPhase.PICKER) }
    var activePartner by remember { mutableStateOf(callPartners.first()) }
    var secondsLeft by remember { mutableIntStateOf(MAX_CALL_SECONDS) }
    var currentGerman by remember { mutableStateOf("") }
    var currentEnglish by remember { mutableStateOf("") }
    var latestTip by remember { mutableStateOf<String?>(null) }
    var latestBetterGerman by remember { mutableStateOf("") }
    var userTurns by remember { mutableIntStateOf(0) }
    var isThinking by remember { mutableStateOf(false) }
    var showSubtitles by remember { mutableStateOf(true) }
    var showTypeDialog by remember { mutableStateOf(false) }
    var typedDraft by remember { mutableStateOf("") }
    var callStatusNote by remember { mutableStateOf<String?>(null) }
    var lastUserMessage by remember { mutableStateOf<String?>(null) }
    var failedUserMessage by remember { mutableStateOf<String?>(null) }
    var streamingGermanDraft by remember { mutableStateOf("") }
    var activeAiJob by remember { mutableStateOf<Job?>(null) }
    val tipsCollected = remember { mutableStateListOf<String>() }
    val conversationHistory = remember { mutableStateListOf<Pair<String, String>>() }

    val speechState by speechRecognizer.state.collectAsStateWithLifecycle()
    val isSpeaking by ttsManager.isSpeaking.collectAsStateWithLifecycle()
    val activeSpeaker by ttsManager.activeSpeaker.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    fun endCall() {
        activeAiJob?.cancel()
        activeAiJob = null
        ttsManager.stop()
        speechRecognizer.cancelListening()
        if (userTurns > 0) {
            onAwardXp(minOf(40, userTurns * 8), "Video call complete! +${minOf(40, userTurns * 8)} XP")
        }
        phase = CallPhase.SUMMARY
    }

    fun startCall(partner: CallPartner) {
        activeAiJob?.cancel()
        activeAiJob = null
        speechRecognizer.cancelListening()
        ttsManager.stop()
        activePartner = partner
        secondsLeft = MAX_CALL_SECONDS
        currentGerman = partner.openingGerman
        currentEnglish = partner.openingEnglish
        latestTip = null
        latestBetterGerman = ""
        lastUserMessage = null
        failedUserMessage = null
        streamingGermanDraft = ""
        userTurns = 0
        isThinking = false
        callStatusNote = null
        tipsCollected.clear()
        conversationHistory.clear()
        conversationHistory.add(partner.speaker.displayName to partner.openingGerman)
        phase = CallPhase.ACTIVE
    }

    fun beginMicListening() {
        if (isThinking || remainingAiToday <= 0) return
        // Stop partner TTS before starting mic so speaker audio never collides with recording.
        ttsManager.stop()
        callStatusNote = null
        failedUserMessage = null
        speechRecognizer.startListening()
    }

    fun createCallModel(partner: CallPartner, modelName: String, level: ThinkingLevel): GenerativeModel =
        Firebase.ai.generativeModel(
            modelName = modelName,
            generationConfig = generationConfig {
                thinkingConfig = thinkingConfig { thinkingLevel = level }
                // Shared with internal thinking tokens; 1024 prevents ResponseStoppedException on gemini-4-hydrogen.
                maxOutputTokens = 1024
            },
            systemInstruction = content {
                text(
                    """
                    ${partner.systemPrompt}
                    Level: ${partner.levelTag}.
                    Reply strictly in 4 short lines:
                    German: <1–2 short natural spoken German sentences reacting to the learner and asking a follow-up question>
                    English: <simple English translation of your German reply>
                    Correction: <If the learner made a German mistake, used broken/wrong words (e.g. 'mix do' instead of 'Wie geht es dir?'), or mixed English/Urdu, coach them directly like: Don't say "<wrong phrase>"! Say "<correct simple German line>" — <short plain-English tip explaining how to say it right>. If their German was natural and correct, write 'Perfekt! Keine Korrektur nötig.'>
                    Better: <Only the exact clean, simple corrected German sentence to practice out loud (no quotes, no English). Leave empty if Perfekt!>
                    """.trimIndent()
                )
            }
        )

    fun sendUserUtterance(text: String) {
        val clean = text.trim()
        if (clean.isEmpty()) {
            callStatusNote = "No words captured — tap the mic and speak clearly, or type."
            return
        }
        if (isThinking) return
        if (remainingAiToday <= 0) {
            callStatusNote = "Daily AI limit reached ($remainingAiToday/$dailyAiLimit). Call continues tomorrow!"
            return
        }
        ttsManager.stop()
        isThinking = true
        callStatusNote = null
        lastUserMessage = clean
        failedUserMessage = null
        streamingGermanDraft = ""

        val partner = activePartner
        val promptHistory = (conversationHistory.takeLast(5) + ("You" to clean))
            .joinToString("\n") { "${it.first}: ${it.second}" }
        val promptText = "Conversation so far:\n$promptHistory\nReply to the learner now."

        activeAiJob?.cancel()
        activeAiJob = scope.launch {
            try {
                if (com.google.firebase.FirebaseApp.getApps(context).isEmpty()) {
                    throw IllegalStateException("Firebase is not initialized in this build.")
                }
                val primary = createCallModel(partner, "gemini-4-hydrogen", ThinkingLevel.LOW)
                val fallback = createCallModel(partner, "gemini-3.5-flash-lite", ThinkingLevel.MINIMAL)

                suspend fun streamReply(model: GenerativeModel): String {
                    val buffer = StringBuilder()
                    model.generateContentStream(promptText).collect { chunk ->
                        val delta = chunk.text
                        if (!delta.isNullOrEmpty()) {
                            buffer.append(delta)
                            val partial = parseCallReply(buffer.toString())
                            if (partial.german.isNotBlank()) {
                                streamingGermanDraft = partial.german
                            }
                        }
                    }
                    return buffer.toString().trim()
                }

                val raw = try {
                    withTimeout(CALL_PRIMARY_TIMEOUT_MS) { streamReply(primary) }
                } catch (e: TimeoutCancellationException) {
                    currentCoroutineContext().ensureActive()
                    streamingGermanDraft = ""
                    Log.w(CALL_TAG, "Primary call model timed out; falling back", e)
                    withTimeout(CALL_FALLBACK_TIMEOUT_MS) { streamReply(fallback) }
                } catch (e: CancellationException) {
                    throw e
                } catch (e: Exception) {
                    if (!isTransientCallAiFailure(e)) throw e
                    streamingGermanDraft = ""
                    Log.w(CALL_TAG, "Primary call model hit transient error; falling back", e)
                    withTimeout(CALL_FALLBACK_TIMEOUT_MS) { streamReply(fallback) }
                }

                if (raw.isBlank()) {
                    throw IllegalStateException("AI returned an empty reply. Please try again.")
                }

                val parsed = parseCallReply(raw)
                val finalGerman = parsed.german.ifBlank { raw.trim() }
                val finalEnglish = parsed.english
                val tipLine = parsed.correction

                conversationHistory.add("You" to clean)
                conversationHistory.add(partner.speaker.displayName to finalGerman)
                userTurns += 1
                currentGerman = finalGerman
                currentEnglish = finalEnglish
                if (tipLine.isNotBlank()) {
                    latestTip = tipLine
                    latestBetterGerman = parsed.betterGerman
                    tipsCollected.add(tipLine)
                } else {
                    latestBetterGerman = ""
                }
                failedUserMessage = null
                onAiTurnUsed()
                ttsManager.speak(finalGerman, speaker = partner.speaker, slow = false)
            } catch (e: TimeoutCancellationException) {
                Log.e(CALL_TAG, "Video call AI timed out after fallback", e)
                failedUserMessage = clean
                callStatusNote = describeCallAiError(e)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(CALL_TAG, "Video call AI failed", e)
                failedUserMessage = clean
                callStatusNote = describeCallAiError(e)
            } finally {
                streamingGermanDraft = ""
                isThinking = false
                activeAiJob = null
            }
        }
    }

    // Stop audio, mic, and pending AI request safely if user leaves VideoCallScreen
    DisposableEffect(Unit) {
        onDispose {
            activeAiJob?.cancel()
            activeAiJob = null
            ttsManager.stop()
            speechRecognizer.cancelListening()
        }
    }

    // 5-minute countdown timer
    LaunchedEffect(phase) {
        if (phase == CallPhase.ACTIVE) {
            ttsManager.speak(activePartner.openingGerman, speaker = activePartner.speaker, slow = false)
            while (phase == CallPhase.ACTIVE && secondsLeft > 0) {
                delay(1000L)
                secondsLeft -= 1
            }
            if (phase == CallPhase.ACTIVE && secondsLeft <= 0) {
                callStatusNote = "5-minute call limit reached."
                endCall()
            }
        }
    }

    // Speech result handler
    LaunchedEffect(speechState) {
        if (phase != CallPhase.ACTIVE) return@LaunchedEffect
        when (val s = speechState) {
            is SpeechUiState.Result -> {
                val spoken = s.transcript.trim()
                speechRecognizer.reset()
                sendUserUtterance(spoken)
            }
            is SpeechUiState.Error -> {
                callStatusNote = s.messageRomanUrdu
                speechRecognizer.reset()
            }
            else -> Unit
        }
    }

    val micPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            beginMicListening()
        } else {
            callStatusNote = "Mic denied — use the keyboard icon to type in German."
        }
    }

    BackHandler {
        when (phase) {
            CallPhase.ACTIVE -> endCall()
            CallPhase.SUMMARY -> phase = CallPhase.PICKER
            CallPhase.PICKER -> onBack()
        }
    }

    AnimatedContent(targetState = phase, label = "video_call_phase") { currentPhase ->
        when (currentPhase) {
            CallPhase.PICKER -> {
                Scaffold(
                    modifier = modifier.fillMaxSize(),
                    containerColor = MaterialTheme.colorScheme.background,
                    contentWindowInsets = WindowInsets.safeDrawing,
                    topBar = {
                        TopAppBar(
                            colors = TopAppBarDefaults.topAppBarColors(
                                containerColor = MaterialTheme.colorScheme.surface
                            ),
                            navigationIcon = {
                                IconButton(
                                    onClick = onBack,
                                    modifier = Modifier.testTag("video_call_back_btn")
                                ) {
                                    Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Go back")
                                }
                            },
                            title = {
                                Column {
                                    Text(
                                        text = "5-Minute Video Call",
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = "Speech + Gemini + Voice • $remainingAiToday/$dailyAiLimit AI turns left",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        )
                    }
                ) { innerPadding ->
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding),
                        contentAlignment = Alignment.TopCenter
                    ) {
                        LazyColumn(
                            modifier = Modifier
                                .fillMaxSize()
                                .widthIn(max = 640.dp),
                            contentPadding = PaddingValues(16.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            item {
                                Surface(
                                    shape = RoundedCornerShape(18.dp),
                                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Row(
                                        modifier = Modifier.padding(14.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(
                                            Icons.Rounded.Videocam,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.primary
                                        )
                                        Spacer(modifier = Modifier.width(10.dp))
                                        Text(
                                            text = "Full-screen speaking call with live subtitles and grammar tips. Each call has a 5-minute timer and uses your daily AI limit (speech-to-text + Gemini + voice).",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onPrimaryContainer
                                        )
                                    }
                                }
                            }

                            items(callPartners, key = { it.speaker.name }) { partner ->
                                val accent = speakerAccentColor(partner.speaker)
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(20.dp))
                                        .clickable { startCall(partner) }
                                        .testTag("call_partner_${partner.speaker.name}"),
                                    shape = RoundedCornerShape(20.dp),
                                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                                ) {
                                    Row(
                                        modifier = Modifier.padding(16.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        LivingCharacterAvatar(
                                            speaker = partner.speaker,
                                            size = 56.dp,
                                            mood = CharacterMood.IDLE
                                        )
                                        Spacer(modifier = Modifier.width(12.dp))
                                        Column(modifier = Modifier.weight(1f)) {
                                            Row(
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                                            ) {
                                                Text(
                                                    text = partner.speaker.displayName,
                                                    style = MaterialTheme.typography.titleMedium,
                                                    fontWeight = FontWeight.Bold
                                                )
                                                Surface(
                                                    shape = RoundedCornerShape(999.dp),
                                                    color = accent.copy(alpha = 0.14f)
                                                ) {
                                                    Text(
                                                        text = partner.levelTag,
                                                        style = MaterialTheme.typography.labelSmall,
                                                        color = accent,
                                                        fontWeight = FontWeight.Bold,
                                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                                    )
                                                }
                                            }
                                            Text(
                                                text = partner.topic,
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                        Surface(
                                            shape = CircleShape,
                                            color = Color(0xFF15803D),
                                            modifier = Modifier.size(48.dp)
                                        ) {
                                            Box(contentAlignment = Alignment.Center) {
                                                Icon(
                                                    Icons.Rounded.Call,
                                                    contentDescription = "Call ${partner.speaker.displayName}",
                                                    tint = Color.White,
                                                    modifier = Modifier.size(22.dp)
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            CallPhase.ACTIVE -> {
                val accent = speakerAccentColor(activePartner.speaker)
                val isListening = speechState is SpeechUiState.Listening
                val mins = secondsLeft / 60
                val secs = secondsLeft % 60
                val formattedTime = String.format(Locale.US, "%02d:%02d", mins, secs)
                val avatarMood = when {
                    isThinking -> CharacterMood.THINKING
                    isSpeaking && activeSpeaker == activePartner.speaker -> CharacterMood.SPEAKING
                    isListening -> CharacterMood.HAPPY
                    else -> CharacterMood.IDLE
                }

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    Color(0xFF0A1D24),
                                    accent.copy(alpha = 0.45f),
                                    Color(0xFF071318)
                                )
                            )
                        )
                        .windowInsetsPadding(WindowInsets.safeDrawing)
                        .padding(16.dp)
                ) {
                    // Top call HUD
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .align(Alignment.TopCenter),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = RoundedCornerShape(999.dp),
                            color = Color.Black.copy(alpha = 0.42f)
                        ) {
                            Text(
                                text = "${activePartner.speaker.displayName} • $formattedTime",
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold,
                                color = if (secondsLeft <= 30) Color(0xFFFF8A80) else Color.White,
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp)
                            )
                        }
                        Surface(
                            shape = RoundedCornerShape(999.dp),
                            color = Color.Black.copy(alpha = 0.42f)
                        ) {
                            Text(
                                text = "$remainingAiToday/$dailyAiLimit AI",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.White.copy(alpha = 0.9f),
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                            )
                        }
                    }

                    // Full-screen character center + subtitles + feedback
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 520.dp)
                            .align(Alignment.Center),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        LivingCharacterAvatar(
                            speaker = activePartner.speaker,
                            size = 180.dp,
                            mood = avatarMood,
                            onClick = {
                                ttsManager.speak(currentGerman, speaker = activePartner.speaker, slow = false)
                            }
                        )

                        val listeningPartial = (speechState as? SpeechUiState.Listening)?.partialText.orEmpty()
                        Text(
                            text = when {
                                isThinking -> "${activePartner.speaker.displayName} is thinking…"
                                isListening -> if (listeningPartial.isNotBlank()) "Hearing you… tap Stop to send" else "Listening… speak German now"
                                isSpeaking -> "${activePartner.speaker.displayName} is speaking…"
                                else -> "Tap the mic to reply in German"
                            },
                            style = MaterialTheme.typography.labelMedium,
                            color = Color.White.copy(alpha = 0.85f),
                            textAlign = TextAlign.Center
                        )

                        if (isListening && listeningPartial.isNotBlank()) {
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = Color(0xFF1E3A5F).copy(alpha = 0.9f),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("call_hearing_preview")
                            ) {
                                Text(
                                    text = "Hearing: \"$listeningPartial\"",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color.White,
                                    textAlign = TextAlign.Center,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                                )
                            }
                        } else if (!lastUserMessage.isNullOrBlank()) {
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = Color.White.copy(alpha = 0.14f),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("call_last_user_msg")
                            ) {
                                Text(
                                    text = "You: \"${lastUserMessage.orEmpty()}\"",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color.White.copy(alpha = 0.92f),
                                    textAlign = TextAlign.Center,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                                )
                            }
                        }

                        val displayedGerman = if (isThinking && streamingGermanDraft.isNotBlank()) {
                            streamingGermanDraft
                        } else {
                            currentGerman
                        }
                        Surface(
                            shape = RoundedCornerShape(18.dp),
                            color = Color.Black.copy(alpha = 0.56f),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("call_partner_reply_card")
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = displayedGerman,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.SemiBold,
                                    color = Color.White,
                                    textAlign = TextAlign.Center
                                )
                                if (showSubtitles && !isThinking && currentEnglish.isNotBlank()) {
                                    Text(
                                        text = currentEnglish,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = Color.White.copy(alpha = 0.78f),
                                        textAlign = TextAlign.Center
                                    )
                                }
                            }
                        }

                        if (!latestTip.isNullOrBlank()) {
                            val correctionText = latestTip.orEmpty()
                            val betterLine = latestBetterGerman
                            val isPerfect = correctionText.contains("Perfekt", ignoreCase = true) ||
                                correctionText.contains("Keine Korrektur", ignoreCase = true) ||
                                correctionText.contains("Great sentence", ignoreCase = true)
                            Surface(
                                shape = RoundedCornerShape(16.dp),
                                color = if (isPerfect) Color(0xFF14532D).copy(alpha = 0.92f)
                                else Color(0xFF1E293B).copy(alpha = 0.92f),
                                border = BorderStroke(
                                    1.dp,
                                    if (isPerfect) Color(0xFF4ADE80).copy(alpha = 0.55f)
                                    else Color(0xFFF59E0B).copy(alpha = 0.65f)
                                ),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("call_correction_card")
                            ) {
                                Column(
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Text(
                                        text = if (isPerfect) "Natural German" else "Don't say that — say this instead",
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = if (isPerfect) Color(0xFF86EFAC) else Color(0xFFFCD34D)
                                    )
                                    Text(
                                        text = correctionText,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = Color.White,
                                        textAlign = TextAlign.Center
                                    )
                                    if (!isPerfect && betterLine.isNotBlank()) {
                                        Surface(
                                            shape = RoundedCornerShape(12.dp),
                                            color = Color(0xFF0F766E).copy(alpha = 0.85f),
                                            modifier = Modifier.fillMaxWidth()
                                        ) {
                                            Row(
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .padding(start = 12.dp, end = 4.dp, top = 2.dp, bottom = 2.dp),
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.SpaceBetween
                                            ) {
                                                Text(
                                                    text = "\"$betterLine\"",
                                                    style = MaterialTheme.typography.bodyMedium,
                                                    fontWeight = FontWeight.SemiBold,
                                                    color = Color.White,
                                                    modifier = Modifier.weight(1f)
                                                )
                                                IconButton(
                                                    onClick = {
                                                        ttsManager.speak(
                                                            betterLine,
                                                            speaker = activePartner.speaker,
                                                            slow = true
                                                        )
                                                    },
                                                    modifier = Modifier.testTag("call_correction_listen_btn")
                                                ) {
                                                    Icon(
                                                        imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                                                        contentDescription = "Listen to corrected German sentence",
                                                        tint = Color.White
                                                    )
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        val currentStatus = callStatusNote
                        val pendingRetry = failedUserMessage
                        if (!currentStatus.isNullOrBlank() || (!isThinking && !pendingRetry.isNullOrBlank()) || remainingAiToday <= 0) {
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = Color(0xFF7C2D12).copy(alpha = 0.92f),
                                border = BorderStroke(1.dp, Color(0xFFFBBF24)),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("call_error_card")
                            ) {
                                Column(
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Text(
                                        text = when {
                                            remainingAiToday <= 0 -> "Daily AI limit reached (0/$dailyAiLimit). Come back tomorrow to continue live calls."
                                            !currentStatus.isNullOrBlank() -> currentStatus
                                            else -> "Message could not be sent."
                                        },
                                        style = MaterialTheme.typography.bodySmall,
                                        color = Color(0xFFFEF3C7),
                                        textAlign = TextAlign.Center
                                    )
                                    if (!isThinking && !pendingRetry.isNullOrBlank() && remainingAiToday > 0) {
                                        OutlinedButton(
                                            onClick = { sendUserUtterance(pendingRetry) },
                                            modifier = Modifier
                                                .height(48.dp)
                                                .testTag("call_retry_btn"),
                                            border = BorderStroke(1.dp, Color(0xFFFDE68A))
                                        ) {
                                            Text("Retry Send", color = Color(0xFFFDE68A))
                                        }
                                    }
                                }
                            }
                        }

                        if (isThinking) {
                            CircularProgressIndicator(
                                color = Color.White,
                                strokeWidth = 2.5.dp,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                    }

                    // Bottom call control bar (48dp+ touch targets)
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .align(Alignment.BottomCenter)
                            .padding(bottom = 12.dp),
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(
                            onClick = { showSubtitles = !showSubtitles },
                            modifier = Modifier
                                .size(52.dp)
                                .clip(CircleShape)
                                .background(
                                    if (showSubtitles) Color.White.copy(alpha = 0.25f)
                                    else Color.Black.copy(alpha = 0.4f)
                                )
                                .testTag("call_toggle_cc")
                        ) {
                            Icon(Icons.Rounded.ClosedCaption, contentDescription = "Toggle subtitles", tint = Color.White)
                        }

                        IconButton(
                            onClick = {
                                ttsManager.speak(currentGerman, speaker = activePartner.speaker, slow = true)
                            },
                            modifier = Modifier
                                .size(52.dp)
                                .clip(CircleShape)
                                .background(Color.Black.copy(alpha = 0.4f))
                                .testTag("call_slow_replay")
                        ) {
                            Icon(Icons.Rounded.SlowMotionVideo, contentDescription = "Replay slowly", tint = Color.White)
                        }

                        // Primary Mic Button
                        IconButton(
                            onClick = {
                                if (isListening) {
                                    speechRecognizer.stopListening()
                                } else {
                                    val hasPerm = ContextCompat.checkSelfPermission(
                                        context,
                                        Manifest.permission.RECORD_AUDIO
                                    ) == PackageManager.PERMISSION_GRANTED
                                    if (hasPerm) {
                                        beginMicListening()
                                    } else {
                                        ttsManager.stop()
                                        micPermissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
                                    }
                                }
                            },
                            enabled = !isThinking && remainingAiToday > 0,
                            modifier = Modifier
                                .size(66.dp)
                                .clip(CircleShape)
                                .background(
                                    if (isListening) Color(0xFFF59E0B) else MaterialTheme.colorScheme.primary
                                )
                                .testTag("call_mic_btn")
                        ) {
                            Icon(
                                imageVector = if (isListening) Icons.Rounded.Stop else Icons.Rounded.Mic,
                                contentDescription = if (isListening) "Stop listening" else "Speak German",
                                tint = Color.White,
                                modifier = Modifier.size(30.dp)
                            )
                        }

                        IconButton(
                            onClick = { showTypeDialog = true },
                            enabled = !isThinking && remainingAiToday > 0,
                            modifier = Modifier
                                .size(52.dp)
                                .clip(CircleShape)
                                .background(Color.Black.copy(alpha = 0.4f))
                                .testTag("call_type_btn")
                        ) {
                            Icon(Icons.Rounded.Keyboard, contentDescription = "Type reply instead", tint = Color.White)
                        }

                        // Hang up
                        IconButton(
                            onClick = { endCall() },
                            modifier = Modifier
                                .size(56.dp)
                                .clip(CircleShape)
                                .background(Color(0xFFDC2626))
                                .testTag("call_end_btn")
                        ) {
                            Icon(Icons.Rounded.CallEnd, contentDescription = "End call", tint = Color.White)
                        }
                    }
                }
            }

            CallPhase.SUMMARY -> {
                val elapsedSec = (MAX_CALL_SECONDS - secondsLeft).coerceAtLeast(0)
                val elapsedStr = String.format(Locale.US, "%02d:%02d", elapsedSec / 60, elapsedSec % 60)

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(MaterialTheme.colorScheme.background)
                        .windowInsetsPadding(WindowInsets.safeDrawing)
                        .padding(20.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Card(
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 500.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(22.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            LivingCharacterAvatar(
                                speaker = activePartner.speaker,
                                size = 84.dp,
                                mood = CharacterMood.CELEBRATING
                            )
                            Text(
                                text = "Call Ended",
                                style = MaterialTheme.typography.headlineSmall,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "You spoke $userTurns turn(s) with ${activePartner.speaker.displayName} • Duration $elapsedStr",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                textAlign = TextAlign.Center
                            )
                            if (tipsCollected.isNotEmpty()) {
                                Surface(
                                    shape = RoundedCornerShape(14.dp),
                                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column(
                                        modifier = Modifier.padding(12.dp),
                                        verticalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Text(
                                            text = "Feedback Notes",
                                            style = MaterialTheme.typography.labelLarge
                                        )
                                        tipsCollected.takeLast(4).forEach { tip ->
                                            Text(
                                                text = "• $tip",
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.onPrimaryContainer
                                            )
                                        }
                                    }
                                }
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                OutlinedButton(
                                    onClick = { phase = CallPhase.PICKER },
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(48.dp)
                                ) {
                                    Text("All Contacts")
                                }
                                Button(
                                    onClick = { startCall(activePartner) },
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(48.dp)
                                ) {
                                    Text("Call Again")
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    if (showTypeDialog) {
        AlertDialog(
            onDismissRequest = { showTypeDialog = false },
            title = { Text("Type Your German Reply") },
            text = {
                OutlinedTextField(
                    value = typedDraft,
                    onValueChange = { typedDraft = it },
                    placeholder = { Text("Hallo, mir geht es gut!") },
                    singleLine = false,
                    maxLines = 3,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("call_type_input")
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        val txt = typedDraft.trim()
                        typedDraft = ""
                        showTypeDialog = false
                        sendUserUtterance(txt)
                    },
                    enabled = typedDraft.isNotBlank()
                ) {
                    Icon(Icons.AutoMirrored.Rounded.Send, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Send")
                }
            },
            dismissButton = {
                TextButton(onClick = { showTypeDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }
}
