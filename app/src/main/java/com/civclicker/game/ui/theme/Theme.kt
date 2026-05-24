package com.civclicker.game.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import com.civclicker.game.data.model.Era

val LocalEraColors = compositionLocalOf { EraGradients[Era.STONE_AGE]!! }

private val DarkColorScheme = darkColorScheme(
    primary = GoldPrimary,
    onPrimary = DarkBackground,
    primaryContainer = GoldDark,
    onPrimaryContainer = GoldLight,
    secondary = GoldDark,
    onSecondary = TextPrimary,
    background = DarkBackground,
    onBackground = TextPrimary,
    surface = DarkSurface,
    onSurface = TextPrimary,
    surfaceVariant = DarkCard,
    onSurfaceVariant = TextSecondary,
    error = ErrorRed,
    onError = TextPrimary
)

@Composable
fun CivClickerTheme(
    currentEra: Era = Era.STONE_AGE,
    content: @Composable () -> Unit
) {
    val eraColors = EraGradients[currentEra] ?: EraGradients[Era.STONE_AGE]!!

    CompositionLocalProvider(LocalEraColors provides eraColors) {
        MaterialTheme(
            colorScheme = DarkColorScheme,
            typography = CivClickerTypography,
            content = content
        )
    }
}
