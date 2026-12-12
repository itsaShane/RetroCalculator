package com.itsashane.retrocalculator.ui.theme

import androidx.compose.ui.graphics.Color

data class DecadePalette(
    val background: Color,
    val display: Color,
    val displayText: Color,
    val numberKey: Color,
    val numberKeyText: Color,
    val functionKey: Color,
    val functionKeyText: Color,
    val operatorKey: Color,
    val operatorKeyText: Color,
    val equalsKey: Color,
    val equalsKeyText: Color,
    val accent: Color
)

enum class DecadeTheme(val label: String, val palette: DecadePalette) {
    SEVENTIES(
        label = "70s",
        palette = DecadePalette(
            background = Color(0xFF4A3728),
            display = Color(0xFFF3E5C0),
            displayText = Color(0xFF3E2C1C),
            numberKey = Color(0xFFD9A441),
            numberKeyText = Color(0xFF2E1F14),
            functionKey = Color(0xFF8C5A2B),
            functionKeyText = Color(0xFFF6E7C8),
            operatorKey = Color(0xFFB4552D),
            operatorKeyText = Color(0xFFFFF1DC),
            equalsKey = Color(0xFF7A9E43),
            equalsKeyText = Color(0xFFF4F8E8),
            accent = Color(0xFFE8B04B)
        )
    ),
    EIGHTIES(
        label = "80s",
        palette = DecadePalette(
            background = Color(0xFF1B1035),
            display = Color(0xFF0E0A24),
            displayText = Color(0xFF00F0D0),
            numberKey = Color(0xFF3B2E7A),
            numberKeyText = Color(0xFFE0E6FF),
            functionKey = Color(0xFF6A1B9A),
            functionKeyText = Color(0xFFFFD6F5),
            operatorKey = Color(0xFFFF2E88),
            operatorKeyText = Color(0xFFFFF0F7),
            equalsKey = Color(0xFF00CFFF),
            equalsKeyText = Color(0xFF062033),
            accent = Color(0xFFFF2E88)
        )
    ),
    NINETIES(
        label = "90s",
        palette = DecadePalette(
            background = Color(0xFFC0C0C0),
            display = Color(0xFFFFFFFF),
            displayText = Color(0xFF000080),
            numberKey = Color(0xFFD6D6D6),
            numberKeyText = Color(0xFF000000),
            functionKey = Color(0xFF9E9E9E),
            functionKeyText = Color(0xFFFFFFFF),
            operatorKey = Color(0xFF008080),
            operatorKeyText = Color(0xFFFFFFFF),
            equalsKey = Color(0xFF000080),
            equalsKeyText = Color(0xFFFFFFFF),
            accent = Color(0xFF008080)
        )
    ),
    TWO_THOUSANDS(
        label = "2000s",
        palette = DecadePalette(
            background = Color(0xFF2B3A4A),
            display = Color(0xFFEAF2F8),
            displayText = Color(0xFF1B2A38),
            numberKey = Color(0xFFDDE6ED),
            numberKeyText = Color(0xFF22303C),
            functionKey = Color(0xFF8FA6B8),
            functionKeyText = Color(0xFFFFFFFF),
            operatorKey = Color(0xFF4FA3E3),
            operatorKeyText = Color(0xFFFFFFFF),
            equalsKey = Color(0xFFFF8C42),
            equalsKeyText = Color(0xFFFFFFFF),
            accent = Color(0xFF4FA3E3)
        )
    );

    companion object {
        val All: List<DecadeTheme> = entries
    }
}
