package com.example.ui.screens.unit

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
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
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
import com.example.audio.SpeechUiState
import com.example.audio.SpokenEvaluation
import com.example.audio.TtsStatus
import com.example.audio.evaluateSpokenMatch
import com.example.data.course.DialogueLine
import com.example.data.course.QuizQuestion
import com.example.data.course.Speaker
import com.example.data.course.UnitLessonContent
import com.example.ui.components.AudioSpeedButtons
import com.example.ui.components.CharacterAvatar
import com.example.ui.components.SectionStatusHeaderCard
import com.example.ui.theme.LocalSemanticColors

@Composable
fun HoerenSectionContent(
    lesson: UnitLessonContent,
    ttsManager: GermanTtsManager,
    ttsStatus: TtsStatus,
    isSpeaking: Boolean,
    activeDialogueIndex: Int?,
    isCompleted: Boolean,
    onWrongAnswer: (QuizQuestion, String) -> Unit,
    onCompleteSection: () -> Unit
) {
    var showRomanUrdu by remember { mutableStateOf(false) }
    val selectedAnswers = remember(lesson.summary.id) { mutableStateMapOf<String, Int>() }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            SectionStatusHeaderCard(
                title = "Hören (Sunna & Samajhna)",
                subtitleRomanUrdu = lesson.dialogueTitle,
                isCompleted = isCompleted
            )
        }

        if (ttsStatus == TtsStatus.NO_GERMAN_VOICE) {
            item {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.secondaryContainer,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "Is device par German TTS voice data install nahi hai. Android Settings > Accessibility > Text-to-speech mein 'German (Deutsch)' voice download karein.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                        modifier = Modifier.padding(12.dp)
                    )
                }
            }
        }

        item {
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text(
                        text = "Poora Dialogue Sunain (Alag Voices)",
                        style = MaterialTheme.typography.titleMedium
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Sara, Ali aur Herr Weber ki alag pitch/voice profiles ke saath.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        AudioSpeedButtons(
                            isActive = isSpeaking && activeDialogueIndex != null,
                            normalLabel = "Normal",
                            slowLabel = "Ahista (0.6x)",
                            onPlayNormal = { ttsManager.playDialogue(lesson.dialogueLines, slow = false) },
                            onPlaySlow = { ttsManager.playDialogue(lesson.dialogueLines, slow = true) },
                            onStop = { ttsManager.stop() }
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedButton(
                        onClick = { showRomanUrdu = !showRomanUrdu },
                        modifier = Modifier.testTag("toggle_dialogue_translation_btn")
                    ) {
                        Text(if (showRomanUrdu) "Urdu Tarjuma Chhupayein" else "Urdu Tarjuma Dikhayein")
                    }
                }
            }
        }

        itemsIndexed(lesson.dialogueLines) { index, line ->
            DialogueBubbleCard(
                line = line,
                isActive = activeDialogueIndex == index,
                showRomanUrdu = showRomanUrdu,
                onTapSpeak = { slow ->
                    ttsManager.speak(line.german, speaker = line.speaker, slow = slow, tag = "line_$index")
                }
            )
        }

        item {
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "Sawal Jawab (Hören Questions)",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onBackground
            )
        }

        itemsIndexed(lesson.hoerenQuestions, key = { _, q -> q.id }) { idx, question ->
            InlineQuizQuestionCard(
                index = idx + 1,
                question = question,
                selectedOption = selectedAnswers[question.id],
                onPlayAudio = question.audioTextGerman?.let { text ->
                    { slow -> ttsManager.speak(text, speaker = Speaker.ALI, slow = slow, tag = question.id) }
                },
                onSelectOption = { chosen ->
                    if (selectedAnswers[question.id] == null) {
                        selectedAnswers[question.id] = chosen
                        if (chosen != question.correctIndex) {
                            onWrongAnswer(question, question.options[chosen])
                        }
                    }
                }
            )
        }

        item {
            Spacer(modifier = Modifier.height(4.dp))
            Button(
                onClick = onCompleteSection,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("complete_hoeren_btn"),
                shape = RoundedCornerShape(14.dp)
            ) {
                Icon(Icons.Rounded.CheckCircle, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text(if (isCompleted) "Hören Dobara Mukammal (+5 XP)" else "Hören Mukammal — Sprechen Par Jayein (+25 XP)")
            }
            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Composable
private fun DialogueBubbleCard(
    line: DialogueLine,
    isActive: Boolean,
    showRomanUrdu: Boolean,
    onTapSpeak: (slow: Boolean) -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .clickable { onTapSpeak(false) },
        shape = RoundedCornerShape(18.dp),
        color = if (isActive) {
            MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.75f)
        } else {
            MaterialTheme.colorScheme.surface
        },
        border = BorderStroke(
            width = if (isActive) 2.dp else 1.dp,
            color = if (isActive) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.outlineVariant
        )
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.Top
        ) {
            CharacterAvatar(speaker = line.speaker, size = 44.dp, isHighlighted = isActive)
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "${line.speaker.displayName} • ${line.speaker.roleRomanUrdu}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(3.dp))
                Text(
                    text = line.german,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
                if (showRomanUrdu) {
                    Spacer(modifier = Modifier.height(3.dp))
                    Text(
                        text = line.romanUrdu,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            IconButton(onClick = { onTapSpeak(true) }) {
                Icon(
                    Icons.Rounded.VolumeUp,
                    contentDescription = "Ahista sunain",
                    tint = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}

@Composable
fun InlineQuizQuestionCard(
    index: Int,
    question: QuizQuestion,
    selectedOption: Int?,
    onPlayAudio: ((slow: Boolean) -> Unit)? = null,
    onSelectOption: (Int) -> Unit
) {
    val semantic = LocalSemanticColors.current
    val answered = selectedOption != null
    val isCorrect = selectedOption == question.correctIndex

    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Sawal $index • ${question.sectionLabel}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )
                if (onPlayAudio != null) {
                    Row {
                        IconButton(onClick = { onPlayAudio(false) }) {
                            Icon(
                                Icons.Rounded.VolumeUp,
                                contentDescription = "Audio normal sunain",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            }
            Text(
                text = question.promptRomanUrdu,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            if (question.germanContext.isNotBlank()) {
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = question.germanContext,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            question.options.forEachIndexed { optIdx, optionText ->
                val isSelected = selectedOption == optIdx
                val isRightOption = optIdx == question.correctIndex
                val bgColor = when {
                    !answered -> MaterialTheme.colorScheme.background
                    isRightOption -> semantic.successContainer
                    isSelected -> MaterialTheme.colorScheme.errorContainer
                    else -> MaterialTheme.colorScheme.background
                }
                val borderColor = when {
                    !answered -> MaterialTheme.colorScheme.outlineVariant
                    isRightOption -> semantic.success
                    isSelected -> MaterialTheme.colorScheme.error
                    else -> MaterialTheme.colorScheme.outlineVariant
                }
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 8.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .clickable(enabled = !answered) { onSelectOption(optIdx) }
                        .testTag("quiz_${question.id}_opt_$optIdx"),
                    shape = RoundedCornerShape(12.dp),
                    color = bgColor,
                    border = BorderStroke(if (isSelected || (answered && isRightOption)) 1.5.dp else 1.dp, borderColor)
                ) {
                    Text(
                        text = optionText,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp)
                    )
                }
            }

            if (answered) {
                Spacer(modifier = Modifier.height(4.dp))
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = if (isCorrect) semantic.successContainer else MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.7f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = if (isCorrect) {
                            "Shabash! ${question.explanationRomanUrdu}"
                        } else {
                            "Ghalat (Revision queue mein save ho gaya). ${question.explanationRomanUrdu}"
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.padding(10.dp)
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SprechenSectionContent(
    lesson: UnitLessonContent,
    ttsManager: GermanTtsManager,
    speechState: SpeechUiState,
    onStartListening: () -> Unit,
    onStopListening: () -> Unit,
    onResetSpeech: () -> Unit,
    isCompleted: Boolean,
    onCompleteSection: () -> Unit
) {
    val context = LocalContext.current
    var currentIdx by remember { mutableIntStateOf(0) }
    var manualTranscript by remember(currentIdx) { mutableStateOf("") }
    var lastEvaluation by remember(currentIdx) { mutableStateOf<SpokenEvaluation?>(null) }
    var permissionDeniedNote by remember { mutableStateOf(false) }

    val prompts = lesson.speakingPrompts
    val currentPrompt = prompts[currentIdx]

    // Auto-evaluate whenever speech recognition finishes with a transcript
    val latestTranscript = (speechState as? SpeechUiState.Result)?.transcript
    val activeEvaluation = if (!latestTranscript.isNullOrBlank()) {
        evaluateSpokenMatch(currentPrompt.targetGerman, latestTranscript)
    } else {
        lastEvaluation
    }

    val micPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            permissionDeniedNote = false
            onStartListening()
        } else {
            permissionDeniedNote = true
        }
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            SectionStatusHeaderCard(
                title = "Sprechen (Bolen & Pronounce)",
                subtitleRomanUrdu = "Jumla sunain, phir mic daba kar bolein — ghalat lafz highlight honge",
                isCompleted = isCompleted
            )
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                prompts.forEachIndexed { idx, _ ->
                    val selected = idx == currentIdx
                    Surface(
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .clickable {
                                currentIdx = idx
                                onResetSpeech()
                            },
                        color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column(
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "${idx + 1}",
                                style = MaterialTheme.typography.labelLarge,
                                color = if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }
        }

        item {
            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        CharacterAvatar(speaker = currentPrompt.speaker, size = 44.dp)
                        Spacer(modifier = Modifier.width(10.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Jumla ${currentIdx + 1} / ${prompts.size}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = currentPrompt.romanUrduMeaning,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(14.dp))
                    Text(
                        text = currentPrompt.targetGerman,
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.6f)
                    ) {
                        Text(
                            text = "Tip: ${currentPrompt.pronunciationTip}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                            modifier = Modifier.padding(10.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    AudioSpeedButtons(
                        isActive = false,
                        normalLabel = "Sunain",
                        slowLabel = "Ahista Sunain",
                        onPlayNormal = {
                            ttsManager.speak(currentPrompt.targetGerman, currentPrompt.speaker, slow = false)
                        },
                        onPlaySlow = {
                            ttsManager.speak(currentPrompt.targetGerman, currentPrompt.speaker, slow = true)
                        },
                        onStop = { ttsManager.stop() }
                    )

                    Spacer(modifier = Modifier.height(16.dp))
                    val isListening = speechState is SpeechUiState.Listening
                    Button(
                        onClick = {
                            if (isListening) {
                                onStopListening()
                            } else {
                                val granted = ContextCompat.checkSelfPermission(
                                    context,
                                    Manifest.permission.RECORD_AUDIO
                                ) == PackageManager.PERMISSION_GRANTED
                                if (granted) {
                                    onStartListening()
                                } else {
                                    micPermissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
                                }
                            }
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isListening) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.primary
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                            .testTag("sprechen_mic_btn"),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Icon(
                            if (isListening) Icons.Rounded.Stop else Icons.Rounded.Mic,
                            contentDescription = null
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(if (isListening) "Sun raha hoon... (Rokne ke liye dabayein)" else "Mic Daba Kar Bolein")
                    }

                    if (permissionDeniedNote) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Microphone ki ijazat zaroori hai. Aap neeche type karke bhi practice kar sakte hain.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.error
                        )
                    }

                    when (speechState) {
                        is SpeechUiState.Listening -> {
                            if (speechState.partialText.isNotBlank()) {
                                Spacer(modifier = Modifier.height(10.dp))
                                Text(
                                    text = "Suna: \"${speechState.partialText}\"",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                        }
                        is SpeechUiState.Error -> {
                            Spacer(modifier = Modifier.height(10.dp))
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = MaterialTheme.colorScheme.errorContainer
                            ) {
                                Text(
                                    text = speechState.messageRomanUrdu,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onErrorContainer,
                                    modifier = Modifier.padding(10.dp)
                                )
                            }
                        }
                        else -> Unit
                    }

                    if (activeEvaluation != null) {
                        Spacer(modifier = Modifier.height(14.dp))
                        val semantic = LocalSemanticColors.current
                        Text(
                            text = "Match Score: ${activeEvaluation.scorePercent}% (${activeEvaluation.matchedCount}/${activeEvaluation.totalCount} alfaaz)",
                            style = MaterialTheme.typography.titleSmall,
                            color = if (activeEvaluation.scorePercent >= 70) semantic.success else MaterialTheme.colorScheme.error
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            activeEvaluation.words.forEach { wm ->
                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = if (wm.matched) semantic.successContainer else MaterialTheme.colorScheme.errorContainer
                                ) {
                                    Text(
                                        text = wm.originalWord,
                                        style = MaterialTheme.typography.bodyMedium,
                                        fontWeight = FontWeight.SemiBold,
                                        color = if (wm.matched) semantic.success else MaterialTheme.colorScheme.error,
                                        modifier = Modifier.padding(horizontal = 9.dp, vertical = 5.dp)
                                    )
                                }
                            }
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "Sabz = saaf pehchana gaya • Surkh = dobara bolein",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        OutlinedButton(
                            onClick = {
                                lastEvaluation = null
                                manualTranscript = ""
                                onResetSpeech()
                            },
                            modifier = Modifier.testTag("sprechen_retry_btn")
                        ) {
                            Icon(Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Dobara Koshish Karein")
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))
                    OutlinedTextField(
                        value = manualTranscript,
                        onValueChange = { manualTranscript = it },
                        label = { Text("Ya type karke check karein (offline fallback)") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedButton(
                        onClick = {
                            if (manualTranscript.isNotBlank()) {
                                lastEvaluation = evaluateSpokenMatch(currentPrompt.targetGerman, manualTranscript)
                            }
                        },
                        modifier = Modifier.testTag("sprechen_manual_check_btn")
                    ) {
                        Text("Typed Sentence Check Karein")
                    }
                }
            }
        }

        item {
            Spacer(modifier = Modifier.height(4.dp))
            Button(
                onClick = onCompleteSection,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("complete_sprechen_btn"),
                shape = RoundedCornerShape(14.dp)
            ) {
                Icon(Icons.Rounded.CheckCircle, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text(if (isCompleted) "Sprechen Dobara Mukammal (+5 XP)" else "Sprechen Mukammal — Lesen Par Jayein (+25 XP)")
            }
            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}
