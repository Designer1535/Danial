package com.example.ui.components

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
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
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.ui.theme.TealPrimaryLipLight

/**
 * Tactile Duolingo-style chunky 3D-lipped button that presses smoothly into its shadow lip.
 */
@Composable
fun ChunkyButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    containerColor: Color = MaterialTheme.colorScheme.primary,
    lipColor: Color = TealPrimaryLipLight,
    contentColor: Color = MaterialTheme.colorScheme.onPrimary,
    enabled: Boolean = true,
    isLoading: Boolean = false,
    lipHeight: Dp = 4.dp,
    cornerRadius: Dp = 16.dp,
    leadingContent: @Composable (() -> Unit)? = null
) {
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val actualLip = if (enabled) lipColor else MaterialTheme.colorScheme.outline
    val actualBg = if (enabled) containerColor else MaterialTheme.colorScheme.surfaceVariant
    val actualFg = if (enabled) contentColor else MaterialTheme.colorScheme.onSurfaceVariant
    val topOffset by animateDpAsState(
        targetValue = if (pressed && enabled) lipHeight else 0.dp,
        animationSpec = spring(stiffness = Spring.StiffnessHigh),
        label = "chunky_press"
    )
    val shape = RoundedCornerShape(cornerRadius)

    Box(
        modifier = modifier
            .height(52.dp + lipHeight)
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                enabled = enabled && !isLoading,
                role = Role.Button,
                onClick = onClick
            )
    ) {
        // Bottom 3D lip
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
                .align(Alignment.BottomCenter)
                .clip(shape)
                .background(actualLip)
        )
        // Top tactile face
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
                .offset(y = topOffset),
            shape = shape,
            color = actualBg,
            contentColor = actualFg
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 18.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                if (isLoading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(22.dp),
                        color = actualFg,
                        strokeWidth = 2.5.dp
                    )
                } else {
                    if (leadingContent != null) {
                        leadingContent()
                        Spacer(modifier = Modifier.width(8.dp))
                    }
                    Text(
                        text = text,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.ExtraBold,
                        color = actualFg
                    )
                }
            }
        }
    }
}

/**
 * Tactile Duolingo-style bordered secondary button with crisp 3D bottom lip.
 */
@Composable
fun ChunkyOutlinedButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    textColor: Color = MaterialTheme.colorScheme.secondary,
    enabled: Boolean = true,
    isLoading: Boolean = false,
    lipHeight: Dp = 4.dp,
    cornerRadius: Dp = 16.dp,
    leadingContent: @Composable (() -> Unit)? = null
) {
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val borderColor = MaterialTheme.colorScheme.outline
    val shape = RoundedCornerShape(cornerRadius)
    val topOffset by animateDpAsState(
        targetValue = if (pressed && enabled) lipHeight else 0.dp,
        animationSpec = spring(stiffness = Spring.StiffnessHigh),
        label = "chunky_outlined_press"
    )

    Box(
        modifier = modifier
            .height(52.dp + lipHeight)
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                enabled = enabled && !isLoading,
                role = Role.Button,
                onClick = onClick
            )
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
                .align(Alignment.BottomCenter)
                .clip(shape)
                .background(borderColor)
        )
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
                .offset(y = topOffset)
                .border(BorderStroke(2.dp, borderColor), shape),
            shape = shape,
            color = MaterialTheme.colorScheme.surface,
            contentColor = textColor
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 18.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                if (isLoading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(22.dp),
                        color = textColor,
                        strokeWidth = 2.5.dp
                    )
                } else {
                    if (leadingContent != null) {
                        leadingContent()
                        Spacer(modifier = Modifier.width(8.dp))
                    }
                    Text(
                        text = text,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.ExtraBold,
                        color = textColor
                    )
                }
            }
        }
    }
}

/**
 * Compact Duolingo-style top bar chip (streak flame, gold XP, level flag pill).
 */
@Composable
fun DuoStatPill(
    label: String,
    accentColor: Color,
    leading: @Composable () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f))
            .padding(horizontal = 10.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(5.dp)
    ) {
        leading()
        Text(
            text = label,
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.ExtraBold,
            color = accentColor
        )
    }
}
