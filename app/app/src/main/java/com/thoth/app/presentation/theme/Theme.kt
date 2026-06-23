package com.thoth.app.presentation.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val Primary    = Color(0xFF6750A4)
private val Secondary  = Color(0xFF625B71)
private val Tertiary   = Color(0xFF7D5260)
private val Background = Color(0xFFFFFBFE)
private val Surface    = Color(0xFFFFFBFE)

private val LightColors = lightColorScheme(
    primary   = Primary,
    secondary = Secondary,
    tertiary  = Tertiary,
    background = Background,
    surface   = Surface
)

@Composable
fun ThothTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColors,
        content     = content
    )
}
