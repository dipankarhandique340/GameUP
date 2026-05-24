package com.civclicker.game.data.model

enum class Era(
    val displayName: String,
    val eraIndex: Int,
    val advancementCost: Double,
    val gradientStart: Long,
    val gradientEnd: Long
) {
    STONE_AGE(
        displayName = "Stone Age",
        eraIndex = 0,
        advancementCost = 0.0,
        gradientStart = 0xFF8D6E63,
        gradientEnd = 0xFF5D4037
    ),
    BRONZE_AGE(
        displayName = "Bronze Age",
        eraIndex = 1,
        advancementCost = 1_000.0,
        gradientStart = 0xFFFF8F00,
        gradientEnd = 0xFFE65100
    ),
    IRON_AGE(
        displayName = "Iron Age",
        eraIndex = 2,
        advancementCost = 50_000.0,
        gradientStart = 0xFF616161,
        gradientEnd = 0xFF37474F
    ),
    MEDIEVAL(
        displayName = "Medieval",
        eraIndex = 3,
        advancementCost = 1_000_000.0,
        gradientStart = 0xFF7B1FA2,
        gradientEnd = 0xFF1A237E
    ),
    RENAISSANCE(
        displayName = "Renaissance",
        eraIndex = 4,
        advancementCost = 50_000_000.0,
        gradientStart = 0xFF00897B,
        gradientEnd = 0xFF2E7D32
    ),
    INDUSTRIAL(
        displayName = "Industrial",
        eraIndex = 5,
        advancementCost = 1_000_000_000.0,
        gradientStart = 0xFFB71C1C,
        gradientEnd = 0xFFE65100
    ),
    MODERN(
        displayName = "Modern",
        eraIndex = 6,
        advancementCost = 100_000_000_000.0,
        gradientStart = 0xFF1565C0,
        gradientEnd = 0xFF00BCD4
    ),
    SPACE_AGE(
        displayName = "Space Age",
        eraIndex = 7,
        advancementCost = 10_000_000_000_000.0,
        gradientStart = 0xFF4A148C,
        gradientEnd = 0xFF212121
    )
}
