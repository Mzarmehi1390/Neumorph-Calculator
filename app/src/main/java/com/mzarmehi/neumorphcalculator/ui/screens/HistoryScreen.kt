package com.mzarmehi.neumorphcalculator.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.mzarmehi.neumorphcalculator.data.HistoryEntry

@Composable
fun HistoryScreen(
    history: List<HistoryEntry>,
    onSelect: (HistoryEntry) -> Unit,
    onClear: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier.fillMaxSize().padding(20.dp)) {
        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("History", style = MaterialTheme.typography.headlineSmall)
            TextButton(onClick = onClear, enabled = history.isNotEmpty()) {
                Text("Clear")
            }
        }
        if (history.isEmpty()) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("No calculations yet", color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                items(history) { item ->
                    Card(Modifier.fillMaxWidth().clickable { onSelect(item) }) {
                        Column(Modifier.padding(16.dp)) {
                            Text(item.expression, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            Text("= ${item.result}", style = MaterialTheme.typography.titleLarge)
                        }
                    }
                }
            }
        }
    }
}
