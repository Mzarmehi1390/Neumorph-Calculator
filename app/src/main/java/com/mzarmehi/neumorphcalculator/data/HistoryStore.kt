package com.mzarmehi.neumorphcalculator.data
import android.content.Context
import org.json.JSONArray
import org.json.JSONObject
data class HistoryEntry(val expression: String, val result: String, val timestamp: Long = System.currentTimeMillis())
class HistoryStore(context: Context) {
    private val prefs = context.getSharedPreferences("calculator_history", Context.MODE_PRIVATE)
    fun read(): List<HistoryEntry> = runCatching {
        val a = JSONArray(prefs.getString("items", "[]"))
        List(a.length()) { i -> a.getJSONObject(i).let { HistoryEntry(it.getString("expression"), it.getString("result"), it.optLong("timestamp")) } }
    }.getOrDefault(emptyList())
    fun add(entry: HistoryEntry) {
        val a = JSONArray()
        (listOf(entry) + read()).take(100).forEach { a.put(JSONObject().put("expression", it.expression).put("result", it.result).put("timestamp", it.timestamp)) }
        prefs.edit().putString("items", a.toString()).apply()
    }
    fun clear() { prefs.edit().remove("items").apply() }
}
