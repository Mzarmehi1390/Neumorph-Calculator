package com.mzarmehi.neumorphcalculator.ui.components
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
@Composable fun NeumorphicKey(label: String, modifier: Modifier = Modifier, primary: Boolean = false, secondary: Boolean = false, onClick: () -> Unit) {
    val shape = RoundedCornerShape(22.dp)
    val bg = when { primary -> MaterialTheme.colorScheme.primary; secondary -> MaterialTheme.colorScheme.surfaceVariant; else -> MaterialTheme.colorScheme.surface }
    val fg = if (primary) MaterialTheme.colorScheme.onPrimary else if (secondary) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
    Box(modifier.shadow(if (primary) 8.dp else 4.dp, shape, ambientColor = MaterialTheme.colorScheme.primary.copy(alpha = .10f), spotColor = MaterialTheme.colorScheme.onSurface.copy(alpha = .12f)).background(bg, shape).clickable(interactionSource = remember { MutableInteractionSource() }, indication = null, onClick = onClick), contentAlignment = Alignment.Center) {
        Text(label, color = fg, fontSize = 23.sp, fontWeight = if (primary) FontWeight.Bold else FontWeight.Medium)
    }
}
