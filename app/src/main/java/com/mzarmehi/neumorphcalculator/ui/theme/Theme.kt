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
 * Extra colours used by the calculator surfaces. Material 3 does not model the
 * soft, tinted keycaps that Samsung's calculator uses, so they live here.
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
    val shadow: Color
)

val LightCalcPalette = CalcPalette(
    background = Color(0xFFEDF1F4),
    keyTop = Color(0xFFE4EFF6),
    keyBottom = Color(0xFFD2E1EB),
    keyPressedTop = Color(0xFFD4E5F0),
    keyPressedBottom = Color(0xFFC4D8E5),
    text = Color(0xFF15455C),
    muted = Color(0xFF5F7B8B),
    accent = Color(0xFF2E97BA),
    accentSoft = Color(0xFFD5E9F2),
    onAccent = Color(0xFFFFFFFF),
    danger = Color(0xFFB6423A),
    divider = Color(0xFFD9E3E9),
    shadow = Color(0xFF17465D)
)

val DarkCalcPalette = CalcPalette(
    background = Color(0xFF0F1418),
    keyTop = Color(0xFF242F36),
    keyBottom = Color(0xFF1B242A),
    keyPressedTop = Color(0xFF2D3A42),
    keyPressedBottom = Color(0xFF233137),
    text = Color(0xFFDCEAF2),
    muted = Color(0xFF93A9B6),
    accent = Color(0xFF4FB3D1),
    accentSoft = Color(0xFF1D3945),
    onAccent = Color(0xFF052430),
    danger = Color(0xFFFF8A7E),
    divider = Color(0xFF263239),
    shadow = Color(0xFF000000)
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
