
package com.example.ternakku.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val TernakColorScheme = lightColorScheme(
    primary = ForestGreen,
    onPrimary = White,
    secondary = SageGreen,
    onSecondary = DarkText,
    background = BackgroundColor,
    onBackground = DarkText,
    surface = White,
    onSurface = DarkText,
    error = Red
)

@Composable
fun TernakKUTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = TernakColorScheme,
        typography = Typography,
        content = content
    )
}
