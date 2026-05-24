package com.civclicker.game.domain.usecase

import com.civclicker.game.data.model.Era
import com.civclicker.game.data.model.GameState
import com.civclicker.game.domain.GameEngine
import javax.inject.Inject

class PrestigeUseCase @Inject constructor(
    private val gameEngine: GameEngine
) {
    fun canPrestige(state: GameState): Boolean {
        return state.currentEra == Era.SPACE_AGE
    }

    operator fun invoke(state: GameState): GameState? {
        if (!canPrestige(state)) return null

        val newMultiplier = gameEngine.calculatePrestigeBonus(state.totalResourcesEarned)

        return GameState(
            resources = 0.0,
            totalResourcesEarned = 0.0,
            currentEra = Era.STONE_AGE,
            buildings = emptyMap(),
            purchasedUpgrades = emptySet(),
            prestigeCount = state.prestigeCount + 1,
            prestigeMultiplier = newMultiplier,
            lastSaveTime = System.currentTimeMillis(),
            lastLoginDate = state.lastLoginDate,
            loginStreak = state.loginStreak,
            achievements = state.achievements,
            clickCount = 0,
            totalClicks = state.totalClicks
        )
    }
}
