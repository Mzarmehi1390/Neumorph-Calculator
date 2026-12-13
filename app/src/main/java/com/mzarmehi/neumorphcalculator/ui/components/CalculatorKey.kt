package com.mzarmehi.neumorphcalculator.ui.components

import androidx.compose.animation.core.animateFloatAsState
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
import androidx.compose.ui.draw.shadow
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
 * A single circular keycap. The soft drop shadow, tinted gradient and slight
 * press-in scale mirror Samsung's One UI calculator buttons.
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
        label = "calculator-key-scale"
    )

    val fill = when (style) {
        KeyStyle.Equals -> Brush.verticalGradient(
            listOf(palette.accent, lerp(palette.accent, Color.Black, 0.12f))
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

    val shadowColor = palette.shadow.copy(alpha = if (pressed) 0.18f else 0.30f)

    Box(
        modifier = modifier
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .shadow(
                elevation = if (pressed) 2.dp else 6.dp,
                shape = CircleShape,
                clip = false,
                ambientColor = shadowColor,
                spotColor = shadowColor
            )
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
