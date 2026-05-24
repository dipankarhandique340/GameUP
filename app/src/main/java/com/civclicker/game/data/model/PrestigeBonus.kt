package com.civclicker.game.data.model

data class PrestigeBonus(
    val currentMultiplier: Double,
    val nextMultiplier: Double,
    val prestigeCount: Int
) {
    companion object {
        fun calculate(totalResourcesEarned: Double, currentPrestigeCount: Int): PrestigeBonus {
            val bonus = 1.0 + Math.floor(Math.sqrt(totalResourcesEarned / 1e12)) * 0.1
            val nextBonus = 1.0 + Math.floor(Math.sqrt(totalResourcesEarned / 1e12) + 1) * 0.1
            return PrestigeBonus(bonus, nextBonus, currentPrestigeCount)
        }
    }
}
