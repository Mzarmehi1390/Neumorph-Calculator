package com.mzarmehi.neumorphcalculator.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.mzarmehi.neumorphcalculator.core.ExpressionEvaluator
import com.mzarmehi.neumorphcalculator.core.Parentheses
import com.mzarmehi.neumorphcalculator.data.HistoryEntry
import com.mzarmehi.neumorphcalculator.data.HistoryStore
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.text.DecimalFormat
import java.text.DecimalFormatSymbols
import java.util.Locale

data class CalculatorState(
    val expression: String = "",
    val preview: String = "0",
    val error: String? = null,
    val scientific: Boolean = false,
    val degrees: Boolean = true,
    val history: List<HistoryEntry> = emptyList(),
    val memory: Double? = null
)

class CalculatorViewModel(app: Application) : AndroidViewModel(app) {
    private val evaluator = ExpressionEvaluator()
    private val store = HistoryStore(app)
    private val _state = MutableStateFlow(
        CalculatorState(
            history = store.read(),
            memory = store.readMemory()
        )
    )
    val state = _state.asStateFlow()
    private val formatter = DecimalFormat("0.##########", DecimalFormatSymbols(Locale.US))

    fun press(key: String) {
        val s = _state.value
        when (key) {
            "AC" -> update("", null)
            "DEL" -> update(s.expression.dropLast(1), null)
            "PAREN" -> append(Parentheses.nextToken(s.expression))
            "=" -> calculate()
            "SCI" -> _state.value = s.copy(scientific = !s.scientific)
            "DEG" -> _state.value = s.copy(degrees = !s.degrees)
            "ANS" -> appendStoredValue(s.preview.takeIf { it != "0" } ?: "")
            "M+" -> rememberCurrentResult()
            "MR" -> appendStoredValue(s.memory?.let(::format).orEmpty())
            "MC" -> {
                store.writeMemory(null)
                _state.value = s.copy(memory = null)
            }
            else -> append(key)
        }
    }

    private fun rememberCurrentResult() {
        val s = _state.value
        val currentValue = runCatching { evaluator.evaluate(s.expression, s.degrees) }.getOrNull()
            ?: return
        val updatedMemory = (s.memory ?: 0.0) + currentValue
        if (!updatedMemory.isFinite()) {
            _state.value = s.copy(error = "Memory value is out of range")
            return
        }
        store.writeMemory(updatedMemory)
        _state.value = s.copy(memory = updatedMemory, error = null)
    }

    private fun appendStoredValue(value: String) {
        if (value.isEmpty()) return
        val expression = _state.value.expression
        val last = expression.lastOrNull()
        val needsMultiplication = last != null &&
            (last.isDigit() || last == ')' || last == '%' || last == 'i' || last == 'e')
        append(if (needsMultiplication) "*$value" else value)
    }

    private fun append(value: String) {
        if (value.isEmpty()) return
        val s = _state.value
        val next = s.expression + value
        val preview = runCatching { format(evaluator.evaluate(next, s.degrees)) }.getOrNull()
        _state.value = s.copy(expression = next, preview = preview ?: s.preview, error = null)
    }

    private fun calculate() {
        val s = _state.value
        if (s.expression.isBlank()) return
        runCatching { evaluator.evaluate(s.expression, s.degrees) }.onSuccess {
            val result = format(it)
            store.add(HistoryEntry(s.expression, result))
            _state.value = s.copy(
                expression = result,
                preview = result,
                error = null,
                history = store.read()
            )
        }.onFailure {
            _state.value = s.copy(error = it.message ?: "Invalid expression")
        }
    }

    fun useHistory(entry: HistoryEntry) {
        _state.value = _state.value.copy(
            expression = entry.result,
            preview = entry.result,
            error = null
        )
    }

    fun clearHistory() {
        store.clear()
        _state.value = _state.value.copy(history = emptyList())
    }

    private fun update(expression: String, error: String?) {
        val s = _state.value
        _state.value = s.copy(
            expression = expression,
            preview = if (expression.isEmpty()) "0" else s.preview,
            error = error
        )
    }

    private fun format(value: Double) = formatter.format(value)
}
