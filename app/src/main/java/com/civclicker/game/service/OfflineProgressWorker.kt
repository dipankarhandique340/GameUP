package com.civclicker.game.service

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.civclicker.game.data.repository.GameRepository
import com.civclicker.game.domain.GameEngine
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject

@HiltWorker
class OfflineProgressWorker @AssistedInject constructor(
    @Assisted appContext: Context,
    @Assisted workerParams: WorkerParameters,
    private val gameRepository: GameRepository,
    private val gameEngine: GameEngine
) : CoroutineWorker(appContext, workerParams) {

    override suspend fun doWork(): Result {
        val state = gameRepository.loadGame() ?: return Result.success()

        val currentTime = System.currentTimeMillis()
        val elapsedSeconds = (currentTime - state.lastSaveTime) / 1000

        if (elapsedSeconds < 60) return Result.success()

        val earnings = gameEngine.calculateOfflineProgress(state, elapsedSeconds)

        if (earnings > 0) {
            val updatedState = state.copy(
                resources = state.resources + earnings,
                totalResourcesEarned = state.totalResourcesEarned + earnings,
                lastSaveTime = currentTime
            )
            gameRepository.saveGame(updatedState)

            val notificationHelper = NotificationHelper(applicationContext)
            notificationHelper.showOfflineProgressNotification(earnings)
        }

        return Result.success()
    }
}
