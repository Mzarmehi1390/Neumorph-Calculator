package com.mzarmehi.neumorphcalculator.ui.theme
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
private val Light = lightColorScheme(primary = Color(0xFF526D9C), onPrimary = Color.White, secondary = Color(0xFF7187AD), background = Color(0xFFE9EDF4), surface = Color(0xFFE9EDF4), surfaceVariant = Color(0xFFDCE2EC), onSurface = Color(0xFF202A3A), onSurfaceVariant = Color(0xFF69758A))
private val Dark = darkColorScheme(primary = Color(0xFF9BB8F0), onPrimary = Color(0xFF14233E), secondary = Color(0xFFADC2E8), background = Color(0xFF171D28), surface = Color(0xFF202938), surfaceVariant = Color(0xFF293548), onSurface = Color(0xFFE5ECF7), onSurfaceVariant = Color(0xFFA6B3C8))
@Composable fun NeumorphTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = if (isSystemInDarkTheme()) Dark else Light, content = content)
}
