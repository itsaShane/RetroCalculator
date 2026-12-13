package com.itsashane.retrocalculator.ui.calculator

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.math.BigDecimal
import kotlin.math.abs

enum class Operator(val symbol: String) {
    ADD("+"),
    SUBTRACT("−"),
    MULTIPLY("×"),
    DIVIDE("÷")
}

data class CalculatorState(
    val display: String = "0",
    val stored: Double? = null,
    val pending: Operator? = null,
    val overwrite: Boolean = true,
    val error: Boolean = false
)

class CalculatorViewModel : ViewModel() {

    private val _state = MutableStateFlow(CalculatorState())
    val state: StateFlow<CalculatorState> = _state.asStateFlow()

    private val maxDigits = 12

    fun onDigit(digit: String) {
        _state.update { s ->
            if (s.error) return@update CalculatorState(display = digit, overwrite = false)
            if (s.overwrite) return@update s.copy(display = digit, overwrite = false)
            if (s.display.replace("-", "").replace(".", "").length >= maxDigits) return@update s
            s.copy(display = s.display + digit)
        }
    }

    fun onDot() {
        _state.update { s ->
            if (s.error) return@update CalculatorState(display = "0.", overwrite = false)
            if (s.overwrite) return@update s.copy(display = "0.", overwrite = false)
            if (s.display.contains('.')) return@update s
            s.copy(display = s.display + ".")
        }
    }

    fun onClear() {
        _state.value = CalculatorState()
    }

    fun onBackspace() {
        _state.update { s ->
            if (s.error || s.overwrite) return@update CalculatorState()
            val next = s.display.dropLast(1)
            s.copy(display = if (next.isEmpty() || next == "-") "0" else next)
        }
    }

    fun onToggleSign() {
        _state.update { s ->
            if (s.error) return@update s
            if (s.display.startsWith("-")) s.copy(display = s.display.removePrefix("-"))
            else s.copy(display = "-" + s.display)
        }
    }

    fun onPercent() {
        _state.update { s ->
            if (s.error) return@update s
            val value = s.display.toDoubleOrNull() ?: return@update s
            s.copy(display = format(value / 100.0), overwrite = true)
        }
    }

    fun onOperator(op: Operator) {
        _state.update { s ->
            if (s.error) return@update s
            val current = s.display.toDoubleOrNull() ?: return@update s
            val result = if (s.pending != null && !s.overwrite && s.stored != null) {
                compute(s.stored, current, s.pending)
            } else {
                current
            }
            if (result == null) return@update CalculatorState(display = "Error", error = true)
            s.copy(
                display = format(result),
                stored = result,
                pending = op,
                overwrite = true
            )
        }
    }

    fun onEquals() {
        _state.update { s ->
            if (s.error || s.pending == null || s.stored == null) return@update s
            val current = s.display.toDoubleOrNull() ?: return@update s
            val result = compute(s.stored, current, s.pending)
            if (result == null) return@update CalculatorState(display = "Error", error = true)
            s.copy(
                display = format(result),
                stored = null,
                pending = null,
                overwrite = true
            )
        }
    }

    private fun compute(a: Double, b: Double, op: Operator): Double? {
        val result = when (op) {
            Operator.ADD -> a + b
            Operator.SUBTRACT -> a - b
            Operator.MULTIPLY -> a * b
            Operator.DIVIDE -> if (b == 0.0) return null else a / b
        }
        return if (result.isNaN() || result.isInfinite()) null else result
    }

    private fun format(value: Double): String {
        if (abs(value) >= 1e12 || (value != 0.0 && abs(value) < 1e-9)) {
            return BigDecimal(value.toString()).stripTrailingZeros().toString()
        }
        return BigDecimal(value.toString()).stripTrailingZeros().toPlainString()
    }
}
