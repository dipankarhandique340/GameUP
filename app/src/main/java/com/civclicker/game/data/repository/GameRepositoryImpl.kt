package com.civclicker.game.data.repository

import com.civclicker.game.data.local.GameDao
import com.civclicker.game.data.local.GameStateEntity
import com.civclicker.game.data.model.GameState
import com.google.gson.Gson
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class GameRepositoryImpl @Inject constructor(
    private val gameDao: GameDao,
    private val gson: Gson
) : GameRepository {

    override suspend fun loadGame(): GameState? {
        val entity = gameDao.getGameState() ?: return null
        return try {
            gson.fromJson(entity.gameStateJson, GameState::class.java)
        } catch (e: Exception) {
            null
        }
    }

    override suspend fun saveGame(state: GameState) {
        val json = gson.toJson(state)
        val entity = GameStateEntity(
            id = 1,
            gameStateJson = json,
            lastModified = System.currentTimeMillis()
        )
        gameDao.saveGameState(entity)
    }

    override suspend fun deleteGame() {
        gameDao.deleteGameState()
    }
}
