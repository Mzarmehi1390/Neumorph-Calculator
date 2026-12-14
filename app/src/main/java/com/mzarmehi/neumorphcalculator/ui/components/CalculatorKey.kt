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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mzarmehi.neumorphcalculator.ui.theme.LocalCalcPalette

enum class KeyStyle { Standard, Danger, Equals, Function }

/**
 * A restrained neumorphic keycap: a soft gradient face over a single, very
 * light shadow. Pressing squashes the cap like silicone in ~70 ms and lets a
 * quiet neon halo spread out behind it, so the depth appears on touch instead
 * of cluttering the resting screen.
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
        KeyStyle.Danger -> lerp(palette.keyTop, palette.danger, 0.10f) to
            lerp(palette.keyBottom, palette.danger, 0.08f)
        else -> palette.keyTop to palette.keyBottom
    }
    val top = when (style) {
        KeyStyle.Equals, KeyStyle.Danger -> lerp(face.first, Color.Black, 0.10f * press)
        else -> lerp(face.first, palette.keyPressedTop, press)
    }
    val bottom = when (style) {
        KeyStyle.Equals, KeyStyle.Danger -> lerp(face.second, Color.Black, 0.12f * press)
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
                scaleX = 1f + 0.018f * press
                scaleY = 1f - 0.05f * press
                translationY = 0.4.dp.toPx() * press
            }
            .drawBehind {
                val radius = size.minDimension / 2f
                val shadowSpread = (1.8f + 2.6f * press).dp.toPx()
                val shadowOffset = (0.8f + 0.7f * press).dp.toPx()

                softCircle(
                    center = center + Offset(0f, shadowOffset),
                    radius = radius * 0.97f,
                    spread = shadowSpread,
                    color = palette.shadow.copy(alpha = 0.16f + 0.07f * press)
                )
                if (press > 0.01f) {
                    softCircle(
                        center = center,
                        radius = radius,
                        spread = (7f * press).dp.toPx(),
                        color = glowColor.copy(alpha = 0.16f * press)
                    )
                }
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
