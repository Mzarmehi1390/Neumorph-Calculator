package com.mzarmehi.neumorphcalculator.ui

import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mzarmehi.neumorphcalculator.ui.screens.CalculatorScreen
import com.mzarmehi.neumorphcalculator.ui.screens.ConverterScreen
import com.mzarmehi.neumorphcalculator.ui.screens.HistoryScreen

@Composable
fun CalculatorApp(vm: CalculatorViewModel = viewModel()) {
    val state by vm.state.collectAsState()
    var page by remember { mutableStateOf("calc") }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Crossfade(
            targetState = page,
            animationSpec = tween(200),
            label = "calculator-page"
        ) { current ->
            when (current) {
                "history" -> HistoryScreen(
                    history = state.history,
                    onSelect = { entry ->
                        vm.useHistory(entry)
                        page = "calc"
                    },
                    onClear = vm::clearHistory,
                    onBack = { page = "calc" }
                )

                "convert" -> ConverterScreen(onBack = { page = "calc" })

                else -> CalculatorScreen(
                    state = state,
                    onPress = vm::press,
                    onOpenHistory = { page = "history" },
                    onOpenConverter = { page = "convert" }
                )
            }
        }
    }
}
