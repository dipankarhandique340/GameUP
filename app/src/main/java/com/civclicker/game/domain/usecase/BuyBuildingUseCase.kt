package com.civclicker.game.domain.usecase

import com.civclicker.game.data.model.Building
import com.civclicker.game.data.model.GameState
import com.civclicker.game.domain.GameEngine
import javax.inject.Inject

class BuyBuildingUseCase @Inject constructor(
    private val gameEngine: GameEngine
) {
    operator fun invoke(state: GameState, buildingId: String): GameState? {
        val building = Building.ALL.find { it.id == buildingId } ?: return null
        val owned = state.buildings[buildingId] ?: 0
        val cost = gameEngine.calculateBuildingCost(building, owned)

        if (state.resources < cost) return null

        val newBuildings = state.buildings.toMutableMap()
        newBuildings[buildingId] = owned + 1

        return state.copy(
            resources = state.resources - cost,
            buildings = newBuildings
        )
    }
}
