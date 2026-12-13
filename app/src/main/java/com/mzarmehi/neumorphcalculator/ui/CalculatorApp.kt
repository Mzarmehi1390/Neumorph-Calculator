package com.mzarmehi.neumorphcalculator.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mzarmehi.neumorphcalculator.ui.screens.CalculatorScreen
import com.mzarmehi.neumorphcalculator.ui.screens.HistoryScreen
import com.mzarmehi.neumorphcalculator.ui.screens.ConverterScreen

@Composable
fun CalculatorApp(vm: CalculatorViewModel = viewModel()) {
    val state by vm.state.collectAsState()
    var page by remember { mutableStateOf("calc") }

    Scaffold(bottomBar = {
        NavigationBar {
            NavigationBarItem(
                selected = page == "calc",
                onClick = { page = "calc" },
                icon = { Text("＋") },
                label = { Text("Calculator") }
            )
            NavigationBarItem(
                selected = page == "history",
                onClick = { page = "history" },
                icon = { Text("◷") },
                label = { Text("History") }
            )
            NavigationBarItem(
                selected = page == "convert",
                onClick = { page = "convert" },
                icon = { Text("⇄") },
                label = { Text("Converter") }
            )
        }
    }) { padding ->
        when (page) {
            "history" -> HistoryScreen(state.history, vm::useHistory, vm::clearHistory, Modifier.padding(padding))
            "convert" -> ConverterScreen(Modifier.padding(padding))
            else -> CalculatorScreen(state, vm::press, Modifier.padding(padding))
        }
    }
}
