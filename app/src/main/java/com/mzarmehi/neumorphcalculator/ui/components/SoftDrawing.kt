package com.mzarmehi.neumorphcalculator.ui.components

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope

/** Paints a soft-edged circular shadow that fades to transparent. */
internal fun DrawScope.softCircle(center: Offset, radius: Float, spread: Float, color: Color) {
    if (spread <= 0f || color.alpha <= 0f) return
    val outer = radius + spread
    val solidStop = (radius / outer).coerceIn(0f, 0.95f)
    val brush = Brush.radialGradient(
        colorStops = arrayOf(
            0f to color,
            solidStop to color,
            1f to Color.Transparent
        ),
        center = center,
        radius = outer
    )
    drawCircle(brush = brush, radius = outer, center = center)
}
