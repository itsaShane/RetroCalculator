package com.itsashane.retrocalculator.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

@Composable
fun RetroCalculatorTheme(
    decade: DecadeTheme = DecadeTheme.EIGHTIES,
    content: @Composable () -> Unit
) {
    val palette = decade.palette
    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = palette.accent,
            background = palette.background,
            surface = palette.display,
            onSurface = palette.displayText
        ),
        content = content
    )
}
