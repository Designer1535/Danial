package com.example.ui.screens.speaking

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Keyboard
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.SlowMotionVideo
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.audio.SpeechUiState
import com.example.data.speaking.PronunciationResult
import com.example.ui.components.ChunkyButton
import com.example.ui.components.ChunkyOutlinedButton
import com.example.ui.theme.AmberSecondaryLight
import com.example.ui.theme.AmberSecondaryLipLight
import com.example.ui.theme.DuoGold
import com.example.ui.theme.DuoGoldLip
import com.example.ui.theme.RoseTertiaryLight
import com.example.ui.theme.RoseTertiaryLipLight
import com.example.ui.theme.TealPrimaryLight
import com.example.ui.theme.TealPrimaryLipLight

@Composable
fun SpeakingStatsStrip(
    linesPracticed: Int,
    averageScore: Int,
    xpEarned: Int,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .testTag("speaking_stats_strip"),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        MiniMetricCard(
            label = "Lines",
            value = "$linesPracticed",
            accent = AmberSecondaryLight,
            modifier = Modifier.weight(1f)
        )
        MiniMetricCard(
            label = "Avg Score",
            value = if (linesPracticed > 0) "$averageScore%" else "—",
            accent = TealPrimaryLight,
            modifier = Modifier.weight(1f)
        )
        MiniMetricCard(
            label = "Session XP",
            value = "+$xpEarned",
            accent = DuoGoldLip,
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
private fun MiniMetricCard(
    label: String,
    value: String,
    accent: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.outline)
    ) {
        Column(
            modifier = Modifier.padding(vertical = 8.dp, horizontal = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.ExtraBold,
                color = accent
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun AudioPlaybackRow(
    onPlayNormal: () -> Unit,
    onPlaySlow: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        ChunkyOutlinedButton(
            text = "LISTEN",
            onClick = onPlayNormal,
            textColor = AmberSecondaryLight,
            lipHeight = 3.dp,
            leadingContent = {
                Icon(
                    imageVector = Icons.Rounded.VolumeUp,
                    contentDescription = "Listen normal speed",
                    tint = AmberSecondaryLight,
                    modifier = Modifier.size(20.dp)
                )
            },
            modifier = Modifier
                .weight(1f)
                .testTag("speaking_listen_normal_btn")
        )
        ChunkyOutlinedButton(
            text = "SLOW 0.7×",
            onClick = onPlaySlow,
            textColor = MaterialTheme.colorScheme.onSurface,
            lipHeight = 3.dp,
            leadingContent = {
                Icon(
                    imageVector = Icons.Rounded.SlowMotionVideo,
                    contentDescription = "Listen slow speed",
                    tint = MaterialTheme.colorScheme.secondary,
                    modifier = Modifier.size(20.dp)
                )
            },
            modifier = Modifier
                .weight(1f)
                .testTag("speaking_listen_slow_btn")
        )
    }
}

@Composable
fun SpeakingMicAndScorerPanel(
    targetGerman: String,
    speechState: SpeechUiState,
    micPermissionDenied: Boolean,
    result: PronunciationResult?,
    lastTranscript: String,
    onMicClick: () -> Unit,
    onSubmitTypedText: (String) -> Unit,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier
) {
    var showTypeFallback by remember(targetGerman) { mutableStateOf(false) }
    var typedInput by remember(targetGerman) { mutableStateOf("") }
    val isListening = speechState is SpeechUiState.Listening

    val pulse = rememberInfiniteTransition(label = "mic_pulse")
    val pulseScale by pulse.animateFloat(
        initialValue = 1f,
        targetValue = 1.16f,
        animationSpec = infiniteRepeatable(
            animation = tween(680, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "mic_pulse_scale"
    )

    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        // Big tactile Falou-style Mic button
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.size(96.dp)
        ) {
            if (isListening) {
                Box(
                    modifier = Modifier
                        .size(88.dp)
                        .scale(pulseScale)
                        .clip(CircleShape)
                        .background(RoseTertiaryLight.copy(alpha = 0.2f))
                        .border(3.dp, RoseTertiaryLight.copy(alpha = 0.5f), CircleShape)
                )
            }
            Surface(
                shape = CircleShape,
                color = if (isListening) RoseTertiaryLight else TealPrimaryLight,
                border = BorderStroke(
                    width = 3.dp,
                    color = if (isListening) RoseTertiaryLipLight else TealPrimaryLipLight
                ),
                modifier = Modifier
                    .size(72.dp)
                    .clip(CircleShape)
                    .clickable(onClick = onMicClick)
                    .testTag("speaking_mic_btn")
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = if (isListening) Icons.Rounded.Stop else Icons.Rounded.Mic,
                        contentDescription = if (isListening) "Stop listening" else "Tap to speak German",
                        tint = Color.White,
                        modifier = Modifier.size(34.dp)
                    )
                }
            }
        }

        val statusText = when (speechState) {
            is SpeechUiState.Idle -> if (micPermissionDenied) {
                "Mic permission denied — tap to grant or type below."
            } else {
                "Tap mic and say the German sentence out loud"
            }
            is SpeechUiState.Listening -> {
                if (speechState.partialText.isNotBlank()) "Hearing: \"${speechState.partialText}\""
                else "Listening in German (de-DE)…"
            }
            is SpeechUiState.Result -> "Heard: \"${speechState.transcript}\""
            is SpeechUiState.Error -> speechState.messageRomanUrdu
        }
        Text(
            text = statusText,
            style = MaterialTheme.typography.bodySmall,
            fontWeight = FontWeight.Medium,
            color = if (speechState is SpeechUiState.Error || micPermissionDenied) {
                RoseTertiaryLight
            } else {
                MaterialTheme.colorScheme.onSurfaceVariant
            },
            textAlign = TextAlign.Center
        )

        TextButton(
            onClick = { showTypeFallback = !showTypeFallback },
            modifier = Modifier.testTag("speaking_type_toggle_btn")
        ) {
            Icon(
                imageVector = Icons.Rounded.Keyboard,
                contentDescription = null,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(if (showTypeFallback) "Hide keyboard practice" else "Can't speak now? Type it instead")
        }

        AnimatedVisibility(visible = showTypeFallback) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = typedInput,
                    onValueChange = { typedInput = it },
                    label = { Text("Type the German sentence") },
                    placeholder = { Text(targetGerman, maxLines = 1) },
                    singleLine = false,
                    maxLines = 3,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("speaking_type_input")
                )
                ChunkyButton(
                    text = "CHECK PRONUNCIATION",
                    enabled = typedInput.isNotBlank(),
                    containerColor = AmberSecondaryLight,
                    lipColor = AmberSecondaryLipLight,
                    onClick = { onSubmitTypedText(typedInput) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("speaking_type_check_btn")
                )
            }
        }

        if (result != null) {
            PronunciationFeedbackCard(
                result = result,
                transcript = lastTranscript,
                onRetry = onRetry
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PronunciationFeedbackCard(
    result: PronunciationResult,
    transcript: String,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier
) {
    val accentColor = when {
        result.scorePercent >= 80 -> TealPrimaryLight
        result.scorePercent >= 50 -> DuoGoldLip
        else -> RoseTertiaryLight
    }
    val containerColor = when {
        result.scorePercent >= 80 -> MaterialTheme.colorScheme.primaryContainer
        result.scorePercent >= 50 -> DuoGold.copy(alpha = 0.16f)
        else -> MaterialTheme.colorScheme.errorContainer
    }

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .testTag("pronunciation_feedback_card"),
        shape = RoundedCornerShape(18.dp),
        color = containerColor,
        border = BorderStroke(2.dp, accentColor.copy(alpha = 0.55f))
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.CheckCircle,
                        contentDescription = null,
                        tint = accentColor,
                        modifier = Modifier.size(22.dp)
                    )
                    Text(
                        text = result.verdictTitle,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.ExtraBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
                Surface(
                    shape = RoundedCornerShape(999.dp),
                    color = accentColor
                ) {
                    Text(
                        text = "${result.scorePercent}%",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color.White,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                    )
                }
            }

            LinearProgressIndicator(
                progress = { (result.scorePercent / 100f).coerceIn(0f, 1f) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(RoundedCornerShape(999.dp)),
                color = accentColor,
                trackColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.6f)
            )

            Text(
                text = "Word-by-word match (${result.matchedCount}/${result.totalWords}):",
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                result.words.forEach { wf ->
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = if (wf.matched) {
                            TealPrimaryLight.copy(alpha = 0.2f)
                        } else {
                            RoseTertiaryLight.copy(alpha = 0.2f)
                        },
                        border = BorderStroke(
                            1.dp,
                            if (wf.matched) TealPrimaryLipLight else RoseTertiaryLight
                        )
                    ) {
                        Text(
                            text = wf.word,
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.ExtraBold,
                            color = if (wf.matched) TealPrimaryLipLight else RoseTertiaryLipLight,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                        )
                    }
                }
            }

            if (transcript.isNotBlank()) {
                Text(
                    text = "You said: \"$transcript\"",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Text(
                text = result.verdictTip,
                style = MaterialTheme.typography.bodySmall,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.onSurface
            )
            if (result.scorePercent < 90) {
                TextButton(onClick = onRetry) {
                    Text("Try this sentence again", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}
