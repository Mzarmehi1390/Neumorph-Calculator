package com.mzarmehi.neumorphcalculator.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val Light = lightColorScheme(
    primary = Color(0xFF3478F6),
    onPrimary = Color.White,
    secondary = Color(0xFF526B91),
    background = Color(0xFFF7F7F7),
    surface = Color(0xFFF7F7F7),
    surfaceVariant = Color(0xFFE9EAEC),
    onSurface = Color(0xFF17191C),
    onSurfaceVariant = Color(0xFF777B82),
    error = Color(0xFFBA1A1A)
)

private val Dark = darkColorScheme(
    primary = Color(0xFF8AB4F8),
    onPrimary = Color(0xFF10213D),
    secondary = Color(0xFFB7C9E6),
    background = Color(0xFF17181B),
    surface = Color(0xFF202226),
    surfaceVariant = Color(0xFF303238),
    onSurface = Color(0xFFF1F1F1),
    onSurfaceVariant = Color(0xFFB2B5BB),
    error = Color(0xFFFFB4AB)
)

@Composable
fun NeumorphTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = if (isSystemInDarkTheme()) Dark else Light,
        content = content
    )
}
