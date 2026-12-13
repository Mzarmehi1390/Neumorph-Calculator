package com.mzarmehi.neumorphcalculator.ui.components

import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.mzarmehi.neumorphcalculator.ui.theme.LocalCalcPalette

/** Small, borderless icon button that matches the One UI toolbar glyphs. */
@Composable
fun GlyphButton(
    contentDescription: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit
) {
    val palette = LocalCalcPalette.current
    val interaction = remember { MutableInteractionSource() }
    val pressed by interaction.collectIsPressedAsState()
    val press by animateFloatAsState(
        targetValue = if (pressed) 1f else 0f,
        animationSpec = if (pressed) {
            tween(durationMillis = 60, easing = LinearOutSlowInEasing)
        } else {
            spring(
                dampingRatio = 0.86f,
                stiffness = 3200f,
                visibilityThreshold = 0.001f
            )
        },
        label = "glyph-button-press"
    )
    Box(
        modifier = modifier
            .size(40.dp)
            .graphicsLayer {
                scaleX = 1f + 0.015f * press
                scaleY = 1f - 0.05f * press
            }
            .drawBehind {
                val radius = size.minDimension / 2f - 1.dp.toPx()
                val spread = (3.2f - 1.7f * press).dp.toPx()
                val offset = (2.2f - 1.2f * press).dp.toPx()
                softCircle(
                    center = center + Offset(-offset, -offset),
                    radius = radius,
                    spread = spread,
                    color = palette.highlight.copy(alpha = 0.55f - 0.25f * press)
                )
                softCircle(
                    center = center + Offset(offset, offset),
                    radius = radius,
                    spread = spread,
                    color = palette.shadow.copy(alpha = 0.38f - 0.14f * press)
                )
                drawCircle(
                    brush = Brush.verticalGradient(
                        listOf(palette.keyTop, palette.keyBottom)
                    ),
                    radius = radius
                )
                if (press > 0.01f) {
                    drawCircle(
                        color = palette.accent.copy(alpha = 0.16f * press),
                        radius = radius
                    )
                }
            }
            .clip(CircleShape)
            .clickable(
                interactionSource = interaction,
                indication = null,
                role = Role.Button,
                onClickLabel = contentDescription,
                onClick = onClick
            ),
        contentAlignment = Alignment.Center,
        content = content
    )
}

@Composable
fun HistoryGlyph(modifier: Modifier = Modifier, tint: Color) {
    Canvas(modifier) {
        val s = size.minDimension
        val stroke = Stroke(width = s * 0.07f, cap = StrokeCap.Round, join = StrokeJoin.Round)
        drawCircle(color = tint, radius = s * 0.36f, style = stroke)
        drawLine(
            color = tint,
            start = Offset(s * 0.5f, s * 0.5f),
            end = Offset(s * 0.5f, s * 0.30f),
            strokeWidth = s * 0.075f,
            cap = StrokeCap.Round
        )
        drawLine(
            color = tint,
            start = Offset(s * 0.5f, s * 0.5f),
            end = Offset(s * 0.66f, s * 0.5f),
            strokeWidth = s * 0.075f,
            cap = StrokeCap.Round
        )
    }
}

@Composable
fun RulerGlyph(modifier: Modifier = Modifier, tint: Color) {
    Canvas(modifier) {
        val s = size.minDimension
        val stroke = Stroke(width = s * 0.07f, cap = StrokeCap.Round, join = StrokeJoin.Round)
        drawRoundRect(
            color = tint,
            topLeft = Offset(s * 0.10f, s * 0.30f),
            size = Size(s * 0.80f, s * 0.40f),
            cornerRadius = CornerRadius(s * 0.08f, s * 0.08f),
            style = stroke
        )
        listOf(0.27f, 0.41f, 0.55f, 0.69f, 0.83f).forEachIndexed { index, x ->
            val length = if (index % 2 == 0) s * 0.14f else s * 0.09f
            drawLine(
                color = tint,
                start = Offset(s * x, s * 0.30f),
                end = Offset(s * x, s * 0.30f + length),
                strokeWidth = s * 0.06f,
                cap = StrokeCap.Round
            )
        }
    }
}

@Composable
fun DeleteGlyph(modifier: Modifier = Modifier, tint: Color) {
    Canvas(modifier) {
        val s = size.minDimension
        val stroke = Stroke(width = s * 0.075f, cap = StrokeCap.Round, join = StrokeJoin.Round)
        val body = Path().apply {
            moveTo(s * 0.36f, s * 0.22f)
            lineTo(s * 0.88f, s * 0.22f)
            lineTo(s * 0.88f, s * 0.78f)
            lineTo(s * 0.36f, s * 0.78f)
            lineTo(s * 0.12f, s * 0.50f)
            close()
        }
        drawPath(path = body, color = tint, style = stroke)
        drawLine(
            color = tint,
            start = Offset(s * 0.47f, s * 0.38f),
            end = Offset(s * 0.69f, s * 0.62f),
            strokeWidth = s * 0.075f,
            cap = StrokeCap.Round
        )
        drawLine(
            color = tint,
            start = Offset(s * 0.69f, s * 0.38f),
            end = Offset(s * 0.47f, s * 0.62f),
            strokeWidth = s * 0.075f,
            cap = StrokeCap.Round
        )
    }
}

@Composable
fun BackGlyph(modifier: Modifier = Modifier, tint: Color) {
    Canvas(modifier) {
        val s = size.minDimension
        val width = s * 0.08f
        drawLine(
            color = tint,
            start = Offset(s * 0.62f, s * 0.22f),
            end = Offset(s * 0.34f, s * 0.50f),
            strokeWidth = width,
            cap = StrokeCap.Round
        )
        drawLine(
            color = tint,
            start = Offset(s * 0.34f, s * 0.50f),
            end = Offset(s * 0.62f, s * 0.78f),
            strokeWidth = width,
            cap = StrokeCap.Round
        )
    }
}
