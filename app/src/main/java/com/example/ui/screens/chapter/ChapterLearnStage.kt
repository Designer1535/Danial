package com.example.ui.screens.chapter

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.SlowMotionVideo
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material.icons.rounded.WarningAmber
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.audio.GermanTtsManager
import com.example.audio.VoiceSource
import com.example.data.course.ChapterFlowContent
import com.example.data.course.DialogueLine
import com.example.data.course.LearnWordSlide
import com.example.data.course.ShortGrammarTip
import com.example.data.course.Speaker
import com.example.data.course.WordGender
import com.example.ui.components.AudioSpeedButtons
import com.example.ui.components.CharacterDialogueBubbleRow
import com.example.ui.components.CharacterMood
import com.example.ui.components.CharacterTipCard
import com.example.ui.components.LivingCharacterAvatar
import com.example.ui.theme.LocalSemanticColors

@Composable
fun ChapterLearnStage(
    chapter: ChapterFlowContent,
    ttsManager: GermanTtsManager,
    isSpeaking: Boolean,
    activeSpeaker: Speaker?,
    activeDialogueIndex: Int?,
    onLearnFinished: () -> Unit,
    modifier: Modifier = Modifier
) {
    val wordCount = chapter.learnWords.size
    val grammarIndex = wordCount
    val dialogueIndex = wordCount + 1
    val totalSteps = wordCount + 2

    var step by rememberSaveable(chapter.unitId) { mutableIntStateOf(0) }
    val progress = (step + 1).toFloat() / totalSteps.toFloat()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 10.dp)
    ) {
        // Big clean Duolingo-style step header
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(999.dp),
                color = MaterialTheme.colorScheme.primaryContainer
            ) {
                Text(
                    text = "LEARN • No Score",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                )
            }
            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier
                    .weight(1f)
                    .height(10.dp)
                    .clip(RoundedCornerShape(999.dp)),
                color = MaterialTheme.colorScheme.primary,
                trackColor = MaterialTheme.colorScheme.surfaceVariant
            )
            Text(
                text = "${step + 1}/$totalSteps",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Box(modifier = Modifier.weight(1f)) {
            AnimatedContent(
                targetState = step,
                transitionSpec = {
                    val forward = targetState > initialState
                    (slideInHorizontally(tween(240)) { if (forward) it / 2 else -it / 2 } + fadeIn(tween(200))) togetherWith
                        (slideOutHorizontally(tween(220)) { if (forward) -it / 2 else it / 2 } + fadeOut(tween(180)))
                },
                label = "learn_slide"
            ) { current ->
                when {
                    current < wordCount -> {
                        val currentWord = chapter.learnWords[current]
                        LearnWordCardScreen(
                            word = currentWord,
                            isCharacterSpeaking = isSpeaking && activeSpeaker == currentWord.speaker,
                            onSpeak = { text, speaker, slow ->
                                ttsManager.speak(text, speaker = speaker, slow = slow)
                            }
                        )
                    }
                    current == grammarIndex -> LearnGrammarTipScreen(
                        tip = chapter.grammarTip,
                        isTeacherSpeaking = isSpeaking && activeSpeaker == chapter.grammarTip.speaker,
                        onSpeak = { text, slow ->
                            ttsManager.speak(text, speaker = chapter.grammarTip.speaker, slow = slow)
                        }
                    )
                    else -> LearnDialogueScreen(
                        unitId = chapter.unitId,
                        title = chapter.dialogueTitle,
                        lines = chapter.dialogueLines,
                        ttsManager = ttsManager,
                        isSpeaking = isSpeaking,
                        activeSpeaker = activeSpeaker,
                        activeDialogueIndex = activeDialogueIndex
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Clean bottom navigation controls (min 50dp touch target)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (step > 0) {
                OutlinedButton(
                    onClick = {
                        ttsManager.stop()
                        step--
                    },
                    modifier = Modifier
                        .height(52.dp)
                        .testTag("learn_prev_btn"),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                }
            }
            Button(
                onClick = {
                    ttsManager.stop()
                    if (step < dialogueIndex) {
                        step++
                    } else {
                        onLearnFinished()
                    }
                },
                modifier = Modifier
                    .weight(1f)
                    .height(52.dp)
                    .testTag("learn_next_btn"),
                shape = RoundedCornerShape(16.dp)
            ) {
                Text(
                    text = when (step) {
                        wordCount - 1 -> "See Grammar Tip"
                        grammarIndex -> "Play Dialogue"
                        dialogueIndex -> "Start Practice"
                        else -> "Next Word"
                    },
                    style = MaterialTheme.typography.titleMedium
                )
                Spacer(modifier = Modifier.width(6.dp))
                Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null)
            }
        }
    }
}

@Composable
private fun LearnWordCardScreen(
    word: LearnWordSlide,
    isCharacterSpeaking: Boolean,
    onSpeak: (String, Speaker, Boolean) -> Unit
) {
    val semantic = LocalSemanticColors.current
    val genderColor = when (word.gender) {
        WordGender.DER -> semantic.derBlue
        WordGender.DIE -> semantic.dieRed
        WordGender.DAS -> semantic.dasGreen
        WordGender.NONE -> MaterialTheme.colorScheme.primary
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "NEW WORD",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(14.dp))

        // Picture Illustration Badge
        WordPictureBadge(visualKey = word.visualKey)

        Spacer(modifier = Modifier.height(20.dp))

        // Big bold German word with color-coded article
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            if (word.gender != WordGender.NONE) {
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = genderColor.copy(alpha = 0.14f)
                ) {
                    Text(
                        text = word.gender.article,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = genderColor,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
                Spacer(modifier = Modifier.width(10.dp))
            }
            Text(
                text = word.german,
                style = MaterialTheme.typography.displaySmall,
                color = MaterialTheme.colorScheme.onBackground,
                textAlign = TextAlign.Center
            )
        }

        if (word.plural.isNotBlank()) {
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Plural: ${word.plural}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = word.romanUrduMeaning,
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.primary,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(18.dp))

        // Normal & Slow Audio buttons
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Button(
                onClick = { onSpeak(word.displayWithArticle, word.speaker, false) },
                contentPadding = PaddingValues(horizontal = 18.dp, vertical = 12.dp),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.testTag("learn_word_normal_${word.id}")
            ) {
                Icon(Icons.Rounded.PlayArrow, contentDescription = null, modifier = Modifier.size(20.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text("Listen")
            }
            OutlinedButton(
                onClick = { onSpeak(word.displayWithArticle, word.speaker, true) },
                contentPadding = PaddingValues(horizontal = 18.dp, vertical = 12.dp),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.testTag("learn_word_slow_${word.id}")
            ) {
                Icon(Icons.Rounded.SlowMotionVideo, contentDescription = null, modifier = Modifier.size(20.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text("Slow")
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Example Sentence Card
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .clickable { onSpeak(word.exampleGerman, word.speaker, false) }
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = word.exampleGerman,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(3.dp))
                    Text(
                        text = word.exampleRomanUrdu,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                IconButton(onClick = { onSpeak(word.exampleGerman, word.speaker, false) }) {
                    Icon(
                        Icons.Rounded.VolumeUp,
                        contentDescription = "Listen to sentence",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))
        CharacterTipCard(
            speaker = word.speaker,
            messageRomanUrdu = word.characterReactionRomanUrdu,
            label = "${word.speaker.displayName}'s Tip",
            isSpeaking = isCharacterSpeaking,
            onSpeak = { onSpeak(word.displayWithArticle, word.speaker, false) }
        )
        Spacer(modifier = Modifier.height(8.dp))
    }
}

@Composable
private fun LearnGrammarTipScreen(
    tip: ShortGrammarTip,
    isTeacherSpeaking: Boolean,
    onSpeak: (String, Boolean) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            LivingCharacterAvatar(
                speaker = tip.speaker,
                size = 54.dp,
                mood = if (isTeacherSpeaking) CharacterMood.SPEAKING else CharacterMood.THINKING,
                onClick = { tip.examples.firstOrNull()?.let { onSpeak(it.german, false) } }
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "1 SHORT GRAMMAR TIP",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.secondary,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = tip.title,
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
        }
        Text(
            text = tip.oneLineIdeaRomanUrdu,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Surface(
            shape = RoundedCornerShape(18.dp),
            color = MaterialTheme.colorScheme.primaryContainer,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = tip.formula,
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onPrimaryContainer,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(18.dp)
            )
        }

        tip.examples.forEach { ex ->
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(18.dp))
                    .clickable { onSpeak(ex.german, false) }
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = ex.german,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "${ex.highlightPart}  •  ${ex.romanUrdu}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                    IconButton(onClick = { onSpeak(ex.german, true) }) {
                        Icon(
                            Icons.Rounded.SlowMotionVideo,
                            contentDescription = "Listen slowly",
                            tint = MaterialTheme.colorScheme.secondary
                        )
                    }
                }
            }
        }

        Surface(
            shape = RoundedCornerShape(14.dp),
            color = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.7f),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.Top) {
                Icon(
                    Icons.Rounded.WarningAmber,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.error,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = tip.commonMistakeRomanUrdu,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onErrorContainer
                )
            }
        }
    }
}

@Composable
private fun LearnDialogueScreen(
    unitId: String,
    title: String,
    lines: List<DialogueLine>,
    ttsManager: GermanTtsManager,
    isSpeaking: Boolean,
    activeSpeaker: Speaker?,
    activeDialogueIndex: Int?
) {
    var showUrdu by rememberSaveable { mutableStateOf(true) }
    var manualActiveIndex by rememberSaveable(title) { mutableIntStateOf(-1) }
    val voiceSource by ttsManager.voiceSource.collectAsStateWithLifecycle()

    val activeLineGerman = when {
        activeDialogueIndex != null -> lines.getOrNull(activeDialogueIndex)?.german
        manualActiveIndex >= 0 -> lines.getOrNull(manualActiveIndex)?.german
        else -> null
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "LIVE ANIMATED DIALOGUE • 3D + 2D",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
            )
            if (voiceSource != VoiceSource.IDLE) {
                val badgeText = when (voiceSource) {
                    VoiceSource.LOADING_CLOUD -> "Loading HD…"
                    VoiceSource.GEMINI_LIVE -> "Gemini HD"
                    VoiceSource.GEMINI_CACHED -> "Cached HD"
                    VoiceSource.DEVICE_FALLBACK -> "Phone TTS"
                    VoiceSource.IDLE -> ""
                }
                Surface(
                    shape = RoundedCornerShape(999.dp),
                    color = MaterialTheme.colorScheme.primaryContainer
                ) {
                    Text(
                        text = badgeText,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
            }
        }
        Text(
            text = title,
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onBackground
        )

        // Realistic articulated 3D stage (auto-themed for each chapter, auto-falls back to 2D)
        CourseAnimatedStage(
            unitId = unitId,
            chapterTitle = title,
            dialogueLines = lines,
            isSpeaking = isSpeaking,
            activeSpeaker = activeSpeaker,
            activeSubtitleGerman = if (showUrdu) activeLineGerman else null,
            onCharacterTapped = { sp ->
                val line = lines.firstOrNull { it.speaker == sp }
                if (line != null) {
                    manualActiveIndex = lines.indexOf(line)
                    ttsManager.speak(line.german, speaker = sp, slow = false)
                }
            }
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            AudioSpeedButtons(
                isActive = (isSpeaking || voiceSource == VoiceSource.LOADING_CLOUD) && activeDialogueIndex != null,
                normalLabel = "Play Story",
                slowLabel = "Slow",
                onPlayNormal = {
                    manualActiveIndex = -1
                    ttsManager.playDialogue(lines, slow = false)
                },
                onPlaySlow = {
                    manualActiveIndex = -1
                    ttsManager.playDialogue(lines, slow = true)
                },
                onStop = { ttsManager.stop() }
            )
            OutlinedButton(
                onClick = { showUrdu = !showUrdu },
                modifier = Modifier.testTag("learn_dialogue_urdu_toggle")
            ) {
                Text(if (showUrdu) "Hide Notes" else "Show Notes")
            }
        }

        val anyDialoguePlaying = (isSpeaking || voiceSource == VoiceSource.LOADING_CLOUD) &&
            (activeDialogueIndex != null || manualActiveIndex >= 0)

        lines.forEachIndexed { idx, line ->
            val isLineSelected = when {
                activeDialogueIndex != null -> activeDialogueIndex == idx
                manualActiveIndex == idx && activeSpeaker == line.speaker -> true
                else -> false
            }
            val isLineLoading = isLineSelected && voiceSource == VoiceSource.LOADING_CLOUD
            val isLineSpeaking = isLineSelected && isSpeaking
            CharacterDialogueBubbleRow(
                speaker = line.speaker,
                primaryText = line.german,
                secondaryText = if (showUrdu) line.romanUrdu else null,
                isSpeaking = isLineSpeaking,
                mood = when {
                    isLineLoading -> CharacterMood.THINKING
                    isLineSpeaking -> CharacterMood.SPEAKING
                    else -> CharacterMood.IDLE
                },
                dimWhenInactive = anyDialoguePlaying && !isLineSelected,
                onSpeakNormal = {
                    manualActiveIndex = idx
                    ttsManager.speak(line.german, speaker = line.speaker, slow = false)
                },
                onSpeakSlow = {
                    manualActiveIndex = idx
                    ttsManager.speak(line.german, speaker = line.speaker, slow = true)
                }
            )
        }
        Spacer(modifier = Modifier.height(6.dp))
    }
}
