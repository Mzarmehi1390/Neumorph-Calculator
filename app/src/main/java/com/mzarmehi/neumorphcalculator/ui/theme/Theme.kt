package com.mzarmehi.neumorphcalculator.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

/**
 * Colours sampled from the Samsung Calculator surface: the pale blue-grey
 * canvas, the tinted keycaps and the teal/red accents. The extra highlight
 * colour is only used to paint the soft neumorphic light edge.
 */
data class CalcPalette(
    val background: Color,
    val keyTop: Color,
    val keyBottom: Color,
    val keyPressedTop: Color,
    val keyPressedBottom: Color,
    val text: Color,
    val muted: Color,
    val accent: Color,
    val accentSoft: Color,
    val onAccent: Color,
    val danger: Color,
    val divider: Color,
    val shadow: Color,
    val highlight: Color
)

val LightCalcPalette = CalcPalette(
    background = Color(0xFFEDF1F4),
    keyTop = Color(0xFFE0EBF3),
    keyBottom = Color(0xFFD5E3EC),
    keyPressedTop = Color(0xFFD3E2EC),
    keyPressedBottom = Color(0xFFC9DAE5),
    text = Color(0xFF1E4F68),
    muted = Color(0xFF5E7A8A),
    accent = Color(0xFF309BBF),
    accentSoft = Color(0xFFD6E9F1),
    onAccent = Color(0xFFFFFFFF),
    danger = Color(0xFFB6413A),
    divider = Color(0xFFD7E1E7),
    shadow = Color(0xFF6E8798),
    highlight = Color(0xFFFFFFFF)
)

val DarkCalcPalette = CalcPalette(
    background = Color(0xFF10151A),
    keyTop = Color(0xFF232E35),
    keyBottom = Color(0xFF1B252B),
    keyPressedTop = Color(0xFF2A363D),
    keyPressedBottom = Color(0xFF223037),
    text = Color(0xFFDCEBF3),
    muted = Color(0xFF93A9B6),
    accent = Color(0xFF55BBD8),
    accentSoft = Color(0xFF1D3945),
    onAccent = Color(0xFF052430),
    danger = Color(0xFFFF8A7E),
    divider = Color(0xFF27333A),
    shadow = Color(0xFF000000),
    highlight = Color(0xFF41525C)
)

val LocalCalcPalette = staticCompositionLocalOf { LightCalcPalette }

@Composable
fun NeumorphTheme(content: @Composable () -> Unit) {
    val dark = isSystemInDarkTheme()
    val palette = if (dark) DarkCalcPalette else LightCalcPalette
    val scheme = if (dark) {
        darkColorScheme(
            primary = palette.accent,
            onPrimary = palette.onAccent,
            primaryContainer = palette.accentSoft,
            onPrimaryContainer = palette.text,
            secondary = palette.muted,
            onSecondary = palette.onAccent,
            secondaryContainer = palette.accentSoft,
            onSecondaryContainer = palette.text,
            background = palette.background,
            onBackground = palette.text,
            surface = palette.background,
            onSurface = palette.text,
            surfaceVariant = palette.keyTop,
            onSurfaceVariant = palette.muted,
            outline = palette.muted,
            outlineVariant = palette.divider,
            error = palette.danger,
            onError = palette.background
        )
    } else {
        lightColorScheme(
            primary = palette.accent,
            onPrimary = palette.onAccent,
            primaryContainer = palette.accentSoft,
            onPrimaryContainer = palette.text,
            secondary = palette.muted,
            onSecondary = palette.onAccent,
            secondaryContainer = palette.accentSoft,
            onSecondaryContainer = palette.text,
            background = palette.background,
            onBackground = palette.text,
            surface = palette.background,
            onSurface = palette.text,
            surfaceVariant = palette.keyTop,
            onSurfaceVariant = palette.muted,
            outline = palette.muted,
            outlineVariant = palette.divider,
            error = palette.danger,
            onError = palette.onAccent
        )
    }
    CompositionLocalProvider(LocalCalcPalette provides palette) {
        MaterialTheme(colorScheme = scheme, content = content)
    }
}
