package com.civclicker.game.domain.usecase

import com.civclicker.game.data.model.GameState
import com.civclicker.game.domain.GameEngine
import javax.inject.Inject

class AdvanceEraUseCase @Inject constructor(
    private val gameEngine: GameEngine
) {
    operator fun invoke(state: GameState): GameState? {
        if (!gameEngine.canAdvanceEra(state)) return null
        val nextEra = gameEngine.getNextEra(state) ?: return null
        return state.copy(currentEra = nextEra)
    }
}
