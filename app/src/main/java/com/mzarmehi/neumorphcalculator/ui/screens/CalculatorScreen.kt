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
import java.text.DecimalFormat
import java.text.DecimalFormatSymbols
import java.util.Locale
import com.mzarmehi.neumorphcalculator.ui.CalculatorState
import com.mzarmehi.neumorphcalculator.ui.components.NeumorphicKey
@Composable fun CalculatorScreen(state: CalculatorState, onPress: (String) -> Unit, modifier: Modifier = Modifier) {
    val haptic = LocalHapticFeedback.current
    Column(modifier.fillMaxSize().padding(horizontal = 18.dp, vertical = 10.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Calculator", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.SemiBold)
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                AssistChip(onClick = { onPress("SCI") }, label = { Text(if (state.scientific) "Scientific" else "Basic") })
                AssistChip(onClick = { onPress("DEG") }, label = { Text(if (state.degrees) "DEG" else "RAD") })
            }
        }
        state.memory?.let { memory ->
            Text(
                "Memory: ${DecimalFormat("0.##########", DecimalFormatSymbols(Locale.US)).format(memory)}",
                modifier = Modifier.fillMaxWidth(),
                color = MaterialTheme.colorScheme.primary,
                textAlign = TextAlign.End,
                style = MaterialTheme.typography.labelMedium
            )
        }
        Column(Modifier.weight(1f).fillMaxWidth().padding(vertical = 8.dp), horizontalAlignment = Alignment.End, verticalArrangement = Arrangement.Bottom) {
            Text(state.expression.ifEmpty { " " }, color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 25.sp, textAlign = TextAlign.End, maxLines = 2)
            Spacer(Modifier.height(8.dp))
            AnimatedContent(state.preview, label = "result") { Text(it, fontSize = 48.sp, fontWeight = FontWeight.Light, textAlign = TextAlign.End, maxLines = 1, color = MaterialTheme.colorScheme.onSurface) }
            state.error?.let { Text(it, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall) }
        }
        if (state.scientific) {
            listOf("sin(", "cos(", "tan(", "log(", "ln(", "sqrt(", "pi", "e", "^", "(", ")").chunked(6).forEach { row ->
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    row.forEach { key -> NeumorphicKey(if (key == "pi") "π" else key, Modifier.weight(1f).height(48.dp), secondary = true) { haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove); onPress(key) } }
                    repeat(6 - row.size) { Spacer(Modifier.weight(1f)) }
                }
            }
        }
        val rows = listOf(listOf("AC", "(", ")", "÷"), listOf("7", "8", "9", "×"), listOf("4", "5", "6", "−"), listOf("1", "2", "3", "+"), listOf("%", "0", ".", "="))
        rows.forEachIndexed { index, row ->
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(9.dp)) {
                row.forEach { key -> NeumorphicKey(key, Modifier.weight(1f).height(if (index == 4) 64.dp else 58.dp), primary = key == "=", secondary = key in listOf("AC", "÷", "×", "−", "+")) {
                    haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove); onPress(key)
                } }
            }
        }
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            listOf("DEL", "ANS", "M+", "MR", "MC").forEach { key -> Text(key, Modifier.clip(CircleShape).clickable { onPress(key) }.padding(horizontal = 8.dp, vertical = 5.dp), color = MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.SemiBold) }
        }
    }
}
