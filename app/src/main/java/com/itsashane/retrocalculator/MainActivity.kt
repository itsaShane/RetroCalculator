package com.itsashane.retrocalculator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.itsashane.retrocalculator.ui.calculator.CalculatorScreen
import com.itsashane.retrocalculator.ui.calculator.CalculatorViewModel
import com.itsashane.retrocalculator.ui.theme.DecadeTheme
import com.itsashane.retrocalculator.ui.theme.RetroCalculatorTheme

class MainActivity : ComponentActivity() {

    private val viewModel: CalculatorViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            var decade by remember { mutableStateOf(DecadeTheme.EIGHTIES) }
            RetroCalculatorTheme(decade = decade) {
                CalculatorScreen(
                    viewModel = viewModel,
                    theme = decade,
                    onThemeChange = { decade = it }
                )
            }
        }
    }
}
