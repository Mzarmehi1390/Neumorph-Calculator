package com.mzarmehi.neumorphcalculator.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mzarmehi.neumorphcalculator.ui.CalculatorState
import com.mzarmehi.neumorphcalculator.ui.components.CalculatorKey
import com.mzarmehi.neumorphcalculator.ui.components.CalculatorTopBar
import com.mzarmehi.neumorphcalculator.ui.components.DeleteGlyph
import com.mzarmehi.neumorphcalculator.ui.components.KeyStyle
import com.mzarmehi.neumorphcalculator.ui.theme.CalcPalette
import com.mzarmehi.neumorphcalculator.ui.theme.LocalCalcPalette
import java.text.DecimalFormat
import java.text.DecimalFormatSymbols
import java.util.Locale

private data class KeySpec(
    val label: String,
    val key: String,
    val style: KeyStyle = KeyStyle.Standard,
    val delete: Boolean = false
)

@Composable
fun CalculatorScreen(
    state: CalculatorState,
    onPress: (String) -> Unit,
    onOpenHistory: () -> Unit,
    onOpenConverter: () -> Unit,
    modifier: Modifier = Modifier
) {
    val haptic = LocalHapticFeedback.current
    val palette = LocalCalcPalette.current
    val gap = 12.dp

    Column(
        modifier = modifier
            .fillMaxSize()
            .windowInsetsPadding(WindowInsets.statusBars)
            .navigationBarsPadding()
    ) {
        CalculatorTopBar(
            scientific = state.scientific,
            onHistory = onOpenHistory,
            onConverter = onOpenConverter,
            onToggleScientific = { onPress("SCI") }
        )

        BoxWithConstraints(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            val sciKey = minOf((maxWidth - 32.dp - gap * 5) / 6f, 46.dp)
            val sciBlock = if (state.scientific) sciKey * 3 + gap * 2 + 8.dp else 0.dp
            val keyByWidth = (maxWidth - 32.dp - gap * 3) / 4f
            val keyByHeight =
                (maxHeight - 100.dp - sciBlock - gap * 6 - 8.dp) / 5f
            val keySize = minOf(keyByWidth, keyByHeight).coerceAtLeast(38.dp)
            val keyText = (keySize.value * 0.40f).sp
            val parenText = (keySize.value * 0.32f).sp

            Column(Modifier.fillMaxSize()) {
                DisplayArea(
                    state = state,
                    palette = palette,
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                )

                if (state.scientific) {
                    ScientificPad(
                        state = state,
                        palette = palette,
                        keySize = sciKey,
                        gap = gap,
                        onKey = { key ->
                            haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                            onPress(key)
                        }
                    )
                    Spacer(Modifier.height(8.dp))
                }

                Keypad(
                    keySize = keySize,
                    keyText = keyText,
                    parenText = parenText,
                    gap = gap,
                    palette = palette,
                    onPress = { key ->
                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                        onPress(key)
                    }
                )
                Spacer(Modifier.height(8.dp))
            }
        }
    }
}

@Composable
private fun DisplayArea(
    state: CalculatorState,
    palette: CalcPalette,
    modifier: Modifier = Modifier
) {
    val memoryText = state.memory?.let {
        DecimalFormat("0.##########", DecimalFormatSymbols(Locale.US)).format(it)
    }

    Column(
        modifier = modifier.padding(start = 24.dp, end = 24.dp, top = 8.dp, bottom = 12.dp),
        horizontalAlignment = Alignment.End,
        verticalArrangement = Arrangement.Bottom
    ) {
        if (memoryText != null) {
            Text(
                text = "M  $memoryText",
                modifier = Modifier.fillMaxWidth(),
                color = palette.accent,
                fontSize = 12.sp,
                textAlign = TextAlign.End,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(Modifier.height(6.dp))
        }
        Text(
            text = state.expression.ifEmpty { " " },
            modifier = Modifier.fillMaxWidth(),
            color = palette.muted,
            fontSize = if (state.expression.length > 22) 20.sp else 26.sp,
            textAlign = TextAlign.End,
            maxLines = if (state.scientific) 1 else 2,
            overflow = TextOverflow.Ellipsis
        )
        Spacer(Modifier.height(4.dp))
        Text(
            text = state.preview,
            modifier = Modifier.fillMaxWidth(),
            color = palette.text,
            fontSize = resultFontSize(state.preview),
            fontWeight = FontWeight.Light,
            textAlign = TextAlign.End,
            maxLines = 1,
            softWrap = false,
            overflow = TextOverflow.Ellipsis
        )
        state.error?.let { message ->
            Spacer(Modifier.height(4.dp))
            Text(
                text = message,
                modifier = Modifier.fillMaxWidth(),
                color = palette.danger,
                fontSize = 12.sp,
                textAlign = TextAlign.End,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

private fun resultFontSize(value: String): TextUnit = when {
    value.length <= 9 -> 58.sp
    value.length <= 12 -> 48.sp
    value.length <= 16 -> 40.sp
    else -> 32.sp
}

@Composable
private fun ScientificPad(
    state: CalculatorState,
    palette: CalcPalette,
    keySize: Dp,
    gap: Dp,
    onKey: (String) -> Unit
) {
    val rows = listOf(
        listOf(
            "MC" to "MC",
            "MR" to "MR",
            "M+" to "M+",
            "ANS" to "ANS",
            (if (state.degrees) "DEG" else "RAD") to "DEG"
        ),
        listOf(
            "sin" to "sin(",
            "cos" to "cos(",
            "tan" to "tan(",
            "log" to "log(",
            "ln" to "ln(",
            "√" to "sqrt("
        ),
        listOf(
            "π" to "pi",
            "e" to "e",
            "^" to "^",
            "(" to "(",
            ")" to ")"
        )
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(gap)
    ) {
        rows.forEach { row ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(gap, Alignment.CenterHorizontally),
                verticalAlignment = Alignment.CenterVertically
            ) {
                row.forEach { (label, key) ->
                    val textSize = when {
                        label.length > 2 -> (keySize.value * 0.26f).sp
                        label == "√" || label == "π" -> (keySize.value * 0.36f).sp
                        else -> (keySize.value * 0.30f).sp
                    }
                    CalculatorKey(
                        label = label,
                        modifier = Modifier.size(keySize),
                        style = KeyStyle.Function,
                        textSize = textSize
                    ) { onKey(key) }
                }
                repeat(6 - row.size) {
                    Spacer(Modifier.size(keySize))
                }
            }
        }
    }
}

@Composable
private fun Keypad(
    keySize: Dp,
    keyText: TextUnit,
    parenText: TextUnit,
    gap: Dp,
    palette: CalcPalette,
    onPress: (String) -> Unit
) {
    val rows = listOf(
        listOf(
            KeySpec("C", "AC", KeyStyle.Danger),
            KeySpec("", "DEL", KeyStyle.Danger, delete = true),
            KeySpec("%", "%"),
            KeySpec("÷", "÷")
        ),
        listOf(
            KeySpec("7", "7"),
            KeySpec("8", "8"),
            KeySpec("9", "9"),
            KeySpec("×", "×")
        ),
        listOf(
            KeySpec("4", "4"),
            KeySpec("5", "5"),
            KeySpec("6", "6"),
            KeySpec("−", "−")
        ),
        listOf(
            KeySpec("1", "1"),
            KeySpec("2", "2"),
            KeySpec("3", "3"),
            KeySpec("+", "+")
        ),
        listOf(
            KeySpec("()", "PAREN", KeyStyle.Standard),
            KeySpec("0", "0"),
            KeySpec(".", "."),
            KeySpec("=", "=", KeyStyle.Equals)
        )
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(gap)
    ) {
        rows.forEach { row ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(gap, Alignment.CenterHorizontally),
                verticalAlignment = Alignment.CenterVertically
            ) {
                row.forEach { spec ->
                    CalculatorKey(
                        label = spec.label,
                        modifier = Modifier.size(keySize),
                        style = spec.style,
                        textSize = if (spec.label == "()") parenText else keyText,
                        icon = if (spec.delete) {
                            {
                                DeleteGlyph(
                                    Modifier.size(keySize * 0.40f),
                                    tint = palette.danger
                                )
                            }
                        } else {
                            null
                        }
                    ) { onPress(spec.key) }
                }
            }
        }
    }
}
