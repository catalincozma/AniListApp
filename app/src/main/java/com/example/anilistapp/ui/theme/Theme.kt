package com.example.anilistapp.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import com.example.anilistapp.presentation.ui.theme.DarkNavy
import com.example.anilistapp.presentation.ui.theme.White


private val LightColorScheme = lightColorScheme(
    primary = DarkNavy,
    background = White,
    surface = White,
    onPrimary = White,
    onBackground = DarkNavy,
    onSurface = DarkNavy
)


@Composable
fun AniListAppTheme(
    content: @Composable () -> Unit
) {

    MaterialTheme(
        colorScheme = LightColorScheme,
        typography = AniListTypography,
        content = content
    )
}