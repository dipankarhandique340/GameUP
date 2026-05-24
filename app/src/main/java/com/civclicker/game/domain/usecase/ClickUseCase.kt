package com.civclicker.game.domain.usecase

import com.civclicker.game.data.model.GameState
import com.civclicker.game.domain.GameEngine
import javax.inject.Inject

class ClickUseCase @Inject constructor(
    private val gameEngine: GameEngine
) {
    operator fun invoke(state: GameState): GameState {
        return gameEngine.processClick(state)
    }
}
