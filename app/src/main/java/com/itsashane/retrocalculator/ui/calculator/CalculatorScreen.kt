package com.itsashane.retrocalculator.ui.calculator

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.itsashane.retrocalculator.ui.theme.DecadeTheme

@Composable
fun CalculatorScreen(
    viewModel: CalculatorViewModel,
    theme: DecadeTheme,
    onThemeChange: (DecadeTheme) -> Unit,
    modifier: Modifier = Modifier
) {
    val state by viewModel.state.collectAsState()
    val palette = theme.palette

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(palette.background)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        ThemeSwitcher(
            current = theme,
            onSelect = onThemeChange,
            palette = palette
        )
        Display(display = state.display, palette = palette)
        Keypad(
            state = state,
            palette = palette,
            onDigit = viewModel::onDigit,
            onDot = viewModel::onDot,
            onClear = viewModel::onClear,
            onBackspace = viewModel::onBackspace,
            onToggleSign = viewModel::onToggleSign,
            onPercent = viewModel::onPercent,
            onOperator = viewModel::onOperator,
            onEquals = viewModel::onEquals
        )
    }
}

@Composable
private fun ThemeSwitcher(
    current: DecadeTheme,
    onSelect: (DecadeTheme) -> Unit,
    palette: com.itsashane.retrocalculator.ui.theme.DecadePalette
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
        verticalAlignment = Alignment.CenterVertically
    ) {
        DecadeTheme.All.forEach { decade ->
            FilterChip(
                selected = decade == current,
                onClick = { onSelect(decade) },
                label = {
                    Text(
                        text = decade.label,
                        fontWeight = if (decade == current) FontWeight.Bold else FontWeight.Normal,
                        fontSize = 13.sp
                    )
                },
                colors = FilterChipDefaults.filterChipColors(
                    containerColor = palette.display,
                    labelColor = palette.displayText,
                    selectedContainerColor = palette.accent,
                    selectedLabelColor = palette.background
                )
            )
        }
    }
}

@Composable
private fun Display(
    display: String,
    palette: com.itsashane.retrocalculator.ui.theme.DecadePalette
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(96.dp)
            .background(palette.display, RoundedCornerShape(12.dp))
            .padding(horizontal = 20.dp),
        contentAlignment = Alignment.CenterEnd
    ) {
        Text(
            text = display,
            color = palette.displayText,
            fontFamily = FontFamily.Monospace,
            fontWeight = FontWeight.Bold,
            fontSize = 44.sp,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            textAlign = TextAlign.End
        )
    }
}

@Composable
private fun Keypad(
    state: CalculatorState,
    palette: com.itsashane.retrocalculator.ui.theme.DecadePalette,
    onDigit: (String) -> Unit,
    onDot: () -> Unit,
    onClear: () -> Unit,
    onBackspace: () -> Unit,
    onToggleSign: () -> Unit,
    onPercent: () -> Unit,
    onOperator: (Operator) -> Unit,
    onEquals: () -> Unit
) {
    val rows: List<List<Key>> = listOf(
        listOf(
            Key.Function("C", onClear),
            Key.Function("⌫", onBackspace),
            Key.Function("%", onPercent),
            Key.Operator(Operator.DIVIDE, { onOperator(Operator.DIVIDE) })
        ),
        listOf(
            Key.Digit("7", onDigit), Key.Digit("8", onDigit), Key.Digit("9", onDigit),
            Key.Operator(Operator.MULTIPLY, { onOperator(Operator.MULTIPLY) })
        ),
        listOf(
            Key.Digit("4", onDigit), Key.Digit("5", onDigit), Key.Digit("6", onDigit),
            Key.Operator(Operator.SUBTRACT, { onOperator(Operator.SUBTRACT) })
        ),
        listOf(
            Key.Digit("1", onDigit), Key.Digit("2", onDigit), Key.Digit("3", onDigit),
            Key.Operator(Operator.ADD, { onOperator(Operator.ADD) })
        ),
        listOf(
            Key.Function("±", onToggleSign),
            Key.Digit("0", onDigit),
            Key.Function(".", onDot),
            Key.Equals(onEquals)
        )
    )

    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        rows.forEach { row ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                row.forEach { key ->
                    KeyButton(
                        key = key,
                        state = state,
                        palette = palette,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}

private sealed interface Key {
    val label: String
    data class Digit(override val label: String, val onTap: (String) -> Unit) : Key {
        fun tap() = onTap(label)
    }
    data class Function(override val label: String, val onTap: () -> Unit) : Key {
        fun tap() = onTap()
    }
    data class Operator(val op: com.itsashane.retrocalculator.ui.calculator.Operator, val onTap: () -> Unit) : Key {
        override val label: String get() = op.symbol
        fun tap() = onTap()
    }
    data class Equals(val onTap: () -> Unit) : Key {
        override val label: String get() = "="
        fun tap() = onTap()
    }
}

@Composable
private fun KeyButton(
    key: Key,
    state: CalculatorState,
    palette: com.itsashane.retrocalculator.ui.theme.DecadePalette,
    modifier: Modifier = Modifier
) {
    val colors = when (key) {
        is Key.Digit -> palette.numberKey to palette.numberKeyText
        is Key.Function -> palette.functionKey to palette.functionKeyText
        is Key.Operator -> {
            val active = state.pending == key.op && state.overwrite
            (if (active) palette.accent else palette.operatorKey) to palette.operatorKeyText
        }
        is Key.Equals -> palette.equalsKey to palette.equalsKeyText
    }
    Button(
        onClick = {
            when (key) {
                is Key.Digit -> key.tap()
                is Key.Function -> key.tap()
                is Key.Operator -> key.tap()
                is Key.Equals -> key.tap()
            }
        },
        modifier = modifier.height(64.dp),
        shape = RoundedCornerShape(14.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = colors.first,
            contentColor = colors.second
        )
    ) {
        Text(
            text = key.label,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.size(28.dp)
        )
    }
}
