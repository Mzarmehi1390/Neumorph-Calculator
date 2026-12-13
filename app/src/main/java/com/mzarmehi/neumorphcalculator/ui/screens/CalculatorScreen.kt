package com.mzarmehi.neumorphcalculator.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.draw.clip
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mzarmehi.neumorphcalculator.ui.CalculatorState
import com.mzarmehi.neumorphcalculator.ui.components.NeumorphicKey
import java.text.DecimalFormat
import java.text.DecimalFormatSymbols
import java.util.Locale

@Composable
fun CalculatorScreen(
    state: CalculatorState,
    onPress: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val haptic = LocalHapticFeedback.current
    val memoryText = state.memory?.let {
        DecimalFormat("0.##########", DecimalFormatSymbols(Locale.US)).format(it)
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(
            Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                "Calculator",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.SemiBold
            )
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                AssistChip(
                    onClick = { onPress("SCI") },
                    label = { Text(if (state.scientific) "Scientific" else "Basic") }
                )
                AssistChip(
                    onClick = { onPress("DEG") },
                    label = { Text(if (state.degrees) "DEG" else "RAD") }
                )
            }
        }

        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            listOf("MC", "MR", "M+", "ANS", "DEL").forEach { key ->
                Text(
                    key,
                    Modifier
                        .clip(CircleShape)
                        .clickable {
                            haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                            onPress(key)
                        }
                        .padding(horizontal = 8.dp, vertical = 8.dp),
                    color = MaterialTheme.colorScheme.primary,
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }

        Column(
            Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(top = 8.dp, bottom = 12.dp),
            horizontalAlignment = Alignment.End,
            verticalArrangement = Arrangement.Bottom
        ) {
            if (memoryText != null) {
                Text(
                    "Memory  $memoryText",
                    modifier = Modifier.fillMaxWidth(),
                    color = MaterialTheme.colorScheme.primary,
                    textAlign = TextAlign.End,
                    style = MaterialTheme.typography.labelMedium
                )
                Spacer(Modifier.height(8.dp))
            }
            Text(
                state.expression.ifEmpty { " " },
                modifier = Modifier.fillMaxWidth(),
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontSize = 25.sp,
                textAlign = TextAlign.End,
                maxLines = 2
            )
            Spacer(Modifier.height(8.dp))
            AnimatedContent(state.preview, label = "calculator-result") {
                Text(
                    it,
                    modifier = Modifier.fillMaxWidth(),
                    fontSize = 52.sp,
                    fontWeight = FontWeight.Light,
                    textAlign = TextAlign.End,
                    maxLines = 1,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
            state.error?.let {
                Text(
                    it,
                    modifier = Modifier.fillMaxWidth(),
                    color = MaterialTheme.colorScheme.error,
                    textAlign = TextAlign.End,
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }

        if (state.scientific) {
            listOf(
                listOf("sin(", "cos(", "tan(", "log(", "ln(", "sqrt("),
                listOf("π", "e", "^", "(", ")")
            ).forEach { row ->
                Row(
                    Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    row.forEach { label ->
                        val key = if (label == "π") "pi" else label
                        NeumorphicKey(
                            label,
                            Modifier.weight(1f).height(48.dp),
                            secondary = true
                        ) {
                            haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                            onPress(key)
                        }
                    }
                    repeat(6 - row.size) { Spacer(Modifier.weight(1f)) }
                }
            }
        }

        val rows = listOf(
            listOf("AC", "(", ")", "÷"),
            listOf("7", "8", "9", "×"),
            listOf("4", "5", "6", "−"),
            listOf("1", "2", "3", "+"),
            listOf("%", "0", ".", "=")
        )
        rows.forEachIndexed { index, row ->
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                row.forEach { key ->
                    NeumorphicKey(
                        key,
                        Modifier.weight(1f).height(if (index == 4) 66.dp else 60.dp),
                        primary = key == "=",
                        secondary = key in listOf("AC", "÷", "×", "−", "+", "%")
                    ) {
                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                        onPress(key)
                    }
                }
            }
        }
    }
}
