package com.example.ui.screens.chapter

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Alarm
import androidx.compose.material.icons.rounded.Checkroom
import androidx.compose.material.icons.rounded.Coffee
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Mail
import androidx.compose.material.icons.rounded.MedicalServices
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Sell
import androidx.compose.material.icons.rounded.ShoppingBasket
import androidx.compose.material.icons.rounded.Shower
import androidx.compose.material.icons.rounded.Train
import androidx.compose.material.icons.rounded.Weekend
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.example.data.course.WordVisualKey
import kotlin.math.cos
import kotlin.math.sin

private data class VisualStyle(
    val icon: ImageVector,
    val bgTop: Color,
    val bgBottom: Color,
    val iconTint: Color,
    val accent: Color
)

@Composable
fun WordPictureBadge(
    visualKey: WordVisualKey,
    modifier: Modifier = Modifier
) {
    val style = when (visualKey) {
        WordVisualKey.ALARM_CLOCK -> VisualStyle(
            icon = Icons.Rounded.Alarm,
            bgTop = Color(0xFFFFF1D6),
            bgBottom = Color(0xFFFDE2A7),
            iconTint = Color(0xFFB45309),
            accent = Color(0xFFF59E0B)
        )
        WordVisualKey.COFFEE_BREAKFAST -> VisualStyle(
            icon = Icons.Rounded.Coffee,
            bgTop = Color(0xFFFCEEE3),
            bgBottom = Color(0xFFF3D5C1),
            iconTint = Color(0xFF7C2D12),
            accent = Color(0xFFEA580C)
        )
        WordVisualKey.SHOWER -> VisualStyle(
            icon = Icons.Rounded.Shower,
            bgTop = Color(0xFFE0F4F4),
            bgBottom = Color(0xFFBDE6E5),
            iconTint = Color(0xFF0F4C4C),
            accent = Color(0xFF14B8A6)
        )
        WordVisualKey.GET_DRESSED -> VisualStyle(
            icon = Icons.Rounded.Checkroom,
            bgTop = Color(0xFFE8EDFA),
            bgBottom = Color(0xFFCDD8F6),
            iconTint = Color(0xFF1D4ED8),
            accent = Color(0xFF3B82F6)
        )
        WordVisualKey.PUNCTUAL_WATCH -> VisualStyle(
            icon = Icons.Rounded.Schedule,
            bgTop = Color(0xFFE2F5EA),
            bgBottom = Color(0xFFBCE8CF),
            iconTint = Color(0xFF065F46),
            accent = Color(0xFF10B981)
        )
        WordVisualKey.OFFICE_MEETING -> VisualStyle(
            icon = Icons.Rounded.Groups,
            bgTop = Color(0xFFE8EEF6),
            bgBottom = Color(0xFFCBD8EA),
            iconTint = Color(0xFF1E3A5F),
            accent = Color(0xFF3B82F6)
        )
        WordVisualKey.SOFA_EVENING -> VisualStyle(
            icon = Icons.Rounded.Weekend,
            bgTop = Color(0xFFF9E6EA),
            bgBottom = Color(0xFFF2C8D1),
            iconTint = Color(0xFF9F1239),
            accent = Color(0xFFE11D48)
        )
        WordVisualKey.SHOPPING_BAG -> VisualStyle(
            icon = Icons.Rounded.ShoppingBasket,
            bgTop = Color(0xFFFFF4DE),
            bgBottom = Color(0xFFFCE0B2),
            iconTint = Color(0xFF92400E),
            accent = Color(0xFFF59E0B)
        )
        WordVisualKey.HOME_KEY -> VisualStyle(
            icon = Icons.Rounded.Home,
            bgTop = Color(0xFFE3F2FD),
            bgBottom = Color(0xFFBBDEFB),
            iconTint = Color(0xFF0A3665),
            accent = Color(0xFF1D4ED8)
        )
        WordVisualKey.MAP_COMPASS -> VisualStyle(
            icon = Icons.Rounded.Explore,
            bgTop = Color(0xFFE0F7FA),
            bgBottom = Color(0xFFB2EBF2),
            iconTint = Color(0xFF006064),
            accent = Color(0xFF0097A7)
        )
        WordVisualKey.PRICE_TAG -> VisualStyle(
            icon = Icons.Rounded.Sell,
            bgTop = Color(0xFFFCE4EC),
            bgBottom = Color(0xFFF8BBD0),
            iconTint = Color(0xFF9F1239),
            accent = Color(0xFFE11D48)
        )
        WordVisualKey.BOOK_QUESTION -> VisualStyle(
            icon = Icons.Rounded.MenuBook,
            bgTop = Color(0xFFEDE7F6),
            bgBottom = Color(0xFFD1C4E9),
            iconTint = Color(0xFF4527A0),
            accent = Color(0xFF7E57C2)
        )
        WordVisualKey.MEDICAL_CROSS -> VisualStyle(
            icon = Icons.Rounded.MedicalServices,
            bgTop = Color(0xFFFFEBEE),
            bgBottom = Color(0xFFFFCDD2),
            iconTint = Color(0xFFB71C1C),
            accent = Color(0xFFE53935)
        )
        WordVisualKey.WORK_EMAIL -> VisualStyle(
            icon = Icons.Rounded.Mail,
            bgTop = Color(0xFFE8EAF6),
            bgBottom = Color(0xFFC5CAE9),
            iconTint = Color(0xFF1A237E),
            accent = Color(0xFF3949AB)
        )
        WordVisualKey.TRAIN_TRAVEL -> VisualStyle(
            icon = Icons.Rounded.Train,
            bgTop = Color(0xFFE0F2F1),
            bgBottom = Color(0xFFB2DFDB),
            iconTint = Color(0xFF004D40),
            accent = Color(0xFF00897B)
        )
        WordVisualKey.HOBBY_MEDIA -> VisualStyle(
            icon = Icons.Rounded.MusicNote,
            bgTop = Color(0xFFF3E5F5),
            bgBottom = Color(0xFFE1BEE7),
            iconTint = Color(0xFF6A1B9A),
            accent = Color(0xFFAB47BC)
        )
    }

    Box(
        modifier = modifier
            .size(136.dp)
            .clip(RoundedCornerShape(34.dp))
            .background(Brush.verticalGradient(listOf(style.bgTop, style.bgBottom))),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            drawCircle(
                color = style.accent.copy(alpha = 0.18f),
                radius = size.minDimension * 0.44f,
                center = Offset(size.width * 0.85f, size.height * 0.18f)
            )
            drawCircle(
                color = style.accent.copy(alpha = 0.14f),
                radius = size.minDimension * 0.30f,
                center = Offset(size.width * 0.16f, size.height * 0.86f)
            )
        }
        Surface(
            modifier = Modifier.size(76.dp),
            shape = CircleShape,
            color = Color.White.copy(alpha = 0.78f)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = style.icon,
                    contentDescription = null,
                    tint = style.iconTint,
                    modifier = Modifier.size(44.dp)
                )
            }
        }
    }
}

@Composable
fun ConfettiCelebrationBurst(modifier: Modifier = Modifier) {
    val infiniteTransition = rememberInfiniteTransition(label = "confetti")
    val phase by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2800, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "confetti_phase"
    )

    val colors = listOf(
        Color(0xFFF59E0B),
        Color(0xFF0F766E),
        Color(0xFFE11D48),
        Color(0xFF10B981),
        Color(0xFF3B82F6)
    )

    Canvas(modifier = modifier) {
        val count = 22
        for (i in 0 until count) {
            val baseX = ((i * 73) % 100) / 100f
            val speed = 0.6f + ((i * 19) % 10) / 12f
            val progress = (phase * speed + (i * 0.13f)) % 1f
            val x = size.width * baseX + sin(progress * 6.28f + i) * 18f
            val y = size.height * progress
            val r = 5f + (i % 4) * 2.5f
            drawCircle(
                color = colors[i % colors.size].copy(alpha = (1f - progress * 0.7f).coerceIn(0.1f, 0.9f)),
                radius = r,
                center = Offset(x, y)
            )
            if (i % 3 == 0) {
                val dx = cos(progress * 6.28f + i) * 8f
                drawLine(
                    color = colors[(i + 2) % colors.size].copy(alpha = 0.65f),
                    start = Offset(x - dx, y - 5f),
                    end = Offset(x + dx, y + 5f),
                    strokeWidth = 4f
                )
            }
        }
    }
}
