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
 * Black, white and neon-green palette. The neutrals follow the One UI
 * calculator surfaces (pure black canvas in dark mode, white in light mode)
 * while [accent] is the neon green used for the equals key and press glow.
 * [accentInk] is a readable green for small text drawn straight on the canvas.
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
    val accentInk: Color,
    val accentSoft: Color,
    val onAccent: Color,
    val danger: Color,
    val divider: Color,
    val shadow: Color,
    val highlight: Color
)

val LightCalcPalette = CalcPalette(
    background = Color(0xFFFFFFFF),
    keyTop = Color(0xFFFFFFFF),
    keyBottom = Color(0xFFE8F0EA),
    keyPressedTop = Color(0xFFDFE9E1),
    keyPressedBottom = Color(0xFFD2E0D6),
    text = Color(0xFF0A140E),
    muted = Color(0xFF5C6C62),
    accent = Color(0xFF3BE87A),
    accentInk = Color(0xFF067A3C),
    accentSoft = Color(0xFFDDF8E6),
    onAccent = Color(0xFF03130A),
    danger = Color(0xFFD93B3B),
    divider = Color(0xFFE3ECE5),
    shadow = Color(0xFFA9BEB0),
    highlight = Color(0xFFFFFFFF)
)

val DarkCalcPalette = CalcPalette(
    background = Color(0xFF000000),
    keyTop = Color(0xFF18211B),
    keyBottom = Color(0xFF0C110E),
    keyPressedTop = Color(0xFF0E1410),
    keyPressedBottom = Color(0xFF090D0A),
    text = Color(0xFFF3FFF6),
    muted = Color(0xFF9AA89F),
    accent = Color(0xFF6BFF8E),
    accentInk = Color(0xFF8CFFAB),
    accentSoft = Color(0xFF12261A),
    onAccent = Color(0xFF03130A),
    danger = Color(0xFFFF7B7B),
    divider = Color(0xFF1F2822),
    shadow = Color(0xFF000000),
    highlight = Color(0xFF48594D)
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
