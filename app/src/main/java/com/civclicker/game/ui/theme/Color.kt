package com.civclicker.game.ui.theme

import androidx.compose.ui.graphics.Color
import com.civclicker.game.data.model.Era

// Dark backgrounds
val DarkBackground = Color(0xFF0D1117)
val DarkSurface = Color(0xFF161B22)
val DarkCard = Color(0xFF21262D)

// Gold accents
val GoldPrimary = Color(0xFFFFD700)
val GoldDark = Color(0xFFB8860B)
val GoldLight = Color(0xFFFFF8DC)

// Status colors
val SuccessGreen = Color(0xFF4CAF50)
val ErrorRed = Color(0xFFE53935)
val DisabledGray = Color(0xFF6E7681)

// Text colors
val TextPrimary = Color(0xFFE6EDF3)
val TextSecondary = Color(0xFF8B949E)

// Era gradient colors
data class EraColors(val start: Color, val end: Color)

val EraGradients: Map<Era, EraColors> = mapOf(
    Era.STONE_AGE to EraColors(Color(0xFF8D6E63), Color(0xFF5D4037)),
    Era.BRONZE_AGE to EraColors(Color(0xFFFF8F00), Color(0xFFE65100)),
    Era.IRON_AGE to EraColors(Color(0xFF616161), Color(0xFF37474F)),
    Era.MEDIEVAL to EraColors(Color(0xFF7B1FA2), Color(0xFF1A237E)),
    Era.RENAISSANCE to EraColors(Color(0xFF00897B), Color(0xFF2E7D32)),
    Era.INDUSTRIAL to EraColors(Color(0xFFB71C1C), Color(0xFFE65100)),
    Era.MODERN to EraColors(Color(0xFF1565C0), Color(0xFF00BCD4)),
    Era.SPACE_AGE to EraColors(Color(0xFF4A148C), Color(0xFF212121))
)
