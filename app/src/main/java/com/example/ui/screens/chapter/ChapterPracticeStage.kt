package com.example.ui.screens.chapter

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.SkipNext
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.example.audio.GermanTtsManager
import com.example.audio.SpeechUiState
import com.example.audio.evaluateSpokenMatch
import com.example.data.course.ChapterFlowContent
import com.example.data.course.PracticeDrill
import com.example.data.course.Speaker
import com.example.data.local.ReviewItemEntity
import com.example.ui.components.AudioSpeedButtons
import com.example.ui.components.CharacterMood
import com.example.ui.components.CharacterTipCard
import com.example.ui.components.LivingCharacterAvatar
import com.example.ui.theme.LocalSemanticColors

@Composable
fun ChapterPracticeStage(
    chapter: ChapterFlowContent,
    dueOldMistakes: List<ReviewItemEntity>,
    ttsManager: GermanTtsManager,
    speechState: SpeechUiState,
    onStartListening: () -> Unit,
    onStopListening: () -> Unit,
    onResetSpeech: () -> Unit,
    onWrongDrill: (PracticeDrill, String, String, String, String) -> Unit,
    onGradeOldMistake: (itemKey: String, remembered: Boolean) -> Unit,
    onSoundCorrect: () -> Unit = {},
    onSoundWrong: () -> Unit = {},
    onPracticeFinished: () -> Unit,
    modifier: Modifier = Modifier
) {
    val drills = chapter.practiceDrills
    val showOldMistakeCard = dueOldMistakes.isNotEmpty()
    val firstOldMistake = dueOldMistakes.firstOrNull()

    var currentIndex by rememberSaveable(chapter.unitId) { mutableIntStateOf(0) }
    var dismissedOldMistake by rememberSaveable(chapter.unitId) { mutableStateOf(false) }

    var feedbackReady by remember(currentIndex) { mutableStateOf(false) }
    var feedbackPositive by remember(currentIndex) { mutableStateOf(true) }
    var feedbackMessage by remember(currentIndex) { mutableStateOf("") }

    val progress = (currentIndex + 1).toFloat() / drills.size.toFloat()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 10.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(999.dp),
                color = MaterialTheme.colorScheme.secondaryContainer
            ) {
                Text(
                    text = "PRACTICE",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                )
            }
            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier
                    .weight(1f)
                    .height(10.dp)
                    .clip(RoundedCornerShape(999.dp)),
                color = MaterialTheme.colorScheme.secondary,
                trackColor = MaterialTheme.colorScheme.surfaceVariant
            )
            Text(
                text = "${currentIndex + 1}/${drills.size}",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Bring old mistakes back right inside Practice!
        if (showOldMistakeCard && !dismissedOldMistake && firstOldMistake != null && currentIndex == 0) {
            OldMistakeRefresherBanner(
                item = firstOldMistake,
                onRemembered = {
                    onGradeOldMistake(firstOldMistake.itemKey, true)
                    dismissedOldMistake = true
                },
                onNeedAgain = {
                    onGradeOldMistake(firstOldMistake.itemKey, false)
                    dismissedOldMistake = true
                }
            )
            Spacer(modifier = Modifier.height(10.dp))
        }

        Box(modifier = Modifier.weight(1f)) {
            val activeDrill = drills[currentIndex]
            AnimatedContent(
                targetState = activeDrill,
                transitionSpec = { fadeIn(tween(200)) togetherWith fadeOut(tween(150)) },
                label = "practice_drill"
            ) { drill ->
                when (drill) {
                    is PracticeDrill.ListenAndChoose -> ListenAndChooseView(
                        drill = drill,
                        ttsManager = ttsManager,
                        locked = feedbackReady,
                        onAnswered = { chosenIdx, correct ->
                            feedbackReady = true
                            feedbackPositive = correct
                            if (correct) onSoundCorrect() else onSoundWrong()
                            feedbackMessage = if (correct) {
                                "Great job! ${drill.explanationRomanUrdu}"
                            } else {
                                onWrongDrill(
                                    drill,
                                    drill.promptRomanUrdu,
                                    drill.options[drill.correctIndex],
                                    drill.options[chosenIdx],
                                    drill.explanationRomanUrdu
                                )
                                "Not quite! ${drill.explanationRomanUrdu}"
                            }
                        }
                    )
                    is PracticeDrill.TapTheWords -> TapTheWordsView(
                        drill = drill,
                        locked = feedbackReady,
                        onChecked = { builtSentence, correct ->
                            ttsManager.speak(drill.targetSentenceTokens.joinToString(" "), drill.speaker, false)
                            feedbackReady = true
                            feedbackPositive = correct
                            if (correct) onSoundCorrect() else onSoundWrong()
                            feedbackMessage = if (correct) {
                                "Spot on! ${drill.explanationRomanUrdu}"
                            } else {
                                val target = drill.targetSentenceTokens.joinToString(" ")
                                onWrongDrill(drill, drill.promptRomanUrdu, target, builtSentence, drill.explanationRomanUrdu)
                                "Correct order: '$target'. ${drill.explanationRomanUrdu}"
                            }
                        }
                    )
                    is PracticeDrill.MatchingPairs -> MatchingPairsView(
                        drill = drill,
                        ttsManager = ttsManager,
                        onCompleted = { mistakes ->
                            feedbackReady = true
                            feedbackPositive = mistakes == 0
                            if (mistakes == 0) onSoundCorrect() else onSoundWrong()
                            feedbackMessage = if (mistakes == 0) {
                                "Awesome! Zero mistakes! ${drill.explanationRomanUrdu}"
                            } else {
                                "All pairs matched! ($mistakes wrong tries.) ${drill.explanationRomanUrdu}"
                            }
                        }
                    )
                    is PracticeDrill.RepeatAfterCharacter -> RepeatAfterCharacterView(
                        drill = drill,
                        ttsManager = ttsManager,
                        speechState = speechState,
                        onStartListening = onStartListening,
                        onStopListening = onStopListening,
                        onResetSpeech = onResetSpeech,
                        onResolved = { passed, skipped ->
                            feedbackReady = true
                            feedbackPositive = passed || skipped
                            feedbackMessage = when {
                                skipped -> "Speaking skipped — no penalty! Let's continue."
                                passed -> "Great pronunciation! Very clear."
                                else -> "Nice try! Try the mic again or tap Next Practice."
                            }
                        }
                    )
                }
            }
        }

        if (feedbackReady) {
            val semantic = LocalSemanticColors.current
            val reactionSpeaker = drills.getOrNull(currentIndex)?.speaker ?: Speaker.SARA
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = if (feedbackPositive) semantic.successContainer else MaterialTheme.colorScheme.errorContainer,
                border = BorderStroke(
                    1.dp,
                    if (feedbackPositive) semantic.success else MaterialTheme.colorScheme.error
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    LivingCharacterAvatar(
                        speaker = reactionSpeaker,
                        size = 44.dp,
                        mood = if (feedbackPositive) CharacterMood.HAPPY else CharacterMood.SAD
                    )
                    Text(
                        text = feedbackMessage,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
            Spacer(modifier = Modifier.height(10.dp))
            Button(
                onClick = {
                    ttsManager.stop()
                    onResetSpeech()
                    if (currentIndex < drills.lastIndex) {
                        currentIndex++
                    } else {
                        onPracticeFinished()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .testTag("practice_next_btn"),
                shape = RoundedCornerShape(16.dp)
            ) {
                Text(
                    if (currentIndex < drills.lastIndex) "Next Practice" else "Start Chapter Test!",
                    style = MaterialTheme.typography.titleMedium
                )
                Spacer(modifier = Modifier.width(6.dp))
                Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null)
            }
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

@Composable
private fun OldMistakeRefresherBanner(
    item: ReviewItemEntity,
    onRemembered: () -> Unit,
    onNeedAgain: () -> Unit
) {
    var showAnswer by remember { mutableStateOf(false) }
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.tertiaryContainer,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.tertiary.copy(alpha = 0.35f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(
                text = "Past Mistake Review (${item.category})",
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.tertiary
            )
            Text(
                text = item.prompt,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onTertiaryContainer
            )
            if (!showAnswer) {
                Spacer(modifier = Modifier.height(6.dp))
                OutlinedButton(onClick = { showAnswer = true }) {
                    Text("Show Answer")
                }
            } else {
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Correct: ${item.correctAnswer}",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onTertiaryContainer
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(top = 6.dp)) {
                    OutlinedButton(onClick = onNeedAgain) { Text("Review Again") }
                    Button(onClick = onRemembered) { Text("Got It!") }
                }
            }
        }
    }
}

@Composable
private fun ListenAndChooseView(
    drill: PracticeDrill.ListenAndChoose,
    ttsManager: GermanTtsManager,
    locked: Boolean,
    onAnswered: (Int, Boolean) -> Unit
) {
    val semantic = LocalSemanticColors.current
    var selected by remember(drill.id) { mutableStateOf<Int?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "LISTEN & CHOOSE",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = drill.promptRomanUrdu,
            style = MaterialTheme.typography.headlineSmall
        )
        CharacterTipCard(
            speaker = drill.speaker,
            messageRomanUrdu = "Listen to the audio and tap the right answer.",
            label = "${drill.speaker.displayName} is speaking"
        )
        AudioSpeedButtons(
            isActive = false,
            normalLabel = "Listen",
            slowLabel = "Slow",
            onPlayNormal = { ttsManager.speak(drill.audioGerman, drill.speaker, slow = false) },
            onPlaySlow = { ttsManager.speak(drill.audioGerman, drill.speaker, slow = true) },
            onStop = { ttsManager.stop() }
        )
        Spacer(modifier = Modifier.height(4.dp))
        drill.options.forEachIndexed { idx, opt ->
            val isChosen = selected == idx
            val isRight = idx == drill.correctIndex
            val bg = when {
                selected == null -> MaterialTheme.colorScheme.surface
                isRight -> semantic.successContainer
                isChosen -> MaterialTheme.colorScheme.errorContainer
                else -> MaterialTheme.colorScheme.surface
            }
            val border = when {
                selected == null -> MaterialTheme.colorScheme.outlineVariant
                isRight -> semantic.success
                isChosen -> MaterialTheme.colorScheme.error
                else -> MaterialTheme.colorScheme.outlineVariant
            }
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .clickable(enabled = !locked && selected == null) {
                        selected = idx
                        onAnswered(idx, idx == drill.correctIndex)
                    }
                    .testTag("practice_opt_${drill.id}_$idx"),
                shape = RoundedCornerShape(16.dp),
                color = bg,
                border = BorderStroke(1.5.dp, border)
            ) {
                Text(
                    text = opt,
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(16.dp)
                )
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun TapTheWordsView(
    drill: PracticeDrill.TapTheWords,
    locked: Boolean,
    onChecked: (String, Boolean) -> Unit
) {
    val selectedIndices = remember(drill.id) { mutableStateListOf<Int>() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "TAP THE WORDS",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = drill.promptRomanUrdu,
            style = MaterialTheme.typography.headlineSmall
        )

        // Answer Tray
        Surface(
            shape = RoundedCornerShape(18.dp),
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.3f)),
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp)
        ) {
            Box(modifier = Modifier.padding(14.dp)) {
                if (selectedIndices.isEmpty()) {
                    Text(
                        text = "Tap words below to build the sentence...",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                } else {
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        selectedIndices.forEachIndexed { pos, bankIdx ->
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = MaterialTheme.colorScheme.primaryContainer,
                                modifier = Modifier
                                    .clip(RoundedCornerShape(12.dp))
                                    .clickable(enabled = !locked) { selectedIndices.removeAt(pos) }
                            ) {
                                Text(
                                    text = drill.wordBank[bankIdx],
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
                                )
                            }
                        }
                    }
                }
            }
        }

        // Word Bank
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            drill.wordBank.forEachIndexed { idx, token ->
                val used = selectedIndices.contains(idx)
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = if (used) MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f)
                    else MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                    modifier = Modifier
                        .clip(RoundedCornerShape(12.dp))
                        .clickable(enabled = !locked && !used) { selectedIndices.add(idx) }
                        .testTag("tap_word_${drill.id}_$idx")
                ) {
                    Text(
                        text = token,
                        style = MaterialTheme.typography.titleMedium,
                        color = if (used) MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.35f)
                        else MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)
                    )
                }
            }
        }

        if (!locked) {
            Spacer(modifier = Modifier.height(6.dp))
            Button(
                onClick = {
                    val chosenWords = selectedIndices.map { drill.wordBank[it] }
                    val correct = chosenWords == drill.targetSentenceTokens
                    onChecked(chosenWords.joinToString(" "), correct)
                },
                enabled = selectedIndices.isNotEmpty(),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .testTag("tap_check_btn"),
                shape = RoundedCornerShape(14.dp)
            ) {
                Text("Check Sentence")
            }
        }
    }
}

@Composable
private fun MatchingPairsView(
    drill: PracticeDrill.MatchingPairs,
    ttsManager: GermanTtsManager,
    onCompleted: (mistakes: Int) -> Unit
) {
    val semantic = LocalSemanticColors.current
    val indexedPairs = remember(drill.id) { drill.pairs.mapIndexed { idx, pair -> idx to pair } }
    val urduOrder = remember(drill.id) { indexedPairs.shuffled() }

    var selectedGermanIdx by remember(drill.id) { mutableStateOf<Int?>(null) }
    var selectedUrduIdx by remember(drill.id) { mutableStateOf<Int?>(null) }
    val matchedMap = remember(drill.id) { mutableStateMapOf<Int, Boolean>() }
    var wrongFlash by remember(drill.id) { mutableStateOf(false) }
    var mistakeCount by remember(drill.id) { mutableIntStateOf(0) }

    fun evaluatePair(gIdx: Int, uIdx: Int) {
        val correctPair = gIdx == uIdx || (
            drill.pairs[gIdx].first == drill.pairs[uIdx].first &&
                drill.pairs[gIdx].second == drill.pairs[uIdx].second
            )
        if (correctPair) {
            wrongFlash = false
            matchedMap[gIdx] = true
            ttsManager.speak(drill.pairs[gIdx].first, drill.speaker, false)
            selectedGermanIdx = null
            selectedUrduIdx = null
            if (matchedMap.size == drill.pairs.size) {
                onCompleted(mistakeCount)
            }
        } else {
            wrongFlash = true
            mistakeCount++
            selectedGermanIdx = null
            selectedUrduIdx = null
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "MATCH THE PAIRS",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = drill.promptRomanUrdu,
            style = MaterialTheme.typography.headlineSmall
        )
        if (wrongFlash) {
            Text(
                text = "Oops! Those don't match — try again.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.error
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                indexedPairs.forEach { (gIdx, pair) ->
                    val g = pair.first
                    val matched = matchedMap[gIdx] == true
                    val selected = selectedGermanIdx == gIdx
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(62.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .clickable(enabled = !matched) {
                                wrongFlash = false
                                selectedGermanIdx = gIdx
                                selectedUrduIdx?.let { uIdx -> evaluatePair(gIdx, uIdx) }
                            },
                        color = when {
                            matched -> semantic.successContainer
                            selected -> MaterialTheme.colorScheme.primaryContainer
                            else -> MaterialTheme.colorScheme.surface
                        },
                        border = BorderStroke(
                            if (selected) 2.dp else 1.dp,
                            when {
                                matched -> semantic.success
                                selected -> MaterialTheme.colorScheme.primary
                                else -> MaterialTheme.colorScheme.outlineVariant
                            }
                        )
                    ) {
                        Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(8.dp)) {
                            Text(
                                text = if (matched) "$g ✓" else g,
                                style = MaterialTheme.typography.titleSmall,
                                color = if (matched) semantic.success else MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                urduOrder.forEach { (uIdx, pair) ->
                    val u = pair.second
                    val matched = matchedMap[uIdx] == true
                    val selected = selectedUrduIdx == uIdx
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(62.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .clickable(enabled = !matched) {
                                wrongFlash = false
                                selectedUrduIdx = uIdx
                                selectedGermanIdx?.let { gIdx -> evaluatePair(gIdx, uIdx) }
                            },
                        color = when {
                            matched -> semantic.successContainer
                            selected -> MaterialTheme.colorScheme.secondaryContainer
                            else -> MaterialTheme.colorScheme.surface
                        },
                        border = BorderStroke(
                            if (selected) 2.dp else 1.dp,
                            when {
                                matched -> semantic.success
                                selected -> MaterialTheme.colorScheme.secondary
                                else -> MaterialTheme.colorScheme.outlineVariant
                            }
                        )
                    ) {
                        Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(8.dp)) {
                            Text(
                                text = u,
                                style = MaterialTheme.typography.titleSmall,
                                color = if (matched) semantic.success else MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun RepeatAfterCharacterView(
    drill: PracticeDrill.RepeatAfterCharacter,
    ttsManager: GermanTtsManager,
    speechState: SpeechUiState,
    onStartListening: () -> Unit,
    onStopListening: () -> Unit,
    onResetSpeech: () -> Unit,
    onResolved: (passed: Boolean, skipped: Boolean) -> Unit
) {
    val context = LocalContext.current
    val semantic = LocalSemanticColors.current
    var micFailedOrDenied by remember(drill.id) { mutableStateOf(false) }

    androidx.compose.runtime.LaunchedEffect(drill.id) {
        onResetSpeech()
    }

    val micLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            micFailedOrDenied = false
            onStartListening()
        } else {
            micFailedOrDenied = true
        }
    }

    val listeningState = speechState as? SpeechUiState.Listening
    val transcript = (speechState as? SpeechUiState.Result)?.transcript
    val eval = if (!transcript.isNullOrBlank()) evaluateSpokenMatch(drill.targetGerman, transcript) else null
    val hasSpeechError = speechState is SpeechUiState.Error || micFailedOrDenied

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "REPEAT AFTER THE CHARACTER",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Bold
        )
        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Text(
                    text = drill.targetGerman,
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = drill.romanUrduMeaning,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Tip: ${drill.tipRomanUrdu}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(14.dp))
                AudioSpeedButtons(
                    isActive = false,
                    normalLabel = "Listen",
                    slowLabel = "Slow",
                    onPlayNormal = { ttsManager.speak(drill.targetGerman, drill.speaker, false) },
                    onPlaySlow = { ttsManager.speak(drill.targetGerman, drill.speaker, true) },
                    onStop = { ttsManager.stop() }
                )
                Spacer(modifier = Modifier.height(16.dp))
                val isListening = speechState is SpeechUiState.Listening
                Button(
                    onClick = {
                        if (isListening) {
                            onStopListening()
                        } else {
                            val ok = ContextCompat.checkSelfPermission(
                                context, Manifest.permission.RECORD_AUDIO
                            ) == PackageManager.PERMISSION_GRANTED
                            if (ok) onStartListening() else micLauncher.launch(Manifest.permission.RECORD_AUDIO)
                        }
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isListening) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.primary
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .testTag("practice_mic_btn"),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Icon(if (isListening) Icons.Rounded.Stop else Icons.Rounded.Mic, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(if (isListening) "Listening... (tap to stop)" else "Tap Mic & Speak")
                }

                if (listeningState != null) {
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = if (listeningState.partialText.isNotBlank()) {
                            "Hearing: \"${listeningState.partialText}\""
                        } else {
                            "Listening in German (de-DE)… speak clearly"
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }

                if (eval != null) {
                    Spacer(modifier = Modifier.height(12.dp))
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        eval.words.forEach { wm ->
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = if (wm.matched) semantic.successContainer else MaterialTheme.colorScheme.errorContainer
                            ) {
                                Text(
                                    text = wm.originalWord,
                                    color = if (wm.matched) semantic.success else MaterialTheme.colorScheme.error,
                                    style = MaterialTheme.typography.bodyMedium,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedButton(onClick = { onResetSpeech() }) {
                            Icon(Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Retry")
                        }
                        Button(onClick = { onResolved(eval.scorePercent >= 70, false) }) {
                            Icon(Icons.Rounded.CheckCircle, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Continue")
                        }
                    }
                }

                if (hasSpeechError) {
                    Spacer(modifier = Modifier.height(12.dp))
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.7f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(
                                text = (speechState as? SpeechUiState.Error)?.messageRomanUrdu
                                    ?: "Microphone permission was denied. Retry or skip with no penalty.",
                                style = MaterialTheme.typography.bodySmall
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                OutlinedButton(onClick = {
                                    micFailedOrDenied = false
                                    onResetSpeech()
                                }) {
                                    Text("Retry")
                                }
                                Button(
                                    onClick = { onResolved(false, true) },
                                    modifier = Modifier.testTag("practice_speak_skip_btn")
                                ) {
                                    Icon(Icons.Rounded.SkipNext, contentDescription = null, modifier = Modifier.size(18.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("Skip (No Penalty)")
                                }
                            }
                        }
                    }
                } else if (eval == null) {
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedButton(
                        onClick = { onResolved(false, true) },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Can't speak right now? Skip (No Penalty)")
                    }
                }
            }
        }
    }
}
