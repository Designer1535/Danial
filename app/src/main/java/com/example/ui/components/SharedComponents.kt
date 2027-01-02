package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.SlowMotionVideo
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.R
import com.example.data.course.CefrLevel
import com.example.data.course.Speaker
import com.example.ui.theme.AliTint
import com.example.ui.theme.BrunoTint
import com.example.ui.theme.LenaTint
import com.example.ui.theme.OmarTint
import com.example.ui.theme.SaraTint
import com.example.ui.theme.WeberTint

fun speakerDrawable(speaker: Speaker): Int = when (speaker) {
    Speaker.SARA -> R.drawable.img_char_sara
    Speaker.ALI -> R.drawable.img_char_ali
    Speaker.HERR_WEBER -> R.drawable.img_char_weber
    Speaker.LENA -> R.drawable.img_char_lena
    Speaker.OMAR -> R.drawable.img_char_omar
    Speaker.BRUNO -> R.drawable.img_char_bruno
}

fun speakerAccentColor(speaker: Speaker): Color = when (speaker) {
    Speaker.SARA -> SaraTint
    Speaker.ALI -> AliTint
    Speaker.HERR_WEBER -> WeberTint
    Speaker.LENA -> LenaTint
    Speaker.OMAR -> OmarTint
    Speaker.BRUNO -> BrunoTint
}

@Composable
fun CharacterAvatar(
    speaker: Speaker,
    size: Dp = 44.dp,
    isHighlighted: Boolean = false,
    modifier: Modifier = Modifier
) {
    val drawableRes = speakerDrawable(speaker)
    val previewPainter = if (LocalInspectionMode.current) painterResource(drawableRes) else null
    val borderColor = if (isHighlighted) {
        MaterialTheme.colorScheme.secondary
    } else {
        speakerAccentColor(speaker).copy(alpha = 0.45f)
    }

    AsyncImage(
        model = drawableRes,
        contentDescription = "${speaker.displayName} (${speaker.roleRomanUrdu})",
        placeholder = previewPainter,
        error = previewPainter,
        contentScale = ContentScale.Crop,
        modifier = modifier
            .size(size)
            .clip(CircleShape)
            .border(
                width = if (isHighlighted) 3.dp else 1.5.dp,
                color = borderColor,
                shape = CircleShape
            )
    )
}

@Composable
fun CharacterTipCard(
    speaker: Speaker,
    messageRomanUrdu: String,
    label: String = "${speaker.displayName} • ${speaker.roleRomanUrdu}",
    mood: CharacterMood = CharacterMood.IDLE,
    isSpeaking: Boolean = false,
    onSpeak: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val effectiveMood = if (isSpeaking) CharacterMood.SPEAKING else mood
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top,
        horizontalArrangement = Arrangement.spacedBy(2.dp)
    ) {
        LivingCharacterAvatar(
            speaker = speaker,
            size = 48.dp,
            mood = effectiveMood,
            onClick = onSpeak
        )
        DuolingoSpeechBubble(
            speaker = speaker,
            primaryText = messageRomanUrdu,
            headerLabel = label,
            tailSide = BubbleTailSide.LEFT,
            isSpeaking = isSpeaking,
            onSpeakNormal = onSpeak,
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
fun LevelBadge(level: CefrLevel, modifier: Modifier = Modifier) {
    val (bg, fg) = when (level) {
        CefrLevel.A1 -> MaterialTheme.colorScheme.surfaceVariant to MaterialTheme.colorScheme.onSurfaceVariant
        CefrLevel.A2 -> MaterialTheme.colorScheme.primaryContainer to MaterialTheme.colorScheme.onPrimaryContainer
        CefrLevel.B1 -> MaterialTheme.colorScheme.secondaryContainer to MaterialTheme.colorScheme.onSecondaryContainer
        CefrLevel.B2 -> MaterialTheme.colorScheme.tertiaryContainer to MaterialTheme.colorScheme.onTertiaryContainer
    }
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(999.dp),
        color = bg
    ) {
        Text(
            text = level.code,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            color = fg,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
        )
    }
}

@Composable
fun StatsChipRow(
    streak: Int,
    totalXp: Int,
    todayXp: Int,
    dailyGoalXp: Int,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Surface(
            shape = RoundedCornerShape(999.dp),
            color = MaterialTheme.colorScheme.secondaryContainer
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Rounded.LocalFireDepartment,
                    contentDescription = "Daily streak",
                    tint = MaterialTheme.colorScheme.secondary,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = "${streak}d streak",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSecondaryContainer
                )
            }
        }
        Surface(
            shape = RoundedCornerShape(999.dp),
            color = MaterialTheme.colorScheme.primaryContainer
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Rounded.Star,
                    contentDescription = "Total points",
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = "$totalXp pts",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
        }
        Surface(
            shape = RoundedCornerShape(999.dp),
            color = MaterialTheme.colorScheme.surface.copy(alpha = 0.9f),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        ) {
            Text(
                text = "Today: $todayXp/$dailyGoalXp",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
            )
        }
    }
}

@Composable
fun AudioSpeedButtons(
    isActive: Boolean,
    normalLabel: String = "Normal",
    slowLabel: String = "Slow",
    onPlayNormal: () -> Unit,
    onPlaySlow: () -> Unit,
    onStop: () -> Unit,
    normalTag: String = "audio_normal_btn",
    slowTag: String = "audio_slow_btn",
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (isActive) {
            Button(
                onClick = onStop,
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.tertiary,
                    contentColor = MaterialTheme.colorScheme.onTertiary
                ),
                contentPadding = PaddingValues(horizontal = 14.dp, vertical = 10.dp),
                modifier = Modifier.testTag("audio_stop_btn")
            ) {
                Icon(Icons.Rounded.Stop, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text("Stop", style = MaterialTheme.typography.labelLarge)
            }
        } else {
            Button(
                onClick = onPlayNormal,
                contentPadding = PaddingValues(horizontal = 14.dp, vertical = 10.dp),
                modifier = Modifier.testTag(normalTag)
            ) {
                Icon(Icons.Rounded.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text(normalLabel, style = MaterialTheme.typography.labelLarge)
            }
            OutlinedButton(
                onClick = onPlaySlow,
                contentPadding = PaddingValues(horizontal = 14.dp, vertical = 10.dp),
                modifier = Modifier.testTag(slowTag)
            ) {
                Icon(Icons.Rounded.SlowMotionVideo, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text(slowLabel, style = MaterialTheme.typography.labelLarge)
            }
        }
    }
}

@Composable
fun SectionStatusHeaderCard(
    title: String,
    subtitleRomanUrdu: String,
    isCompleted: Boolean,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = subtitleRomanUrdu,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            if (isCompleted) {
                Spacer(modifier = Modifier.width(10.dp))
                Surface(
                    shape = RoundedCornerShape(999.dp),
                    color = MaterialTheme.colorScheme.primaryContainer
                ) {
                    Text(
                        text = "Done ✓",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                    )
                }
            }
        }
    }
}
