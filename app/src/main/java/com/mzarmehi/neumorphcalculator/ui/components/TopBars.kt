package com.mzarmehi.neumorphcalculator.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mzarmehi.neumorphcalculator.ui.theme.LocalCalcPalette

@Composable
fun CalculatorTopBar(
    scientific: Boolean,
    onHistory: () -> Unit,
    onConverter: () -> Unit,
    onToggleScientific: () -> Unit,
    modifier: Modifier = Modifier
) {
    val palette = LocalCalcPalette.current
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(40.dp)
            .padding(horizontal = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        GlyphButton("History", onHistory) {
            HistoryGlyph(Modifier.size(22.dp), tint = palette.text)
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            GlyphButton("Unit converter", onConverter) {
                RulerGlyph(Modifier.size(22.dp), tint = palette.text)
            }
            GlyphButton("Scientific mode", onToggleScientific) {
                Text(
                    "√x",
                    color = if (scientific) palette.accentInk else palette.text,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}

@Composable
fun PageHeader(
    title: String,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    trailing: (@Composable () -> Unit)? = null
) {
    val palette = LocalCalcPalette.current
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(48.dp)
            .padding(horizontal = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        GlyphButton("Back", onBack) {
            BackGlyph(Modifier.size(22.dp), tint = palette.text)
        }
        Text(
            text = title,
            modifier = Modifier
                .weight(1f)
                .padding(start = 4.dp),
            color = palette.text,
            fontSize = 18.sp,
            fontWeight = FontWeight.Medium,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        trailing?.invoke()
        androidx.compose.foundation.layout.Spacer(Modifier.width(4.dp))
    }
}
