package com.mzarmehi.neumorphcalculator.ui.components

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mzarmehi.neumorphcalculator.ui.theme.LocalCalcPalette

enum class KeyStyle { Standard, Danger, Equals, Function }

/**
 * A circular neumorphic keycap. Two soft radial shadows (light from the
 * top-left, dark towards the bottom-right) sit behind a tinted key face, and a
 * teal halo blooms while the key is held.
 */
@Composable
fun CalculatorKey(
    label: String,
    modifier: Modifier = Modifier,
    style: KeyStyle = KeyStyle.Standard,
    textSize: TextUnit = 30.sp,
    icon: (@Composable () -> Unit)? = null,
    onClick: () -> Unit
) {
    val palette = LocalCalcPalette.current
    val interaction = remember { MutableInteractionSource() }
    val pressed by interaction.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (pressed) 0.94f else 1f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMediumLow
        ),
        label = "calculator-key-scale"
    )
    val glow by animateFloatAsState(
        targetValue = if (pressed) 1f else 0f,
        animationSpec = tween(140),
        label = "calculator-key-glow"
    )

    val fill = when (style) {
        KeyStyle.Equals -> Brush.verticalGradient(
            listOf(palette.accent, lerp(palette.accent, Color.Black, 0.14f))
        )
        KeyStyle.Function -> Brush.verticalGradient(
            listOf(palette.keyTop, palette.keyBottom)
        )
        else -> if (pressed) {
            Brush.verticalGradient(listOf(palette.keyPressedTop, palette.keyPressedBottom))
        } else {
            Brush.verticalGradient(listOf(palette.keyTop, palette.keyBottom))
        }
    }

    val foreground = when (style) {
        KeyStyle.Equals -> palette.onAccent
        KeyStyle.Danger -> palette.danger
        KeyStyle.Function -> palette.text
        KeyStyle.Standard -> palette.text
    }

    Box(
        modifier = modifier
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .drawBehind {
                val radius = size.minDimension / 2f
                val spread = if (pressed) 3.dp.toPx() else 6.dp.toPx()
                val offset = if (pressed) 1.5.dp.toPx() else 3.dp.toPx()

                if (glow > 0.01f) {
                    softCircle(
                        center = center,
                        radius = radius,
                        spread = spread * 2.2f,
                        color = palette.accent.copy(alpha = 0.28f * glow)
                    )
                }
                softCircle(
                    center = center + Offset(-offset, -offset),
                    radius = radius,
                    spread = spread,
                    color = palette.highlight.copy(alpha = if (pressed) 0.28f else 0.62f)
                )
                softCircle(
                    center = center + Offset(offset, offset),
                    radius = radius,
                    spread = spread,
                    color = palette.shadow.copy(alpha = if (pressed) 0.20f else 0.42f)
                )
            }
            .background(fill, CircleShape)
            .clip(CircleShape)
            .clickable(
                interactionSource = interaction,
                indication = null,
                role = Role.Button,
                onClickLabel = label.ifBlank { "Delete" },
                onClick = onClick
            ),
        contentAlignment = Alignment.Center
    ) {
        if (icon != null) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { icon() }
        } else {
            Text(
                text = label,
                color = foreground,
                fontSize = textSize,
                fontWeight = if (style == KeyStyle.Equals) FontWeight.Medium else FontWeight.Normal,
                maxLines = 1
            )
        }
    }
}

private fun DrawScope.softCircle(center: Offset, radius: Float, spread: Float, color: Color) {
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
