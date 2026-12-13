package com.mzarmehi.neumorphcalculator.ui.components

import androidx.compose.animation.core.LinearOutSlowInEasing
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
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mzarmehi.neumorphcalculator.ui.theme.LocalCalcPalette

enum class KeyStyle { Standard, Danger, Equals, Function }

/**
 * A soft, three-dimensional keycap. The face is a vertical gradient over two
 * radial shadows, with a light rim on the top-left and a dark rim on the
 * bottom-right. Pressing squashes the cap like a silicone button: it reacts in
 * ~70 ms, loses its depth and blooms a small neon halo.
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
    val press by animateFloatAsState(
        targetValue = if (pressed) 1f else 0f,
        animationSpec = if (pressed) {
            tween(durationMillis = 70, easing = LinearOutSlowInEasing)
        } else {
            spring(
                dampingRatio = 0.86f,
                stiffness = 3200f,
                visibilityThreshold = 0.001f
            )
        },
        label = "calculator-key-press"
    )

    val face = when (style) {
        KeyStyle.Equals -> lerp(palette.accent, Color.White, 0.10f) to
            lerp(palette.accent, Color.Black, 0.18f)
        KeyStyle.Danger -> lerp(palette.keyTop, palette.danger, 0.12f) to
            lerp(palette.keyBottom, palette.danger, 0.09f)
        else -> palette.keyTop to palette.keyBottom
    }
    val top = when (style) {
        KeyStyle.Equals, KeyStyle.Danger -> lerp(face.first, Color.Black, 0.12f * press)
        else -> lerp(face.first, palette.keyPressedTop, press)
    }
    val bottom = when (style) {
        KeyStyle.Equals, KeyStyle.Danger -> lerp(face.second, Color.Black, 0.14f * press)
        else -> lerp(face.second, palette.keyPressedBottom, press)
    }
    val fill = Brush.verticalGradient(listOf(top, bottom))
    val glowColor = if (style == KeyStyle.Danger) palette.danger else palette.accent

    val foreground = when (style) {
        KeyStyle.Equals -> palette.onAccent
        KeyStyle.Danger -> palette.danger
        KeyStyle.Function -> palette.text
        KeyStyle.Standard -> palette.text
    }

    Box(
        modifier = modifier
            .graphicsLayer {
                scaleX = 1f + 0.02f * press
                scaleY = 1f - 0.055f * press
                translationY = 0.6.dp.toPx() * press
            }
            .drawBehind {
                val radius = size.minDimension / 2f
                val spread = lerpDp(7f, 2.5f, press).dp.toPx()
                val offset = lerpDp(4f, 1f, press).dp.toPx()

                if (press > 0.01f) {
                    softCircle(
                        center = center,
                        radius = radius,
                        spread = spread * 2.4f,
                        color = glowColor.copy(alpha = 0.30f * press)
                    )
                }
                softCircle(
                    center = center + Offset(0f, offset * 1.6f),
                    radius = radius * 0.94f,
                    spread = spread * 1.5f,
                    color = palette.shadow.copy(alpha = 0.20f)
                )
                softCircle(
                    center = center + Offset(-offset, -offset),
                    radius = radius,
                    spread = spread,
                    color = palette.highlight.copy(alpha = 0.70f - 0.40f * press)
                )
                softCircle(
                    center = center + Offset(offset, offset),
                    radius = radius,
                    spread = spread,
                    color = palette.shadow.copy(alpha = 0.46f - 0.20f * press)
                )
            }
            .background(fill, CircleShape)
            .clip(CircleShape)
            .drawWithContent {
                drawContent()
                val inset = 1.dp.toPx()
                val rimSize = Size(size.width - inset * 2f, size.height - inset * 2f)
                val stroke = Stroke(width = 1.1.dp.toPx())
                drawArc(
                    color = palette.highlight.copy(alpha = 0.55f - 0.30f * press),
                    startAngle = 190f,
                    sweepAngle = 115f,
                    useCenter = false,
                    topLeft = Offset(inset, inset),
                    size = rimSize,
                    style = stroke
                )
                drawArc(
                    color = palette.shadow.copy(alpha = 0.16f + 0.16f * press),
                    startAngle = 5f,
                    sweepAngle = 150f,
                    useCenter = false,
                    topLeft = Offset(inset, inset),
                    size = rimSize,
                    style = stroke
                )
                if (press > 0.01f) {
                    drawArc(
                        color = palette.shadow.copy(alpha = 0.22f * press),
                        startAngle = 185f,
                        sweepAngle = 140f,
                        useCenter = false,
                        topLeft = Offset(inset, inset),
                        size = rimSize,
                        style = stroke
                    )
                }
            }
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

private fun lerpDp(start: Float, stop: Float, fraction: Float): Float =
    start + (stop - start) * fraction
