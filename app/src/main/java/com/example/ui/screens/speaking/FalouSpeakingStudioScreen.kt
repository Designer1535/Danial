package com.example.ui.screens.speaking

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.RecordVoiceOver
import androidx.compose.material.icons.rounded.Repeat
import androidx.compose.material.icons.rounded.TipsAndUpdates
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.audio.GermanSpeechRecognizer
import com.example.audio.GermanTtsManager
import com.example.audio.SpeechUiState
import com.example.data.speaking.FalouSpeakingData
import com.example.data.speaking.PronunciationResult
import com.example.data.speaking.SpeakingScenario
import com.example.ui.components.CharacterAvatar
import com.example.ui.components.ChunkyButton
import com.example.ui.theme.AmberSecondaryLight
import com.example.ui.theme.AmberSecondaryLipLight
import com.example.ui.theme.DuoGold
import com.example.ui.theme.DuoPurple
import com.example.ui.theme.TealPrimaryLight
import com.example.ui.theme.TealPrimaryLipLight

private enum class SpeakingTab(val label: String) {
    DIALOGUES("Dialogues"),
    SOUND_LAB("Sound Lab"),
    SHADOWING("Shadowing")
}

@Composable
fun FalouSpeakingStudioScreen(
    ttsManager: GermanTtsManager,
    speechRecognizer: GermanSpeechRecognizer,
    onAwardXp: (Int, String?) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val speechState by speechRecognizer.state.collectAsStateWithLifecycle()

    var selectedTab by remember { mutableStateOf(SpeakingTab.DIALOGUES) }
    var activeScenario by remember { mutableStateOf<SpeakingScenario?>(null) }
    var activeTurnIndex by remember { mutableIntStateOf(0) }
    var activeSoundIndex by remember { mutableIntStateOf(0) }
    var activeShadowIndex by remember { mutableIntStateOf(0) }

    var currentResult by remember { mutableStateOf<PronunciationResult?>(null) }
    var lastTranscript by remember { mutableStateOf("") }
    var micPermissionDenied by remember { mutableStateOf(false) }

    val scoredHistory = remember { mutableStateListOf<Int>() }
    val rewardedKeys = remember { mutableStateListOf<String>() }
    var sessionXp by remember { mutableIntStateOf(0) }
    var scenarioCompleted by remember { mutableStateOf(false) }

    val micPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        micPermissionDenied = !granted
        if (granted) {
            ttsManager.stop()
            speechRecognizer.startListening()
        }
    }

    fun clearAttempt() {
        currentResult = null
        lastTranscript = ""
        speechRecognizer.reset()
    }

    fun currentTargetKeyAndGerman(): Pair<String, String>? {
        return when {
            activeScenario != null -> {
                val sc = activeScenario ?: return null
                val turn = sc.turns.getOrNull(activeTurnIndex) ?: return null
                "dlg_${sc.id}_$activeTurnIndex" to turn.userTargetGerman
            }
            selectedTab == SpeakingTab.SOUND_LAB -> {
                val item = FalouSpeakingData.soundLabItems[activeSoundIndex]
                "snd_${item.id}" to item.targetPhrase
            }
            selectedTab == SpeakingTab.SHADOWING -> {
                val item = FalouSpeakingData.shadowingPhrases[activeShadowIndex]
                "shd_${item.id}" to item.german
            }
            else -> null
        }
    }

    fun evaluateAttempt(spokenText: String) {
        val (key, target) = currentTargetKeyAndGerman() ?: return
        val res = FalouSpeakingData.scorePronunciation(target, spokenText)
        currentResult = res
        lastTranscript = spokenText.trim()
        scoredHistory.add(res.scorePercent)

        if (res.scorePercent >= 70 && key !in rewardedKeys) {
            rewardedKeys.add(key)
            sessionXp += 10
            onAwardXp(10, "Clear German speaking (${res.scorePercent}%)! +10 XP")
        }
    }

    LaunchedEffect(speechState) {
        val st = speechState
        if (st is SpeechUiState.Result && st.transcript.isNotBlank()) {
            evaluateAttempt(st.transcript)
        }
    }

    fun onMicTap() {
        if (speechState is SpeechUiState.Listening) {
            speechRecognizer.stopListening()
            return
        }
        val granted = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.RECORD_AUDIO
        ) == PackageManager.PERMISSION_GRANTED
        if (granted) {
            micPermissionDenied = false
            ttsManager.stop()
            speechRecognizer.startListening()
        } else {
            micPermissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
        }
    }

    BackHandler {
        ttsManager.stop()
        speechRecognizer.destroy()
        if (activeScenario != null) {
            activeScenario = null
            scenarioCompleted = false
            clearAttempt()
        } else {
            onBack()
        }
    }

    DisposableEffect(Unit) {
        onDispose {
            ttsManager.stop()
            speechRecognizer.destroy()
        }
    }

    val avgScore = if (scoredHistory.isEmpty()) 0 else scoredHistory.average().toInt()

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .windowInsetsPadding(WindowInsets.safeDrawing)
            .testTag("speaking_studio_screen")
    ) {
        // Top Header Bar
        Surface(
            color = MaterialTheme.colorScheme.surface,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = {
                            ttsManager.stop()
                            speechRecognizer.reset()
                            if (activeScenario != null) {
                                activeScenario = null
                                scenarioCompleted = false
                                clearAttempt()
                            } else {
                                onBack()
                            }
                        },
                        modifier = Modifier.testTag("speaking_back_btn")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = activeScenario?.title ?: "Speaking Studio",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.ExtraBold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = activeScenario?.let {
                                "Real-life dialogue • Turn ${activeTurnIndex + 1}/${it.turns.size}"
                            } ?: "Dialogues, Sound Lab & live word-by-word mic scoring",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(2.dp)
                        .background(MaterialTheme.colorScheme.outlineVariant)
                )
            }
        }

        if (activeScenario != null) {
            val sc = activeScenario!!
            val turn = sc.turns[activeTurnIndex.coerceIn(0, sc.turns.lastIndex)]
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 600.dp)
                    .align(Alignment.CenterHorizontally)
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                SpeakingStatsStrip(
                    linesPracticed = scoredHistory.size,
                    averageScore = avgScore,
                    xpEarned = sessionXp
                )

                LinearProgressIndicator(
                    progress = { (activeTurnIndex + 1f) / sc.turns.size.toFloat() },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(10.dp)
                        .clip(RoundedCornerShape(999.dp)),
                    color = TealPrimaryLight,
                    trackColor = MaterialTheme.colorScheme.surfaceVariant
                )

                if (scenarioCompleted) {
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("scenario_complete_card"),
                        shape = RoundedCornerShape(20.dp),
                        color = MaterialTheme.colorScheme.primaryContainer,
                        border = BorderStroke(2.dp, TealPrimaryLipLight)
                    ) {
                        Column(
                            modifier = Modifier.padding(20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.RecordVoiceOver,
                                contentDescription = null,
                                tint = TealPrimaryLipLight,
                                modifier = Modifier.size(44.dp)
                            )
                            Text(
                                text = "Scenario Complete!",
                                style = MaterialTheme.typography.headlineSmall,
                                fontWeight = FontWeight.ExtraBold,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                            Text(
                                text = "You completed \"${sc.title}\". Keep speaking out loud every day to build real confidence.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                            ChunkyButton(
                                text = "BACK TO DIALOGUES",
                                onClick = {
                                    activeScenario = null
                                    scenarioCompleted = false
                                    clearAttempt()
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("scenario_done_back_btn")
                            )
                        }
                    }
                } else {
                    // Partner prompt bubble
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(2.dp, MaterialTheme.colorScheme.outline),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                CharacterAvatar(speaker = turn.partnerSpeaker, size = 44.dp)
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = turn.partnerSpeaker.displayName,
                                        style = MaterialTheme.typography.labelLarge,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = AmberSecondaryLight
                                    )
                                    Text(
                                        text = turn.partnerGerman,
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = turn.partnerEnglish,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                IconButton(
                                    onClick = {
                                        ttsManager.speak(turn.partnerGerman, speaker = turn.partnerSpeaker, slow = false)
                                    },
                                    modifier = Modifier.testTag("partner_speak_btn")
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.VolumeUp,
                                        contentDescription = "Play partner line",
                                        tint = AmberSecondaryLight
                                    )
                                }
                            }
                        }
                    }

                    // User target sentence card
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = MaterialTheme.colorScheme.secondaryContainer,
                        border = BorderStroke(2.dp, AmberSecondaryLight.copy(alpha = 0.45f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = "YOUR TURN — SAY THIS OUT LOUD",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.ExtraBold,
                                color = AmberSecondaryLipLight
                            )
                            Text(
                                text = turn.userTargetGerman,
                                style = MaterialTheme.typography.headlineSmall,
                                fontWeight = FontWeight.ExtraBold,
                                color = MaterialTheme.colorScheme.onSecondaryContainer
                            )
                            Text(
                                text = turn.userEnglishMeaning,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.85f)
                            )
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.TipsAndUpdates,
                                    contentDescription = null,
                                    tint = DuoGold,
                                    modifier = Modifier.size(16.dp)
                                )
                                Text(
                                    text = turn.pronunciationTip,
                                    style = MaterialTheme.typography.bodySmall,
                                    fontWeight = FontWeight.Medium,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer
                                )
                            }
                            AudioPlaybackRow(
                                onPlayNormal = {
                                    ttsManager.speak(turn.userTargetGerman, speaker = turn.partnerSpeaker, slow = false)
                                },
                                onPlaySlow = {
                                    ttsManager.speak(turn.userTargetGerman, speaker = turn.partnerSpeaker, slow = true)
                                }
                            )
                        }
                    }

                    SpeakingMicAndScorerPanel(
                        targetGerman = turn.userTargetGerman,
                        speechState = speechState,
                        micPermissionDenied = micPermissionDenied,
                        result = currentResult,
                        lastTranscript = lastTranscript,
                        onMicClick = ::onMicTap,
                        onSubmitTypedText = ::evaluateAttempt,
                        onRetry = ::clearAttempt
                    )

                    val isLastTurn = activeTurnIndex >= sc.turns.lastIndex
                    ChunkyButton(
                        text = if (isLastTurn) "FINISH SCENARIO (+25 XP)" else "NEXT LINE",
                        onClick = {
                            clearAttempt()
                            if (isLastTurn) {
                                val doneKey = "done_${sc.id}"
                                if (doneKey !in rewardedKeys) {
                                    rewardedKeys.add(doneKey)
                                    sessionXp += 25
                                    onAwardXp(25, "Finished \"${sc.title}\"! +25 XP")
                                }
                                scenarioCompleted = true
                            } else {
                                activeTurnIndex++
                            }
                        },
                        containerColor = if (isLastTurn) TealPrimaryLight else AmberSecondaryLight,
                        lipColor = if (isLastTurn) TealPrimaryLipLight else AmberSecondaryLipLight,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("speaking_next_turn_btn")
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        } else {
            // Tabs Header
            TabRow(
                selectedTabIndex = selectedTab.ordinal,
                containerColor = MaterialTheme.colorScheme.surface
            ) {
                SpeakingTab.entries.forEach { tab ->
                    Tab(
                        selected = selectedTab == tab,
                        onClick = {
                            selectedTab = tab
                            clearAttempt()
                        },
                        text = {
                            Text(
                                text = tab.label,
                                fontWeight = if (selectedTab == tab) FontWeight.ExtraBold else FontWeight.Medium
                            )
                        },
                        modifier = Modifier.testTag("speaking_tab_${tab.name.lowercase()}")
                    )
                }
            }

            when (selectedTab) {
                SpeakingTab.DIALOGUES -> {
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxSize()
                            .widthIn(max = 600.dp)
                            .align(Alignment.CenterHorizontally),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        item(key = "stats") {
                            SpeakingStatsStrip(
                                linesPracticed = scoredHistory.size,
                                averageScore = avgScore,
                                xpEarned = sessionXp
                            )
                        }
                        items(FalouSpeakingData.scenarios, key = { it.id }) { sc ->
                            val isDone = "done_${sc.id}" in rewardedKeys
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(18.dp))
                                    .clickable {
                                        activeScenario = sc
                                        activeTurnIndex = 0
                                        scenarioCompleted = false
                                        clearAttempt()
                                    }
                                    .testTag("scenario_card_${sc.id}"),
                                shape = RoundedCornerShape(18.dp),
                                color = MaterialTheme.colorScheme.surface,
                                border = BorderStroke(
                                    width = 2.dp,
                                    color = if (isDone) TealPrimaryLight else MaterialTheme.colorScheme.outline
                                )
                            ) {
                                Row(
                                    modifier = Modifier.padding(14.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    CharacterAvatar(speaker = sc.partnerSpeaker, size = 48.dp)
                                    Column(modifier = Modifier.weight(1f)) {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                                        ) {
                                            Surface(
                                                shape = RoundedCornerShape(8.dp),
                                                color = when (sc.levelTag) {
                                                    "A1" -> TealPrimaryLight.copy(alpha = 0.18f)
                                                    "A2" -> AmberSecondaryLight.copy(alpha = 0.18f)
                                                    else -> DuoPurple.copy(alpha = 0.2f)
                                                }
                                            ) {
                                                Text(
                                                    text = sc.levelTag,
                                                    style = MaterialTheme.typography.labelSmall,
                                                    fontWeight = FontWeight.ExtraBold,
                                                    color = MaterialTheme.colorScheme.onSurface,
                                                    modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                                                )
                                            }
                                            Text(
                                                text = if (isDone) "Completed ✓" else "${sc.turns.size} spoken turns",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = if (isDone) TealPrimaryLipLight else MaterialTheme.colorScheme.onSurfaceVariant,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                        Spacer(modifier = Modifier.height(2.dp))
                                        Text(
                                            text = sc.title,
                                            style = MaterialTheme.typography.titleMedium,
                                            fontWeight = FontWeight.ExtraBold
                                        )
                                        Text(
                                            text = sc.subtitle,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                        contentDescription = "Start ${sc.title}",
                                        tint = TealPrimaryLight
                                    )
                                }
                            }
                        }
                        item(key = "pad") { Spacer(modifier = Modifier.height(16.dp)) }
                    }
                }

                SpeakingTab.SOUND_LAB -> {
                    val items = FalouSpeakingData.soundLabItems
                    val sound = items[activeSoundIndex.coerceIn(0, items.lastIndex)]
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .widthIn(max = 600.dp)
                            .align(Alignment.CenterHorizontally)
                            .verticalScroll(rememberScrollState())
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        SpeakingStatsStrip(
                            linesPracticed = scoredHistory.size,
                            averageScore = avgScore,
                            xpEarned = sessionXp
                        )
                        Surface(
                            shape = RoundedCornerShape(20.dp),
                            color = MaterialTheme.colorScheme.surface,
                            border = BorderStroke(2.dp, MaterialTheme.colorScheme.outline),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.GraphicEq,
                                        contentDescription = null,
                                        tint = DuoPurple,
                                        modifier = Modifier.size(26.dp)
                                    )
                                    Text(
                                        text = "${activeSoundIndex + 1}/${items.size} • ${sound.soundLabel}",
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.ExtraBold
                                    )
                                }
                                Text(
                                    text = sound.ruleSummary,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Surface(
                                    shape = RoundedCornerShape(14.dp),
                                    color = MaterialTheme.colorScheme.secondaryContainer,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column(
                                        modifier = Modifier.padding(14.dp),
                                        verticalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Text(
                                            text = sound.targetPhrase,
                                            style = MaterialTheme.typography.headlineSmall,
                                            fontWeight = FontWeight.ExtraBold,
                                            color = MaterialTheme.colorScheme.onSecondaryContainer
                                        )
                                        Text(
                                            text = sound.englishMeaning,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.85f)
                                        )
                                    }
                                }
                                Text(
                                    text = "Minimal pair: ${sound.contrastHint}",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = AmberSecondaryLipLight
                                )
                                Text(
                                    text = "Tip: ${sound.tip}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                AudioPlaybackRow(
                                    onPlayNormal = {
                                        ttsManager.speak(sound.targetPhrase, speaker = sound.speaker, slow = false)
                                    },
                                    onPlaySlow = {
                                        ttsManager.speak(sound.targetPhrase, speaker = sound.speaker, slow = true)
                                    }
                                )
                            }
                        }

                        SpeakingMicAndScorerPanel(
                            targetGerman = sound.targetPhrase,
                            speechState = speechState,
                            micPermissionDenied = micPermissionDenied,
                            result = currentResult,
                            lastTranscript = lastTranscript,
                            onMicClick = ::onMicTap,
                            onSubmitTypedText = ::evaluateAttempt,
                            onRetry = ::clearAttempt
                        )

                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            ChunkyButton(
                                text = "PREV",
                                onClick = {
                                    clearAttempt()
                                    activeSoundIndex = (activeSoundIndex - 1 + items.size) % items.size
                                },
                                containerColor = MaterialTheme.colorScheme.surfaceVariant,
                                lipColor = MaterialTheme.colorScheme.outline,
                                contentColor = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("sound_prev_btn")
                            )
                            ChunkyButton(
                                text = "NEXT SOUND",
                                onClick = {
                                    clearAttempt()
                                    activeSoundIndex = (activeSoundIndex + 1) % items.size
                                },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("sound_next_btn")
                            )
                        }
                        Spacer(modifier = Modifier.height(16.dp))
                    }
                }

                SpeakingTab.SHADOWING -> {
                    val phrases = FalouSpeakingData.shadowingPhrases
                    val phrase = phrases[activeShadowIndex.coerceIn(0, phrases.lastIndex)]
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .widthIn(max = 600.dp)
                            .align(Alignment.CenterHorizontally)
                            .verticalScroll(rememberScrollState())
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        SpeakingStatsStrip(
                            linesPracticed = scoredHistory.size,
                            averageScore = avgScore,
                            xpEarned = sessionXp
                        )
                        Surface(
                            shape = RoundedCornerShape(20.dp),
                            color = MaterialTheme.colorScheme.surface,
                            border = BorderStroke(2.dp, MaterialTheme.colorScheme.outline),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Rounded.Repeat,
                                            contentDescription = null,
                                            tint = TealPrimaryLight
                                        )
                                        Text(
                                            text = "Shadowing ${activeShadowIndex + 1}/${phrases.size}",
                                            style = MaterialTheme.typography.titleMedium,
                                            fontWeight = FontWeight.ExtraBold
                                        )
                                    }
                                    Surface(
                                        shape = RoundedCornerShape(8.dp),
                                        color = TealPrimaryLight.copy(alpha = 0.2f)
                                    ) {
                                        Text(
                                            text = phrase.levelTag,
                                            style = MaterialTheme.typography.labelMedium,
                                            fontWeight = FontWeight.ExtraBold,
                                            color = TealPrimaryLipLight,
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp)
                                        )
                                    }
                                }
                                Text(
                                    text = "Listen once, then repeat right away with the same rhythm and stress.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Surface(
                                    shape = RoundedCornerShape(14.dp),
                                    color = MaterialTheme.colorScheme.primaryContainer,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Row(
                                        modifier = Modifier.padding(14.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                                    ) {
                                        CharacterAvatar(speaker = phrase.speaker, size = 44.dp)
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                text = phrase.german,
                                                style = MaterialTheme.typography.titleLarge,
                                                fontWeight = FontWeight.ExtraBold,
                                                color = MaterialTheme.colorScheme.onPrimaryContainer
                                            )
                                            Text(
                                                text = phrase.english,
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.85f)
                                            )
                                        }
                                    }
                                }
                                AudioPlaybackRow(
                                    onPlayNormal = {
                                        ttsManager.speak(phrase.german, speaker = phrase.speaker, slow = false)
                                    },
                                    onPlaySlow = {
                                        ttsManager.speak(phrase.german, speaker = phrase.speaker, slow = true)
                                    }
                                )
                            }
                        }

                        SpeakingMicAndScorerPanel(
                            targetGerman = phrase.german,
                            speechState = speechState,
                            micPermissionDenied = micPermissionDenied,
                            result = currentResult,
                            lastTranscript = lastTranscript,
                            onMicClick = ::onMicTap,
                            onSubmitTypedText = ::evaluateAttempt,
                            onRetry = ::clearAttempt
                        )

                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            ChunkyButton(
                                text = "PREV",
                                onClick = {
                                    clearAttempt()
                                    activeShadowIndex = (activeShadowIndex - 1 + phrases.size) % phrases.size
                                },
                                containerColor = MaterialTheme.colorScheme.surfaceVariant,
                                lipColor = MaterialTheme.colorScheme.outline,
                                contentColor = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("shadow_prev_btn")
                            )
                            ChunkyButton(
                                text = "NEXT PHRASE",
                                onClick = {
                                    clearAttempt()
                                    activeShadowIndex = (activeShadowIndex + 1) % phrases.size
                                },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("shadow_next_btn")
                            )
                        }
                        Spacer(modifier = Modifier.height(16.dp))
                    }
                }
            }
        }
    }
}
