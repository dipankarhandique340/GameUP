package com.civclicker.game.data.model

data class GameState(
    val resources: Double = 0.0,
    val totalResourcesEarned: Double = 0.0,
    val currentEra: Era = Era.STONE_AGE,
    val buildings: Map<String, Int> = emptyMap(),
    val purchasedUpgrades: Set<String> = emptySet(),
    val prestigeCount: Int = 0,
    val prestigeMultiplier: Double = 1.0,
    val lastSaveTime: Long = System.currentTimeMillis(),
    val lastLoginDate: String = "",
    val loginStreak: Int = 0,
    val achievements: Set<String> = emptySet(),
    val clickCount: Long = 0,
    val totalClicks: Long = 0
)
