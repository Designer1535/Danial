package com.example.ui.screens.chapter

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.material.icons.rounded.Mic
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
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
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
import com.example.audio.GermanWritingEvaluator
import com.example.audio.SpeechUiState
import com.example.audio.evaluateSpokenMatch
import com.example.data.course.ChapterTestItem
import com.example.data.course.WeakSkillTag
import com.example.ui.components.AudioSpeedButtons
import com.example.ui.theme.LocalSemanticColors

data class TestEvaluationSummary(
    val scorePercent: Int,
    val correctCount: Int,
    val gradedCount: Int,
    val skippedSpeechCount: Int,
    val weakTags: List<WeakSkillTag>
)

@Composable
fun ChapterTestStage(
    items: List<ChapterTestItem>,
    testLabel: String,
    ttsManager: GermanTtsManager,
    speechState: SpeechUiState,
    onStartListening: () -> Unit,
    onStopListening: () -> Unit,
    onResetSpeech: () -> Unit,
    onWrongTestItem: (item: ChapterTestItem, prompt: String, correct: String, userWrong: String, explanation: String) -> Unit,
    onTestFinished: (TestEvaluationSummary) -> Unit,
    modifier: Modifier = Modifier
) {
    var index by remember(items) { mutableIntStateOf(0) }
    var gradedCount by remember(items) { mutableIntStateOf(0) }
    var correctCount by remember(items) { mutableIntStateOf(0) }
    var skippedSpeechCount by remember(items) { mutableIntStateOf(0) }
    val weakTags = remember(items) { mutableStateListOf<WeakSkillTag>() }

    var itemAnswered by remember(index, items) { mutableStateOf(false) }
    var itemFeedbackOk by remember(index, items) { mutableStateOf(true) }
    var itemFeedbackText by remember(index, items) { mutableStateOf("") }

    val progress = (index + 1).toFloat() / items.size.toFloat()
    val current = items[index]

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
                color = MaterialTheme.colorScheme.tertiaryContainer
            ) {
                Text(
                    text = "$testLabel • 70%",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onTertiaryContainer,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                )
            }
            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier
                    .weight(1f)
                    .height(10.dp)
                    .clip(RoundedCornerShape(999.dp)),
                color = MaterialTheme.colorScheme.tertiary,
                trackColor = MaterialTheme.colorScheme.surfaceVariant
            )
            Text(
                text = "${index + 1}/${items.size}",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(999.dp),
                color = MaterialTheme.colorScheme.primaryContainer
            ) {
                Text(
                    text = current.tag.badgeGerman,
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                )
            }

            when (current) {
                is ChapterTestItem.ListeningMcq -> TestListeningView(
                    item = current,
                    ttsManager = ttsManager,
                    locked = itemAnswered,
                    onPick = { chosenIdx ->
                        val ok = chosenIdx == current.correctIndex
                        gradedCount++
                        if (ok) correctCount++ else {
                            if (!weakTags.contains(current.tag)) weakTags.add(current.tag)
                            onWrongTestItem(
                                current,
                                current.promptRomanUrdu,
                                current.options[current.correctIndex],
                                current.options[chosenIdx],
                                current.explanationRomanUrdu
                            )
                        }
                        itemFeedbackOk = ok
                        itemFeedbackText = if (ok) "Correct! ${current.explanationRomanUrdu}" else "Not quite: ${current.explanationRomanUrdu}"
                        itemAnswered = true
                    }
                )

                is ChapterTestItem.ReadingMcq -> TestReadingView(
                    item = current,
                    locked = itemAnswered,
                    onPick = { chosenIdx ->
                        val ok = chosenIdx == current.correctIndex
                        gradedCount++
                        if (ok) correctCount++ else {
                            if (!weakTags.contains(current.tag)) weakTags.add(current.tag)
                            onWrongTestItem(
                                current,
                                current.promptRomanUrdu,
                                current.options[current.correctIndex],
                                current.options[chosenIdx],
                                current.explanationRomanUrdu
                            )
                        }
                        itemFeedbackOk = ok
                        itemFeedbackText = if (ok) "Correct! ${current.explanationRomanUrdu}" else "Not quite: ${current.explanationRomanUrdu}"
                        itemAnswered = true
                    }
                )

                is ChapterTestItem.SpeakingPromptItem -> TestSpeakingView(
                    item = current,
                    ttsManager = ttsManager,
                    speechState = speechState,
                    onStartListening = onStartListening,
                    onStopListening = onStopListening,
                    onResetSpeech = onResetSpeech,
                    locked = itemAnswered,
                    onGraded = { passed, scorePct, usedTyped ->
                        gradedCount++
                        if (passed) correctCount++ else {
                            if (!weakTags.contains(current.tag)) weakTags.add(current.tag)
                            onWrongTestItem(
                                current,
                                "Say: ${current.romanUrduMeaning}",
                                current.targetGerman,
                                if (usedTyped) "Typed match $scorePct%" else "Pronunciation match $scorePct%",
                                current.pronunciationTip
                            )
                        }
                        itemFeedbackOk = passed
                        val modeLabel = if (usedTyped) "Typed" else "Pronunciation"
                        itemFeedbackText = if (passed) {
                            "$modeLabel match $scorePct% — great job!"
                        } else {
                            "$modeLabel match $scorePct% (need 70%). Let's practice '${current.targetGerman}'."
                        }
                        itemAnswered = true
                    },
                    onSkipNoPenalty = {
                        skippedSpeechCount++
                        itemFeedbackOk = true
                        itemFeedbackText = "Speaking question skipped — no marks lost!"
                        itemAnswered = true
                    }
                )

                is ChapterTestItem.WritingPromptItem -> TestWritingView(
                    item = current,
                    locked = itemAnswered,
                    onSubmitText = { text ->
                        val result = GermanWritingEvaluator.evaluateGroups(
                            text = text,
                            requiredGroups = current.requiredKeywordsAnyGroup,
                            minWords = current.minWords
                        )
                        val ok = result.passed
                        gradedCount++
                        if (ok) correctCount++ else {
                            if (!weakTags.contains(current.tag)) weakTags.add(current.tag)
                            onWrongTestItem(
                                current,
                                current.promptRomanUrdu,
                                current.sampleAnswerGerman,
                                text.ifBlank { "(empty)" },
                                current.explanationRomanUrdu
                            )
                        }
                        itemFeedbackOk = ok
                        itemFeedbackText = if (ok) {
                            "Correct! Well written (${result.wordCount} words). Sample: '${current.sampleAnswerGerman}'"
                        } else {
                            "Not quite: ${result.reasons.joinToString(" ")} Sample: '${current.sampleAnswerGerman}'"
                        }
                        itemAnswered = true
                    }
                )
            }
        }

        if (itemAnswered) {
            val semantic = LocalSemanticColors.current
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = if (itemFeedbackOk) semantic.successContainer else MaterialTheme.colorScheme.errorContainer,
                border = BorderStroke(1.dp, if (itemFeedbackOk) semantic.success else MaterialTheme.colorScheme.error),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp)
            ) {
                Text(
                    text = itemFeedbackText,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(12.dp)
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Button(
                onClick = {
                    ttsManager.stop()
                    onResetSpeech()
                    if (index < items.lastIndex) {
                        index++
                    } else {
                        val denom = gradedCount.coerceAtLeast(1)
                        val pct = ((correctCount * 100f) / denom).toInt()
                        onTestFinished(
                            TestEvaluationSummary(
                                scorePercent = pct,
                                correctCount = correctCount,
                                gradedCount = gradedCount,
                                skippedSpeechCount = skippedSpeechCount,
                                weakTags = weakTags.toList()
                            )
                        )
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .testTag("test_next_btn"),
                shape = RoundedCornerShape(16.dp)
            ) {
                Text(if (index < items.lastIndex) "Next Question" else "See Results")
                Spacer(modifier = Modifier.width(6.dp))
                Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null)
            }
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

@Composable
private fun TestListeningView(
    item: ChapterTestItem.ListeningMcq,
    ttsManager: GermanTtsManager,
    locked: Boolean,
    onPick: (Int) -> Unit
) {
    val semantic = LocalSemanticColors.current
    var chosen by remember(item.id) { mutableStateOf<Int?>(null) }

    Text(text = item.promptRomanUrdu, style = MaterialTheme.typography.headlineSmall)
    AudioSpeedButtons(
        isActive = false,
        normalLabel = "Listen",
        slowLabel = "Slow",
        onPlayNormal = { ttsManager.speak(item.audioGerman, item.speaker, false) },
        onPlaySlow = { ttsManager.speak(item.audioGerman, item.speaker, true) },
        onStop = { ttsManager.stop() }
    )
    item.options.forEachIndexed { idx, opt ->
        val selected = chosen == idx
        val right = idx == item.correctIndex
        val bg = when {
            chosen == null -> MaterialTheme.colorScheme.surface
            right -> semantic.successContainer
            selected -> MaterialTheme.colorScheme.errorContainer
            else -> MaterialTheme.colorScheme.surface
        }
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .clickable(enabled = !locked && chosen == null) {
                    chosen = idx
                    onPick(idx)
                }
                .testTag("test_opt_${item.id}_$idx"),
            shape = RoundedCornerShape(16.dp),
            color = bg,
            border = BorderStroke(1.5.dp, if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant)
        ) {
            Text(opt, style = MaterialTheme.typography.titleMedium, modifier = Modifier.padding(16.dp))
        }
    }
}

@Composable
private fun TestReadingView(
    item: ChapterTestItem.ReadingMcq,
    locked: Boolean,
    onPick: (Int) -> Unit
) {
    val semantic = LocalSemanticColors.current
    var chosen by remember(item.id) { mutableStateOf<Int?>(null) }

    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Text(
            text = item.passageGerman,
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.padding(16.dp)
        )
    }
    Text(text = item.promptRomanUrdu, style = MaterialTheme.typography.headlineSmall)
    item.options.forEachIndexed { idx, opt ->
        val selected = chosen == idx
        val right = idx == item.correctIndex
        val bg = when {
            chosen == null -> MaterialTheme.colorScheme.surface
            right -> semantic.successContainer
            selected -> MaterialTheme.colorScheme.errorContainer
            else -> MaterialTheme.colorScheme.surface
        }
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .clickable(enabled = !locked && chosen == null) {
                    chosen = idx
                    onPick(idx)
                }
                .testTag("test_opt_${item.id}_$idx"),
            shape = RoundedCornerShape(16.dp),
            color = bg,
            border = BorderStroke(1.5.dp, if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant)
        ) {
            Text(opt, style = MaterialTheme.typography.titleMedium, modifier = Modifier.padding(16.dp))
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun TestSpeakingView(
    item: ChapterTestItem.SpeakingPromptItem,
    ttsManager: GermanTtsManager,
    speechState: SpeechUiState,
    onStartListening: () -> Unit,
    onStopListening: () -> Unit,
    onResetSpeech: () -> Unit,
    locked: Boolean,
    onGraded: (passed: Boolean, scorePercent: Int, usedTyped: Boolean) -> Unit,
    onSkipNoPenalty: () -> Unit
) {
    val context = LocalContext.current
    val semantic = LocalSemanticColors.current
    var micDenied by remember(item.id) { mutableStateOf(false) }
    var typedFallback by remember(item.id) { mutableStateOf("") }
    var showTypedFallback by remember(item.id) { mutableStateOf(false) }

    androidx.compose.runtime.LaunchedEffect(item.id) {
        onResetSpeech()
    }

    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
        if (granted) {
            micDenied = false
            onStartListening()
        } else {
            micDenied = true
        }
    }

    val listeningState = speechState as? SpeechUiState.Listening
    val spokenTranscript = (speechState as? SpeechUiState.Result)?.transcript
    val usingTyped = spokenTranscript.isNullOrBlank() && showTypedFallback && typedFallback.isNotBlank()
    val transcript = spokenTranscript ?: typedFallback.takeIf { showTypedFallback && it.isNotBlank() }
    val eval = if (!transcript.isNullOrBlank()) evaluateSpokenMatch(item.targetGerman, transcript) else null
    val speechError = speechState is SpeechUiState.Error || micDenied

    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Speaking: Say this sentence", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
            Spacer(modifier = Modifier.height(6.dp))
            Text(item.targetGerman, style = MaterialTheme.typography.headlineSmall)
            Text(item.romanUrduMeaning, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Spacer(modifier = Modifier.height(10.dp))
            AudioSpeedButtons(
                isActive = false,
                normalLabel = "Listen",
                slowLabel = "Slow",
                onPlayNormal = { ttsManager.speak(item.targetGerman, item.speaker, false) },
                onPlaySlow = { ttsManager.speak(item.targetGerman, item.speaker, true) },
                onStop = { ttsManager.stop() }
            )
            if (!locked) {
                Spacer(modifier = Modifier.height(12.dp))
                val isListening = speechState is SpeechUiState.Listening
                Button(
                    onClick = {
                        if (isListening) onStopListening() else {
                            val ok = ContextCompat.checkSelfPermission(
                                context, Manifest.permission.RECORD_AUDIO
                            ) == PackageManager.PERMISSION_GRANTED
                            if (ok) onStartListening() else launcher.launch(Manifest.permission.RECORD_AUDIO)
                        }
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isListening) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.primary
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .testTag("test_mic_btn")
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
                    Spacer(modifier = Modifier.height(10.dp))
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
                                    wm.originalWord,
                                    color = if (wm.matched) semantic.success else MaterialTheme.colorScheme.error,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "${if (usingTyped) "Typed" else "Spoken"} match: ${eval.scorePercent}% (need 70%)",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = if (eval.scorePercent >= 70) semantic.success else MaterialTheme.colorScheme.error
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedButton(onClick = {
                            typedFallback = ""
                            onResetSpeech()
                        }) { Text("Retry") }
                        Button(onClick = { onGraded(eval.scorePercent >= 70, eval.scorePercent, usingTyped) }) {
                            Text("Confirm Score")
                        }
                    }
                }

                if (speechError) {
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = (speechState as? SpeechUiState.Error)?.messageRomanUrdu
                            ?: "Microphone unavailable — you can retry, type it, or skip with no penalty.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.error
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedButton(onClick = {
                            micDenied = false
                            onResetSpeech()
                        }) { Text("Retry") }
                        Button(
                            onClick = onSkipNoPenalty,
                            modifier = Modifier.testTag("test_speak_skip_btn")
                        ) {
                            Icon(Icons.Rounded.SkipNext, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Skip (No Marks Lost)")
                        }
                    }
                } else if (eval == null) {
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedButton(
                        onClick = onSkipNoPenalty,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("test_speak_skip_fallback_btn")
                    ) {
                        Text("Can't speak now? Skip (No Penalty)")
                    }
                }

                Spacer(modifier = Modifier.height(6.dp))
                TextButton(onClick = { showTypedFallback = !showTypedFallback }) {
                    Text(if (showTypedFallback) "Hide typing fallback" else "Mic issue? Type sentence instead")
                }
                if (showTypedFallback) {
                    OutlinedTextField(
                        value = typedFallback,
                        onValueChange = { typedFallback = it },
                        label = { Text("Type the German sentence") },
                        singleLine = false,
                        maxLines = 2,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }
    }
}

@Composable
private fun TestWritingView(
    item: ChapterTestItem.WritingPromptItem,
    locked: Boolean,
    onSubmitText: (String) -> Unit
) {
    var draft by remember(item.id) { mutableStateOf("") }
    val semantic = LocalSemanticColors.current
    val currentWords = GermanWritingEvaluator.tokenize(draft).size
    Text(text = item.promptRomanUrdu, style = MaterialTheme.typography.headlineSmall)
    Text(text = item.hintRomanUrdu, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
    OutlinedTextField(
        value = draft,
        onValueChange = { draft = it },
        enabled = !locked,
        label = { Text("Type your answer in German...") },
        minLines = 3,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("test_writing_input")
    )
    Text(
        text = "Words: $currentWords / ${item.minWords} minimum",
        style = MaterialTheme.typography.labelSmall,
        color = if (currentWords >= item.minWords) semantic.success else MaterialTheme.colorScheme.onSurfaceVariant
    )
    if (!locked) {
        Button(
            onClick = { onSubmitText(draft) },
            enabled = draft.isNotBlank(),
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
                .testTag("test_writing_submit_btn")
        ) {
            Text("Check Answer")
        }
    }
}
