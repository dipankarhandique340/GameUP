package com.civclicker.game.domain

import com.civclicker.game.data.model.Building
import com.civclicker.game.data.model.Era
import com.civclicker.game.data.model.GameState
import com.civclicker.game.data.model.Upgrade
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class GameEngine @Inject constructor() {

    fun calculateProductionPerSecond(state: GameState): Double {
        val globalMultiplier = getGlobalMultiplier(state.purchasedUpgrades)
        val prestigeMultiplier = state.prestigeMultiplier

        return Building.ALL.sumOf { building ->
            val count = state.buildings[building.id] ?: 0
            if (count == 0) {
                0.0
            } else {
                val buildingMultiplier = getBuildingMultiplier(building.id, state.purchasedUpgrades)
                building.baseProduction * count * buildingMultiplier * globalMultiplier * prestigeMultiplier
            }
        }
    }

    fun calculateBuildingCost(building: Building, owned: Int): Double {
        return building.baseCost * Math.pow(building.costMultiplier, owned.toDouble())
    }

    fun processClick(state: GameState): GameState {
        val clickValue = 1.0 * state.prestigeMultiplier
        return state.copy(
            resources = state.resources + clickValue,
            totalResourcesEarned = state.totalResourcesEarned + clickValue,
            clickCount = state.clickCount + 1,
            totalClicks = state.totalClicks + 1
        )
    }

    fun processTick(state: GameState, deltaSeconds: Double): GameState {
        val production = calculateProductionPerSecond(state) * deltaSeconds
        return state.copy(
            resources = state.resources + production,
            totalResourcesEarned = state.totalResourcesEarned + production
        )
    }

    fun calculateOfflineProgress(state: GameState, elapsedSeconds: Long): Double {
        val cappedSeconds = minOf(elapsedSeconds, 8 * 60 * 60L)
        val production = calculateProductionPerSecond(state)
        return production * cappedSeconds * 0.5
    }

    fun canAdvanceEra(state: GameState): Boolean {
        val nextEra = getNextEra(state) ?: return false
        return state.totalResourcesEarned >= nextEra.advancementCost
    }

    fun getNextEra(state: GameState): Era? {
        val currentIndex = state.currentEra.eraIndex
        return Era.entries.find { it.eraIndex == currentIndex + 1 }
    }

    fun calculatePrestigeBonus(totalEarned: Double): Double {
        return 1.0 + Math.floor(Math.sqrt(totalEarned / 1e12)) * 0.1
    }

    fun getAvailableBuildings(state: GameState): List<Building> {
        return Building.ALL.filter { it.era.eraIndex <= state.currentEra.eraIndex }
    }

    fun getAvailableUpgrades(state: GameState): List<Upgrade> {
        return Upgrade.ALL.filter {
            it.era.eraIndex <= state.currentEra.eraIndex && it.id !in state.purchasedUpgrades
        }
    }

    fun getBuildingMultiplier(buildingId: String, purchasedUpgrades: Set<String>): Double {
        return Upgrade.ALL
            .filter { it.id in purchasedUpgrades && it.targetBuildingId == buildingId }
            .fold(1.0) { acc, upgrade -> acc * upgrade.multiplier }
    }

    fun getGlobalMultiplier(purchasedUpgrades: Set<String>): Double {
        return Upgrade.ALL
            .filter { it.id in purchasedUpgrades && it.targetBuildingId == null }
            .fold(1.0) { acc, upgrade -> acc * upgrade.multiplier }
    }

    fun checkAchievements(state: GameState): Set<String> {
        val achievements = mutableSetOf<String>()

        // Click milestones
        if (state.totalClicks >= 100) achievements.add("clicker_100")
        if (state.totalClicks >= 1000) achievements.add("clicker_1000")
        if (state.totalClicks >= 10000) achievements.add("clicker_10000")

        // Building milestones
        val totalBuildings = state.buildings.values.sum()
        if (totalBuildings >= 10) achievements.add("builder_10")
        if (totalBuildings >= 50) achievements.add("builder_50")
        if (totalBuildings >= 100) achievements.add("builder_100")

        // Era milestones
        if (state.currentEra.eraIndex >= 1) achievements.add("era_bronze")
        if (state.currentEra.eraIndex >= 3) achievements.add("era_medieval")
        if (state.currentEra.eraIndex >= 5) achievements.add("era_industrial")
        if (state.currentEra.eraIndex >= 7) achievements.add("era_space")

        // Prestige milestones
        if (state.prestigeCount >= 1) achievements.add("prestige_1")
        if (state.prestigeCount >= 5) achievements.add("prestige_5")

        // Resource milestones
        if (state.totalResourcesEarned >= 1_000_000) achievements.add("millionaire")
        if (state.totalResourcesEarned >= 1_000_000_000) achievements.add("billionaire")
        if (state.totalResourcesEarned >= 1_000_000_000_000) achievements.add("trillionaire")

        return achievements
    }
}
