package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.QuestionMark
import androidx.compose.material.icons.rounded.SlowMotionVideo
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.data.course.Speaker
import com.example.ui.theme.LocalSemanticColors
import kotlin.math.sin

enum class CharacterMood {
    IDLE,
    SPEAKING,
    HAPPY,
    THINKING,
    SAD
}

enum class BubbleTailSide {
    LEFT,
    RIGHT
}

/**
 * Duolingo-style animated character avatar with tactile ring, breathing idle motion,
 * talking bounce + expanding sound-wave pulse when speaking, and mood badges.
 */
@Composable
fun LivingCharacterAvatar(
    speaker: Speaker,
    size: Dp = 56.dp,
    mood: CharacterMood = CharacterMood.IDLE,
    onClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val accent = speakerAccentColor(speaker)
    val semantic = LocalSemanticColors.current
    val infinite = rememberInfiniteTransition(label = "living_char_${speaker.name}")

    // Idle gentle breathing float
    val breathFloat by infinite.animateFloat(
        initialValue = -1.5f,
        targetValue = 1.5f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1900, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "breath"
    )

    // Talking rapid bounce + playful tilt
    val talkBounce by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 320, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "talk_bounce"
    )

    val talkWave by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "talk_wave"
    )

    val targetScale = when (mood) {
        CharacterMood.SPEAKING -> 1.07f + talkBounce * 0.04f
        CharacterMood.HAPPY -> 1.12f
        CharacterMood.THINKING -> 1.0f
        CharacterMood.SAD -> 0.96f
        CharacterMood.IDLE -> 1.0f
    }
    val animatedScale by animateFloatAsState(
        targetValue = targetScale,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMediumLow
        ),
        label = "char_scale"
    )

    val translationYDp by animateDpAsState(
        targetValue = when (mood) {
            CharacterMood.SPEAKING -> (-4f * talkBounce).dp
            CharacterMood.HAPPY -> (-5f).dp
            CharacterMood.SAD -> 2.dp
            else -> breathFloat.dp
        },
        animationSpec = spring(dampingRatio = 0.65f, stiffness = Spring.StiffnessMediumLow),
        label = "char_offset_y"
    )

    val rotationDeg = when (mood) {
        CharacterMood.SPEAKING -> (talkBounce - 0.5f) * 6.5f
        CharacterMood.THINKING -> sin(breathFloat * 1.1f) * 4f
        CharacterMood.HAPPY -> -3.5f
        CharacterMood.SAD -> 3f
        CharacterMood.IDLE -> 0f
    }

    val ringColor = when (mood) {
        CharacterMood.SPEAKING -> accent
        CharacterMood.HAPPY -> semantic.success
        CharacterMood.THINKING -> MaterialTheme.colorScheme.secondary
        CharacterMood.SAD -> MaterialTheme.colorScheme.error
        CharacterMood.IDLE -> accent.copy(alpha = 0.45f)
    }

    val drawableRes = speakerDrawable(speaker)
    val previewPainter = if (LocalInspectionMode.current) painterResource(drawableRes) else null

    val clickableMod = if (onClick != null) {
        Modifier.clickable(
            role = Role.Button,
            interactionSource = remember { MutableInteractionSource() },
            indication = null,
            onClick = onClick
        )
    } else {
        Modifier
    }

    Box(
        modifier = modifier
            .size(size + 14.dp)
            .then(clickableMod),
        contentAlignment = Alignment.Center
    ) {
        // Sound-wave ripple ring when speaking or celebrating
        if (mood == CharacterMood.SPEAKING || mood == CharacterMood.HAPPY) {
            Canvas(modifier = Modifier.size(size + 14.dp)) {
                val baseRadius = size.toPx() * 0.5f
                val maxExpand = 7.dp.toPx()
                val waveRadius = baseRadius + talkWave * maxExpand
                drawCircle(
                    color = ringColor.copy(alpha = (1f - talkWave) * 0.55f),
                    radius = waveRadius,
                    style = Stroke(width = 3.dp.toPx())
                )
            }
        }

        // Tactile 3D shadow lip + portrait
        Box(
            modifier = Modifier
                .size(size)
                .offset(y = translationYDp)
                .graphicsLayer {
                    scaleX = animatedScale
                    scaleY = animatedScale
                    rotationZ = rotationDeg
                }
        ) {
            // Subtle darker lip underneath for Duolingo-style depth
            Box(
                modifier = Modifier
                    .size(size)
                    .offset(y = 3.dp)
                    .clip(CircleShape)
                    .background(ringColor.copy(alpha = 0.42f))
            )
            AsyncImage(
                model = drawableRes,
                contentDescription = "${speaker.displayName} (${speaker.roleRomanUrdu})",
                placeholder = previewPainter,
                error = previewPainter,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(size)
                    .clip(CircleShape)
                    .border(
                        width = if (mood == CharacterMood.IDLE) 2.5.dp else 3.5.dp,
                        color = ringColor,
                        shape = CircleShape
                    )
            )
        }

        // Tiny mood / equalizer badge at bottom-right
        AnimatedVisibility(
            visible = mood != CharacterMood.IDLE,
            enter = fadeIn(tween(180)),
            exit = fadeOut(tween(160)),
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .offset(x = (-1).dp, y = (-1).dp)
        ) {
            Surface(
                shape = CircleShape,
                color = when (mood) {
                    CharacterMood.SPEAKING -> accent
                    CharacterMood.HAPPY -> semantic.success
                    CharacterMood.THINKING -> MaterialTheme.colorScheme.secondary
                    CharacterMood.SAD -> MaterialTheme.colorScheme.error
                    CharacterMood.IDLE -> accent
                },
                border = BorderStroke(2.dp, MaterialTheme.colorScheme.surface),
                shadowElevation = 2.dp
            ) {
                Box(
                    modifier = Modifier.padding(4.dp),
                    contentAlignment = Alignment.Center
                ) {
                    when (mood) {
                        CharacterMood.SPEAKING -> AnimatedEqualizerBars(
                            barColor = Color.White,
                            barWidth = 2.5.dp,
                            maxHeight = 10.dp,
                            active = true
                        )
                        CharacterMood.HAPPY -> Icon(
                            Icons.Rounded.Check,
                            contentDescription = "Sahih!",
                            tint = Color.White,
                            modifier = Modifier.size(12.dp)
                        )
                        CharacterMood.THINKING -> Icon(
                            Icons.Rounded.QuestionMark,
                            contentDescription = "Soch raha hai",
                            tint = Color.White,
                            modifier = Modifier.size(12.dp)
                        )
                        CharacterMood.SAD -> Icon(
                            Icons.Rounded.AutoAwesome,
                            contentDescription = "Koshish jari rakhein",
                            tint = Color.White,
                            modifier = Modifier.size(12.dp)
                        )
                        CharacterMood.IDLE -> Unit
                    }
                }
            }
        }
    }
}

/**
 * Compact dancing audio equalizer indicator shown inside active speech bubbles.
 */
@Composable
fun AnimatedEqualizerBars(
    active: Boolean,
    barColor: Color = MaterialTheme.colorScheme.primary,
    barWidth: Dp = 3.dp,
    maxHeight: Dp = 14.dp,
    modifier: Modifier = Modifier
) {
    val infinite = rememberInfiniteTransition(label = "eq")
    val p1 by infinite.animateFloat(
        initialValue = 0.25f, targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(290), RepeatMode.Reverse),
        label = "eq1"
    )
    val p2 by infinite.animateFloat(
        initialValue = 0.9f, targetValue = 0.2f,
        animationSpec = infiniteRepeatable(tween(340), RepeatMode.Reverse),
        label = "eq2"
    )
    val p3 by infinite.animateFloat(
        initialValue = 0.35f, targetValue = 0.95f,
        animationSpec = infiniteRepeatable(tween(250), RepeatMode.Reverse),
        label = "eq3"
    )
    val p4 by infinite.animateFloat(
        initialValue = 0.8f, targetValue = 0.3f,
        animationSpec = infiniteRepeatable(tween(310), RepeatMode.Reverse),
        label = "eq4"
    )

    val levels = if (active) listOf(p1, p2, p3, p4) else listOf(0.35f, 0.55f, 0.35f, 0.45f)

    Row(
        modifier = modifier.height(maxHeight),
        horizontalArrangement = Arrangement.spacedBy(2.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        levels.forEach { lvl ->
            Box(
                modifier = Modifier
                    .width(barWidth)
                    .height((maxHeight * lvl).coerceAtLeast(3.dp))
                    .clip(RoundedCornerShape(999.dp))
                    .background(barColor)
            )
        }
    }
}

/**
 * Tactile Duolingo-style speech bubble with a directional triangle tail pointing to the speaker,
 * subtle 3D bottom edge, animated equalizer when speaking, and optional slow audio button.
 */
@Composable
fun DuolingoSpeechBubble(
    speaker: Speaker,
    primaryText: String,
    secondaryText: String? = null,
    headerLabel: String = speaker.displayName,
    tailSide: BubbleTailSide = BubbleTailSide.LEFT,
    isSpeaking: Boolean = false,
    onSpeakNormal: (() -> Unit)? = null,
    onSpeakSlow: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val accent = speakerAccentColor(speaker)
    val borderColor = if (isSpeaking) accent else MaterialTheme.colorScheme.outlineVariant
    val bgColor = if (isSpeaking) {
        accent.copy(alpha = 0.11f)
    } else {
        MaterialTheme.colorScheme.surface
    }
    val lipColor = if (isSpeaking) accent.copy(alpha = 0.55f) else MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.85f)

    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top
    ) {
        if (tailSide == BubbleTailSide.LEFT) {
            BubbleTailTriangle(
                pointingLeft = true,
                fillColor = bgColor,
                borderColor = borderColor,
                modifier = Modifier
                    .padding(top = 18.dp)
                    .offset(x = 1.5.dp)
            )
        }

        Column(modifier = Modifier.weight(1f)) {
            Box {
                // Crisp 3D bottom lip
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .matchParentSize()
                        .offset(y = 2.5.dp),
                    shape = RoundedCornerShape(20.dp),
                    color = lipColor
                ) {}

                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(20.dp))
                        .then(
                            if (onSpeakNormal != null) Modifier.clickable(onClick = onSpeakNormal)
                            else Modifier
                        ),
                    shape = RoundedCornerShape(20.dp),
                    color = bgColor,
                    border = BorderStroke(if (isSpeaking) 2.dp else 1.5.dp, borderColor)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 14.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    text = headerLabel,
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = accent
                                )
                                if (isSpeaking) {
                                    AnimatedEqualizerBars(
                                        active = true,
                                        barColor = accent,
                                        barWidth = 2.5.dp,
                                        maxHeight = 11.dp
                                    )
                                    Text(
                                        text = "Bol raha hai...",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = accent
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(3.dp))
                            Text(
                                text = primaryText,
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            if (!secondaryText.isNullOrBlank()) {
                                Spacer(modifier = Modifier.height(3.dp))
                                Text(
                                    text = secondaryText,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }

                        if (onSpeakNormal != null || onSpeakSlow != null) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                if (onSpeakNormal != null) {
                                    IconButton(onClick = onSpeakNormal) {
                                        Icon(
                                            Icons.Rounded.VolumeUp,
                                            contentDescription = "Sunain",
                                            tint = accent,
                                            modifier = Modifier.size(22.dp)
                                        )
                                    }
                                }
                                if (onSpeakSlow != null) {
                                    IconButton(onClick = onSpeakSlow) {
                                        Icon(
                                            Icons.Rounded.SlowMotionVideo,
                                            contentDescription = "Ahista sunain",
                                            tint = MaterialTheme.colorScheme.secondary,
                                            modifier = Modifier.size(20.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        if (tailSide == BubbleTailSide.RIGHT) {
            BubbleTailTriangle(
                pointingLeft = false,
                fillColor = bgColor,
                borderColor = borderColor,
                modifier = Modifier
                    .padding(top = 18.dp)
                    .offset(x = (-1.5).dp)
            )
        }
    }
}

@Composable
private fun BubbleTailTriangle(
    pointingLeft: Boolean,
    fillColor: Color,
    borderColor: Color,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier.size(width = 10.dp, height = 14.dp)) {
        val w = size.width
        val h = size.height
        val path = Path().apply {
            if (pointingLeft) {
                moveTo(w, 0f)
                lineTo(0f, h * 0.5f)
                lineTo(w, h)
                close()
            } else {
                moveTo(0f, 0f)
                lineTo(w, h * 0.5f)
                lineTo(0f, h)
                close()
            }
        }
        drawPath(path = path, color = fillColor)
        val strokePath = Path().apply {
            if (pointingLeft) {
                moveTo(w, 0f)
                lineTo(0f, h * 0.5f)
                lineTo(w, h)
            } else {
                moveTo(0f, 0f)
                lineTo(w, h * 0.5f)
                lineTo(0f, h)
            }
        }
        drawPath(path = strokePath, color = borderColor, style = Stroke(width = 1.6.dp.toPx()))
    }
}

/**
 * Full Duolingo Story row: places the living character avatar on the left (Sara, Herr Weber)
 * or right (Ali), connected seamlessly to a speaking speech bubble.
 */
@Composable
fun CharacterDialogueBubbleRow(
    speaker: Speaker,
    primaryText: String,
    secondaryText: String? = null,
    isSpeaking: Boolean = false,
    mood: CharacterMood = if (isSpeaking) CharacterMood.SPEAKING else CharacterMood.IDLE,
    dimWhenInactive: Boolean = false,
    onSpeakNormal: (() -> Unit)? = null,
    onSpeakSlow: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val isRightAligned = speaker == Speaker.ALI
    val alpha by animateFloatAsState(
        targetValue = if (dimWhenInactive && !isSpeaking) 0.72f else 1f,
        animationSpec = tween(220),
        label = "dlg_row_alpha"
    )

    Row(
        modifier = modifier
            .fillMaxWidth()
            .graphicsLayer { this.alpha = alpha },
        verticalAlignment = Alignment.Top,
        horizontalArrangement = Arrangement.spacedBy(2.dp)
    ) {
        if (!isRightAligned) {
            LivingCharacterAvatar(
                speaker = speaker,
                size = 50.dp,
                mood = mood,
                onClick = onSpeakNormal
            )
            DuolingoSpeechBubble(
                speaker = speaker,
                primaryText = primaryText,
                secondaryText = secondaryText,
                headerLabel = "${speaker.displayName} • ${speaker.roleRomanUrdu}",
                tailSide = BubbleTailSide.LEFT,
                isSpeaking = isSpeaking,
                onSpeakNormal = onSpeakNormal,
                onSpeakSlow = onSpeakSlow,
                modifier = Modifier.weight(1f)
            )
        } else {
            DuolingoSpeechBubble(
                speaker = speaker,
                primaryText = primaryText,
                secondaryText = secondaryText,
                headerLabel = "${speaker.displayName} • ${speaker.roleRomanUrdu}",
                tailSide = BubbleTailSide.RIGHT,
                isSpeaking = isSpeaking,
                onSpeakNormal = onSpeakNormal,
                onSpeakSlow = onSpeakSlow,
                modifier = Modifier.weight(1f)
            )
            LivingCharacterAvatar(
                speaker = speaker,
                size = 50.dp,
                mood = mood,
                onClick = onSpeakNormal
            )
        }
    }
}
