package com.example.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat

private val LightColorScheme = lightColorScheme(
    primary = TealPrimaryLight,
    onPrimary = OnTealPrimaryLight,
    primaryContainer = TealContainerLight,
    onPrimaryContainer = OnTealContainerLight,
    secondary = AmberSecondaryLight,
    onSecondary = OnAmberSecondaryLight,
    secondaryContainer = AmberContainerLight,
    onSecondaryContainer = OnAmberContainerLight,
    tertiary = RoseTertiaryLight,
    onTertiary = OnRoseTertiaryLight,
    tertiaryContainer = RoseContainerLight,
    onTertiaryContainer = OnRoseTertiaryContainerLight,
    background = CreamBackgroundLight,
    onBackground = OnCreamLight,
    surface = SurfaceWhiteLight,
    onSurface = OnCreamLight,
    surfaceVariant = SurfaceVariantLight,
    onSurfaceVariant = OnSurfaceVariantLight,
    outline = OutlineLight,
    outlineVariant = OutlineVariantLight,
    error = RoseTertiaryLight,
    onError = OnRoseTertiaryLight,
    errorContainer = RoseContainerLight,
    onErrorContainer = OnRoseTertiaryContainerLight
)

private val DarkColorScheme = darkColorScheme(
    primary = TealPrimaryDark,
    onPrimary = OnTealPrimaryDark,
    primaryContainer = TealContainerDark,
    onPrimaryContainer = OnTealContainerDark,
    secondary = AmberSecondaryDark,
    onSecondary = OnAmberSecondaryDark,
    secondaryContainer = AmberContainerDark,
    onSecondaryContainer = OnAmberContainerDark,
    tertiary = RoseTertiaryDark,
    onTertiary = OnRoseTertiaryDark,
    tertiaryContainer = RoseContainerDark,
    onTertiaryContainer = OnRoseTertiaryContainerDark,
    background = MidnightBackgroundDark,
    onBackground = OnMidnightDark,
    surface = SurfaceDark,
    onSurface = OnMidnightDark,
    surfaceVariant = SurfaceVariantDark,
    onSurfaceVariant = OnSurfaceVariantDark,
    outline = OutlineDark,
    outlineVariant = OutlineVariantDark,
    error = RoseTertiaryDark,
    onError = OnRoseTertiaryDark,
    errorContainer = RoseContainerDark,
    onErrorContainer = OnRoseTertiaryContainerDark
)

@Immutable
data class SemanticColors(
    val derBlue: Color,
    val dieRed: Color,
    val dasGreen: Color,
    val success: Color,
    val successContainer: Color,
    val isDark: Boolean
)

val LocalSemanticColors = staticCompositionLocalOf {
    SemanticColors(
        derBlue = DerBlueLight,
        dieRed = DieRedLight,
        dasGreen = DasGreenLight,
        success = SuccessGreenLight,
        successContainer = SuccessGreenContainerLight,
        isDark = false
    )
}

val AppShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun DeutschSafarTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val semanticColors = if (darkTheme) {
        SemanticColors(
            derBlue = DerBlueDark,
            dieRed = DieRedDark,
            dasGreen = DasGreenDark,
            success = SuccessGreenDark,
            successContainer = SuccessGreenContainerDark,
            isDark = true
        )
    } else {
        SemanticColors(
            derBlue = DerBlueLight,
            dieRed = DieRedLight,
            dasGreen = DasGreenLight,
            success = SuccessGreenLight,
            successContainer = SuccessGreenContainerLight,
            isDark = false
        )
    }

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window ?: return@SideEffect
            val insetsController = WindowCompat.getInsetsController(window, view)
            insetsController.isAppearanceLightStatusBars = !darkTheme
            insetsController.isAppearanceLightNavigationBars = !darkTheme
        }
    }

    CompositionLocalProvider(LocalSemanticColors provides semanticColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = AppTypography,
            shapes = AppShapes,
            content = content
        )
    }
}
