package com.civclicker.game.data.repository

import com.civclicker.game.data.model.GameState

interface GameRepository {
    suspend fun loadGame(): GameState?
    suspend fun saveGame(state: GameState)
    suspend fun deleteGame()
}
