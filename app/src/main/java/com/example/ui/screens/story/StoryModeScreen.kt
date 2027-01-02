package com.example.ui.screens.story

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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.SlowMotionVideo
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.Translate
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.audio.GermanSpeechRecognizer
import com.example.audio.GermanTtsManager
import com.example.audio.SpeechUiState
import com.example.data.course.StoryAdventure
import com.example.data.course.StoryChoice
import com.example.data.course.StoryModeData
import com.example.data.course.StoryNode
import com.example.ui.components.CharacterMood
import com.example.ui.components.LivingCharacterAvatar
import com.example.ui.components.speakerAccentColor
import com.example.ui.theme.LocalSemanticColors
import android.util.Log
import com.google.firebase.Firebase
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.QuotaExceededException
import com.google.firebase.ai.type.RequestTimeoutException
import com.google.firebase.ai.type.ThinkingLevel
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeout

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StoryModeScreen(
    ttsManager: GermanTtsManager,
    speechRecognizer: GermanSpeechRecognizer,
    remainingAiToday: Int,
    dailyAiLimit: Int,
    onAiTurnUsed: () -> Unit,
    onAwardXp: (Int, String) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    var activeAdventure by remember { mutableStateOf<StoryAdventure?>(null) }
    var currentNodeId by remember { mutableStateOf("") }
    var showEnglish by remember { mutableStateOf(true) }
    var lastSpoken by remember { mutableStateOf<String?>(null) }
    var feedbackNote by remember { mutableStateOf<String?>(null) }
    var aiCustomReply by remember { mutableStateOf<Pair<String, String>?>(null) }
    var aiBusy by remember { mutableStateOf(false) }
    var awardedEndingFor by remember { mutableStateOf<String?>(null) }
    val transcriptLog = remember { mutableStateListOf<Pair<String, String>>() }

    val speechState by speechRecognizer.state.collectAsStateWithLifecycle()
    val isSpeaking by ttsManager.isSpeaking.collectAsStateWithLifecycle()
    val activeSpeaker by ttsManager.activeSpeaker.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    val currentAdventure = activeAdventure
    val currentNode: StoryNode? = currentAdventure?.nodes?.get(currentNodeId)

    BackHandler {
        if (activeAdventure != null) {
            ttsManager.stop()
            speechRecognizer.stopListening()
            activeAdventure = null
        } else {
            onBack()
        }
    }

    fun startAdventure(adv: StoryAdventure) {
        activeAdventure = adv
        currentNodeId = adv.startNodeId
        lastSpoken = null
        feedbackNote = null
        aiCustomReply = null
        awardedEndingFor = null
        transcriptLog.clear()
    }

    fun advanceTo(choice: StoryChoice, spokenDisplay: String? = null) {
        val adv = activeAdventure ?: return
        val next = adv.nodes[choice.nextNodeId] ?: return
        transcriptLog.add("You" to (spokenDisplay ?: choice.german))
        lastSpoken = null
        aiCustomReply = null
        feedbackNote = "Great reply! Story continues…"
        currentNodeId = next.id
        onAwardXp(choice.xpReward, "+${choice.xpReward} XP")
        if (next.isEnding && awardedEndingFor != adv.id) {
            awardedEndingFor = adv.id
            onAwardXp(30, "Story complete! +30 bonus XP")
        }
    }

    fun continueWithGemini(spoken: String) {
        val node = currentNode ?: return
        if (remainingAiToday <= 0 || aiBusy) {
            feedbackNote = "Daily AI limit reached ($remainingAiToday/$dailyAiLimit). Tap a reply choice below to continue!"
            return
        }
        aiBusy = true
        feedbackNote = "Asking ${node.speaker.displayName} to improvise…"
        val sysPrompt = content {
            text(
                "You are ${node.speaker.displayName} in a German Story Mode lesson. " +
                    "Reply naturally in 1–2 short German sentences, then on a new line write 'English: ' with a simple English translation."
            )
        }
        val prompt = "Current scene: ${node.germanLine}\nLearner replied by speaking: $spoken"

        scope.launch {
            try {
                suspend fun ask(modelName: String, level: ThinkingLevel, timeoutMs: Long): String {
                    val model = Firebase.ai.generativeModel(
                        modelName = modelName,
                        generationConfig = generationConfig {
                            thinkingConfig = thinkingConfig { thinkingLevel = level }
                            maxOutputTokens = 1024
                        },
                        systemInstruction = sysPrompt
                    )
                    return withTimeout(timeoutMs) {
                        val buf = StringBuilder()
                        model.generateContentStream(prompt).collect { chunk ->
                            val d = chunk.text
                            if (!d.isNullOrEmpty()) buf.append(d)
                        }
                        buf.toString().trim()
                    }
                }

                val raw = try {
                    ask("gemini-4-hydrogen", ThinkingLevel.LOW, 12_000L)
                } catch (e: TimeoutCancellationException) {
                    currentCoroutineContext().ensureActive()
                    ask("gemini-3.5-flash-lite", ThinkingLevel.MINIMAL, 20_000L)
                } catch (e: CancellationException) {
                    throw e
                } catch (e: Exception) {
                    val m = e.message.orEmpty().lowercase()
                    if (e !is RequestTimeoutException && e !is QuotaExceededException &&
                        "429" !in m && "503" !in m && "504" !in m
                    ) throw e
                    ask("gemini-3.5-flash-lite", ThinkingLevel.MINIMAL, 20_000L)
                }

                if (raw.isBlank()) throw IllegalStateException("AI returned an empty reply.")
                val parts = raw.split("English:", ignoreCase = true, limit = 2)
                val germanPart = parts.getOrNull(0)?.trim().orEmpty().ifBlank { raw.trim() }
                val engPart = parts.getOrNull(1)?.trim().orEmpty()
                onAiTurnUsed()
                aiCustomReply = germanPart to engPart
                transcriptLog.add("You" to spoken)
                feedbackNote = "${node.speaker.displayName} improvised a reply!"
                ttsManager.speak(germanPart, speaker = node.speaker, slow = false)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e("StoryModeScreen", "Story AI reply failed", e)
                val detail = e.localizedMessage?.take(120)?.takeIf { it.isNotBlank() } ?: "AI unavailable"
                feedbackNote = "$detail — tap a suggested German reply to continue!"
            } finally {
                aiBusy = false
            }
        }
    }

    // Stop audio & mic safely if user leaves StoryModeScreen
    DisposableEffect(Unit) {
        onDispose {
            ttsManager.stop()
            speechRecognizer.cancelListening()
        }
    }

    // Auto-speak the scene line when entering a new story node
    LaunchedEffect(currentNode?.id) {
        val node = currentNode ?: return@LaunchedEffect
        ttsManager.speak(node.germanLine, speaker = node.speaker, slow = false)
    }

    // Handle live speech recognition result
    LaunchedEffect(speechState) {
        when (val s = speechState) {
            is SpeechUiState.Result -> {
                val spoken = s.transcript.trim()
                lastSpoken = spoken
                speechRecognizer.reset()
                val node = currentNode
                if (node != null && !node.isEnding) {
                    val matched = StoryModeData.matchChoice(spoken, node.choices)
                    if (matched != null) {
                        advanceTo(matched, spokenDisplay = spoken)
                    } else {
                        feedbackNote = "Heard: \"$spoken\". Tap AI Continue or pick a reply button below!"
                    }
                }
            }
            is SpeechUiState.Error -> {
                feedbackNote = s.messageRomanUrdu
                speechRecognizer.reset()
            }
            else -> Unit
        }
    }

    val micPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            ttsManager.stop()
            feedbackNote = null
            speechRecognizer.startListening()
        } else {
            feedbackNote = "Microphone permission denied — you can tap any German reply below to continue."
        }
    }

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
                        onClick = {
                            if (activeAdventure != null) {
                                ttsManager.stop()
                                speechRecognizer.stopListening()
                                activeAdventure = null
                            } else {
                                onBack()
                            }
                        },
                        modifier = Modifier.testTag("story_back_btn")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = "Go back"
                        )
                    }
                },
                title = {
                    Column {
                        Text(
                            text = currentAdventure?.title ?: "Story Mode",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = if (currentAdventure != null) {
                                "Speak German to continue the story"
                            } else {
                                "3 interactive adventures • Voice + tap fallback"
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                actions = {
                    if (currentNode != null) {
                        IconButton(
                            onClick = { showEnglish = !showEnglish },
                            modifier = Modifier.testTag("story_toggle_english")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Translate,
                                contentDescription = "Toggle English subtitles",
                                tint = if (showEnglish) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        IconButton(
                            onClick = { currentAdventure?.let { startAdventure(it) } },
                            modifier = Modifier.testTag("story_restart_btn")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Refresh,
                                contentDescription = "Restart story"
                            )
                        }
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
            AnimatedContent(
                targetState = currentNode,
                label = "story_stage"
            ) { node ->
                if (node == null || currentAdventure == null) {
                    // Story Picker List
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
                                        imageVector = Icons.Rounded.MenuBook,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary
                                    )
                                    Spacer(modifier = Modifier.width(10.dp))
                                    Text(
                                        text = "Characters talk to you in German. Reply by speaking into the mic — or tap a sentence if you're in a quiet place!",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onPrimaryContainer
                                    )
                                }
                            }
                        }

                        items(StoryModeData.adventures, key = { it.id }) { adv ->
                            val accent = speakerAccentColor(adv.coverSpeaker)
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(22.dp))
                                    .clickable { startAdventure(adv) }
                                    .testTag("story_card_${adv.id}"),
                                shape = RoundedCornerShape(22.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                            ) {
                                Row(
                                    modifier = Modifier.padding(16.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    LivingCharacterAvatar(
                                        speaker = adv.coverSpeaker,
                                        size = 58.dp,
                                        mood = CharacterMood.IDLE
                                    )
                                    Spacer(modifier = Modifier.width(12.dp))
                                    Column(modifier = Modifier.weight(1f)) {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                                        ) {
                                            Surface(
                                                shape = RoundedCornerShape(999.dp),
                                                color = accent.copy(alpha = 0.14f)
                                            ) {
                                                Text(
                                                    text = adv.levelTag,
                                                    style = MaterialTheme.typography.labelSmall,
                                                    color = accent,
                                                    fontWeight = FontWeight.Bold,
                                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                                )
                                            }
                                            Text(
                                                text = "${adv.nodes.size} scenes",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Text(
                                            text = adv.title,
                                            style = MaterialTheme.typography.titleMedium,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Text(
                                            text = adv.subtitle,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            }
                        }
                    }
                } else {
                    // Active Story Scene Stage
                    val isListening = speechState is SpeechUiState.Listening
                    val semantic = LocalSemanticColors.current
                    val accent = speakerAccentColor(node.speaker)
                    val displayGerman = aiCustomReply?.first ?: node.germanLine
                    val displayEnglish = aiCustomReply?.second?.ifBlank { node.englishLine } ?: node.englishLine
                    val avatarMood = when {
                        node.isEnding -> CharacterMood.CELEBRATING
                        aiBusy -> CharacterMood.THINKING
                        isSpeaking && activeSpeaker == node.speaker -> CharacterMood.SPEAKING
                        isListening -> CharacterMood.THINKING
                        else -> CharacterMood.IDLE
                    }

                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .widthIn(max = 640.dp)
                            .verticalScroll(rememberScrollState())
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Surface(
                            shape = RoundedCornerShape(999.dp),
                            color = if (node.isEnding) semantic.successContainer else accent.copy(alpha = 0.14f)
                        ) {
                            Text(
                                text = node.sceneBadge,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = if (node.isEnding) semantic.success else accent,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                            )
                        }

                        // Character stage card
                        Card(
                            shape = RoundedCornerShape(24.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            border = BorderStroke(1.5.dp, accent.copy(alpha = 0.4f))
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(20.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                LivingCharacterAvatar(
                                    speaker = node.speaker,
                                    size = 96.dp,
                                    mood = avatarMood,
                                    onClick = {
                                        ttsManager.speak(displayGerman, speaker = node.speaker, slow = false)
                                    }
                                )
                                Text(
                                    text = "${node.speaker.displayName} • ${node.speaker.roleRomanUrdu}",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = accent
                                )
                                Text(
                                    text = "“$displayGerman”",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.SemiBold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                if (showEnglish) {
                                    Text(
                                        text = displayEnglish,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    OutlinedButton(
                                        onClick = {
                                            if (isSpeaking) ttsManager.stop()
                                            else ttsManager.speak(displayGerman, speaker = node.speaker, slow = false)
                                        },
                                        modifier = Modifier
                                            .height(48.dp)
                                            .testTag("story_play_btn"),
                                        shape = RoundedCornerShape(12.dp)
                                    ) {
                                        Icon(
                                            if (isSpeaking) Icons.Rounded.Stop else Icons.Rounded.PlayArrow,
                                            contentDescription = null,
                                            modifier = Modifier.size(18.dp)
                                        )
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text(if (isSpeaking) "Stop" else "Listen")
                                    }
                                    OutlinedButton(
                                        onClick = {
                                            ttsManager.speak(displayGerman, speaker = node.speaker, slow = true)
                                        },
                                        modifier = Modifier
                                            .height(48.dp)
                                            .testTag("story_slow_btn"),
                                        shape = RoundedCornerShape(12.dp)
                                    ) {
                                        Icon(
                                            Icons.Rounded.SlowMotionVideo,
                                            contentDescription = null,
                                            modifier = Modifier.size(18.dp)
                                        )
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text("Slow")
                                    }
                                }
                            }
                        }

                        Text(
                            text = node.narrationNote,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        if (!feedbackNote.isNullOrBlank()) {
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.7f),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.padding(12.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    if (aiBusy) {
                                        CircularProgressIndicator(modifier = Modifier.size(16.dp), strokeWidth = 2.dp)
                                    }
                                    Text(
                                        text = feedbackNote.orEmpty(),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSecondaryContainer
                                    )
                                }
                            }
                        }

                        if (node.isEnding) {
                            Card(
                                shape = RoundedCornerShape(20.dp),
                                colors = CardDefaults.cardColors(containerColor = semantic.successContainer),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(
                                    modifier = Modifier.padding(16.dp),
                                    verticalArrangement = Arrangement.spacedBy(10.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Icon(
                                        Icons.Rounded.CheckCircle,
                                        contentDescription = null,
                                        tint = semantic.success,
                                        modifier = Modifier.size(34.dp)
                                    )
                                    Text(
                                        text = "Adventure Complete! (+30 XP)",
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = semantic.success
                                    )
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        OutlinedButton(
                                            onClick = { startAdventure(currentAdventure) },
                                            modifier = Modifier
                                                .weight(1f)
                                                .height(48.dp)
                                        ) {
                                            Text("Replay")
                                        }
                                        Button(
                                            onClick = { activeAdventure = null },
                                            modifier = Modifier
                                                .weight(1f)
                                                .height(48.dp)
                                        ) {
                                            Text("More Stories")
                                        }
                                    }
                                }
                            }
                        } else {
                            // Big Speak-to-Continue button
                            Button(
                                onClick = {
                                    if (isListening) {
                                        speechRecognizer.stopListening()
                                    } else {
                                        val hasPerm = ContextCompat.checkSelfPermission(
                                            context,
                                            Manifest.permission.RECORD_AUDIO
                                        ) == PackageManager.PERMISSION_GRANTED
                                        if (hasPerm) {
                                            ttsManager.stop()
                                            feedbackNote = "Listening in German…"
                                            speechRecognizer.startListening()
                                        } else {
                                            micPermissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
                                        }
                                    }
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(54.dp)
                                    .testTag("story_mic_btn"),
                                shape = RoundedCornerShape(16.dp)
                            ) {
                                Icon(
                                    imageVector = if (isListening) Icons.Rounded.Stop else Icons.Rounded.Mic,
                                    contentDescription = null
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = if (isListening) "Listening… Tap to Stop" else "Speak Your German Reply",
                                    style = MaterialTheme.typography.labelLarge
                                )
                            }

                            // Optional Gemini improvisation if learner spoke something off-script
                            if (!lastSpoken.isNullOrBlank()) {
                                OutlinedButton(
                                    onClick = { continueWithGemini(lastSpoken.orEmpty()) },
                                    enabled = !aiBusy && remainingAiToday > 0,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(48.dp)
                                        .testTag("story_ai_continue_btn"),
                                    shape = RoundedCornerShape(14.dp)
                                ) {
                                    Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("AI Continue ($remainingAiToday/$dailyAiLimit left)")
                                }
                            }

                            // Branching reply cards (say one of these OR tap!)
                            Text(
                                text = "Say (or tap) a reply to continue:",
                                style = MaterialTheme.typography.labelLarge
                            )
                            node.choices.forEach { choice ->
                                Surface(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(16.dp))
                                        .clickable { advanceTo(choice) }
                                        .testTag("story_choice_${choice.id}"),
                                    shape = RoundedCornerShape(16.dp),
                                    color = MaterialTheme.colorScheme.surface,
                                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.45f))
                                ) {
                                    Column(modifier = Modifier.padding(14.dp)) {
                                        Text(
                                            text = choice.german,
                                            style = MaterialTheme.typography.bodyMedium,
                                            fontWeight = FontWeight.SemiBold,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                        if (showEnglish) {
                                            Text(
                                                text = choice.english,
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        if (transcriptLog.isNotEmpty()) {
                            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(
                                    text = "Your Replies",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                transcriptLog.takeLast(4).forEach { (_, line) ->
                                    Text(
                                        text = "• $line",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))
                    }
                }
            }
        }
    }
}
