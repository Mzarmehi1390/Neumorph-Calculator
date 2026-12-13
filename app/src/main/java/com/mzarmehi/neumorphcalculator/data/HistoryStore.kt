package com.mzarmehi.neumorphcalculator.data

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

data class HistoryEntry(
    val expression: String,
    val result: String,
    val timestamp: Long = System.currentTimeMillis()
)

class HistoryStore(context: Context) {
    private val prefs = context.getSharedPreferences("calculator_history", Context.MODE_PRIVATE)

    fun read(): List<HistoryEntry> = runCatching {
        val array = JSONArray(prefs.getString("items", "[]"))
        List(array.length()) { index ->
            array.getJSONObject(index).let {
                HistoryEntry(
                    it.getString("expression"),
                    it.getString("result"),
                    it.optLong("timestamp")
                )
            }
        }
    }.getOrDefault(emptyList())

    fun add(entry: HistoryEntry) {
        val array = JSONArray()
        (listOf(entry) + read()).take(MAX_HISTORY_ITEMS).forEach {
            array.put(
                JSONObject()
                    .put("expression", it.expression)
                    .put("result", it.result)
                    .put("timestamp", it.timestamp)
            )
        }
        prefs.edit().putString("items", array.toString()).apply()
    }

    fun readMemory(): Double? = prefs.getString(MEMORY_KEY, null)
        ?.toDoubleOrNull()
        ?.takeIf(Double::isFinite)

    fun writeMemory(value: Double?) {
        val editor = prefs.edit()
        if (value == null) {
            editor.remove(MEMORY_KEY)
        } else {
            require(value.isFinite()) { "Memory value must be finite" }
            editor.putString(MEMORY_KEY, value.toString())
        }
        editor.apply()
    }

    fun clear() {
        prefs.edit().remove("items").apply()
    }

    private companion object {
        const val MAX_HISTORY_ITEMS = 100
        const val MEMORY_KEY = "memory_value"
    }
}
