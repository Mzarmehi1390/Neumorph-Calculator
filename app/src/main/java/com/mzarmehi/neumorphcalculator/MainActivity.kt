package com.mzarmehi.neumorphcalculator
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.mzarmehi.neumorphcalculator.ui.CalculatorApp
import com.mzarmehi.neumorphcalculator.ui.theme.NeumorphTheme
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { NeumorphTheme { CalculatorApp() } }
    }
}
