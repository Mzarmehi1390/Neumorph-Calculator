package com.mzarmehi.neumorphcalculator.ui.screens
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
private data class UnitOption(val label: String, val factor: Double)
private val groups = mapOf(
    "طول" to listOf(UnitOption("متر",1.0),UnitOption("کیلومتر",1000.0),UnitOption("سانتی‌متر",.01),UnitOption("میلی‌متر",.001),UnitOption("مایل",1609.344),UnitOption("فوت",.3048)),
    "وزن" to listOf(UnitOption("کیلوگرم",1.0),UnitOption("گرم",.001),UnitOption("پوند",.45359237),UnitOption("اونس",.0283495)),
    "زمان" to listOf(UnitOption("ثانیه",1.0),UnitOption("دقیقه",60.0),UnitOption("ساعت",3600.0),UnitOption("روز",86400.0)),
    "حجم" to listOf(UnitOption("لیتر",1.0),UnitOption("میلی‌لیتر",.001),UnitOption("متر مکعب",1000.0))
)
@Composable fun ConverterScreen(modifier: Modifier = Modifier) {
    var category by remember { mutableStateOf("طول") }; var amount by remember { mutableStateOf("1") }
    var from by remember { mutableStateOf("متر") }; var to by remember { mutableStateOf("کیلومتر") }
    val units = groups.getValue(category)
    LaunchedEffect(category) { from = units.first().label; to = units.getOrElse(1) { units.first() }.label }
    val source = units.firstOrNull { it.label == from } ?: units.first()
    val target = units.firstOrNull { it.label == to } ?: units.last()
    val result = amount.toDoubleOrNull()?.let { it * source.factor / target.factor }
    Column(modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text("تبدیل واحد", style = MaterialTheme.typography.headlineSmall)
        Text("دسته‌بندی")
        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) { groups.keys.forEach { FilterChip(category == it, { category = it }, label = { Text(it) }) } }
        OutlinedTextField(amount, { amount = it }, label = { Text("مقدار") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal), singleLine = true, modifier = Modifier.fillMaxWidth())
        UnitDropdown("از", from, units.map { it.label }) { from = it }
        UnitDropdown("به", to, units.map { it.label }) { to = it }
        Card(Modifier.fillMaxWidth()) { Column(Modifier.padding(20.dp)) {
            Text("نتیجه", color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text(result?.let { "%.8f".format(it).trimEnd('0').trimEnd('.') } ?: "—", style = MaterialTheme.typography.headlineMedium, color = MaterialTheme.colorScheme.primary)
        } }
    }
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable private fun UnitDropdown(label: String, selected: String, options: List<String>, onSelected: (String) -> Unit) {
    var expanded by remember { mutableStateOf(false) }
    ExposedDropdownMenuBox(expanded, { expanded = it }) {
        OutlinedTextField(selected, {}, readOnly = true, label = { Text(label) }, trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded) }, modifier = Modifier.menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable).fillMaxWidth())
        ExposedDropdownMenu(expanded, { expanded = false }) { options.forEach { option -> DropdownMenuItem(text = { Text(option) }, onClick = { onSelected(option); expanded = false }) } }
    }
}
