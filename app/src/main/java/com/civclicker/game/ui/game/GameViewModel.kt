package com.civclicker.game.ui.game

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.civclicker.game.data.model.Building
import com.civclicker.game.data.model.Era
import com.civclicker.game.data.model.GameState
import com.civclicker.game.data.model.Upgrade
import com.civclicker.game.data.repository.GameRepository
import com.civclicker.game.domain.GameEngine
import com.civclicker.game.domain.usecase.AdvanceEraUseCase
import com.civclicker.game.domain.usecase.BuyBuildingUseCase
import com.civclicker.game.domain.usecase.BuyUpgradeUseCase
import com.civclicker.game.domain.usecase.ClickUseCase
import com.civclicker.game.domain.usecase.PrestigeUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import javax.inject.Inject

data class BuildingUiModel(
    val id: String,
    val name: String,
    val description: String,
    val iconEmoji: String,
    val count: Int,
    val cost: Double,
    val productionPerSecond: Double,
    val canAfford: Boolean
)

data class UpgradeUiModel(
    val id: String,
    val name: String,
    val description: String,
    val cost: Double,
    val multiplier: Double,
    val targetBuildingName: String?,
    val purchased: Boolean,
    val canAfford: Boolean,
    val eraReached: Boolean
)

data class PrestigeUiModel(
    val canPrestige: Boolean = false,
    val currentMultiplier: Double = 1.0,
    val nextMultiplier: Double = 1.1,
    val prestigeCount: Int = 0
)

data class GameUiState(
    val resources: Double = 0.0,
    val resourcesPerSecond: Double = 0.0,
    val currentEra: Era = Era.STONE_AGE,
    val buildings: List<BuildingUiModel> = emptyList(),
    val upgrades: List<UpgradeUiModel> = emptyList(),
    val canAdvanceEra: Boolean = false,
    val nextEra: Era? = null,
    val nextEraProgress: Float = 0f,
    val prestigeInfo: PrestigeUiModel = PrestigeUiModel(),
    val offlineEarnings: Double? = null,
    val achievements: Set<String> = emptySet(),
    val loginReward: Double? = null,
    val selectedTab: Int = 0,
    val clickCount: Long = 0,
    val totalClicks: Long = 0,
    val prestigeCount: Int = 0
)

@HiltViewModel
class GameViewModel @Inject constructor(
    private val gameRepository: GameRepository,
    private val gameEngine: GameEngine,
    private val clickUseCase: ClickUseCase,
    private val buyBuildingUseCase: BuyBuildingUseCase,
    private val buyUpgradeUseCase: BuyUpgradeUseCase,
    private val prestigeUseCase: PrestigeUseCase,
    private val advanceEraUseCase: AdvanceEraUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(GameUiState())
    val uiState: StateFlow<GameUiState> = _uiState.asStateFlow()

    private var gameState = GameState()
    private var gameLoopJob: Job? = null
    private var autoSaveJob: Job? = null

    init {
        viewModelScope.launch {
            loadGame()
            checkOfflineProgress()
            checkDailyLogin()
            startGameLoop()
            startAutoSave()
        }
    }

    private suspend fun loadGame() {
        val saved = gameRepository.loadGame()
        if (saved != null) {
            gameState = saved
        }
        updateUiState()
    }

    private fun checkOfflineProgress() {
        val currentTime = System.currentTimeMillis()
        val elapsedSeconds = (currentTime - gameState.lastSaveTime) / 1000

        if (elapsedSeconds >= 60) {
            val earnings = gameEngine.calculateOfflineProgress(gameState, elapsedSeconds)
            if (earnings > 0) {
                gameState = gameState.copy(
                    resources = gameState.resources + earnings,
                    totalResourcesEarned = gameState.totalResourcesEarned + earnings,
                    lastSaveTime = currentTime
                )
                _uiState.value = _uiState.value.copy(offlineEarnings = earnings)
            }
        }
    }

    private fun checkDailyLogin() {
        val today = LocalDate.now().format(DateTimeFormatter.ISO_LOCAL_DATE)
        if (gameState.lastLoginDate == today) return

        val yesterday = LocalDate.now().minusDays(1).format(DateTimeFormatter.ISO_LOCAL_DATE)
        val newStreak = if (gameState.lastLoginDate == yesterday) {
            gameState.loginStreak + 1
        } else {
            1
        }

        val bonus = newStreak * 100.0 * gameState.prestigeMultiplier
        gameState = gameState.copy(
            lastLoginDate = today,
            loginStreak = newStreak,
            resources = gameState.resources + bonus,
            totalResourcesEarned = gameState.totalResourcesEarned + bonus
        )
        _uiState.value = _uiState.value.copy(loginReward = bonus)
    }

    private fun startGameLoop() {
        gameLoopJob = viewModelScope.launch {
            var lastTime = System.currentTimeMillis()
            while (true) {
                delay(50)
                val currentTime = System.currentTimeMillis()
                val deltaSeconds = (currentTime - lastTime) / 1000.0
                lastTime = currentTime

                gameState = gameEngine.processTick(gameState, deltaSeconds)
                val newAchievements = gameEngine.checkAchievements(gameState)
                if (newAchievements != gameState.achievements) {
                    gameState = gameState.copy(achievements = newAchievements)
                }
                updateUiState()
            }
        }
    }

    private fun startAutoSave() {
        autoSaveJob = viewModelScope.launch {
            while (true) {
                delay(30_000)
                saveGame()
            }
        }
    }

    private suspend fun saveGame() {
        gameState = gameState.copy(lastSaveTime = System.currentTimeMillis())
        gameRepository.saveGame(gameState)
    }

    override fun onCleared() {
        super.onCleared()
        gameLoopJob?.cancel()
        autoSaveJob?.cancel()
        viewModelScope.launch {
            saveGame()
        }
    }

    fun onClick() {
        gameState = clickUseCase(gameState)
        updateUiState()
    }

    fun onBuyBuilding(buildingId: String) {
        val newState = buyBuildingUseCase(gameState, buildingId) ?: return
        gameState = newState
        updateUiState()
    }

    fun onBuyUpgrade(upgradeId: String) {
        val newState = buyUpgradeUseCase(gameState, upgradeId) ?: return
        gameState = newState
        updateUiState()
    }

    fun onPrestige() {
        val newState = prestigeUseCase(gameState) ?: return
        gameState = newState
        updateUiState()
    }

    fun onAdvanceEra() {
        val newState = advanceEraUseCase(gameState) ?: return
        gameState = newState
        updateUiState()
    }

    fun onDismissOfflineDialog() {
        _uiState.value = _uiState.value.copy(offlineEarnings = null)
    }

    fun onDismissLoginReward() {
        _uiState.value = _uiState.value.copy(loginReward = null)
    }

    fun onTabSelected(tab: Int) {
        _uiState.value = _uiState.value.copy(selectedTab = tab)
    }

    private fun updateUiState() {
        val productionPerSecond = gameEngine.calculateProductionPerSecond(gameState)
        val availableBuildings = gameEngine.getAvailableBuildings(gameState)
        val nextEra = gameEngine.getNextEra(gameState)
        val canAdvance = gameEngine.canAdvanceEra(gameState)

        val buildingModels = availableBuildings.map { building ->
            val owned = gameState.buildings[building.id] ?: 0
            val cost = gameEngine.calculateBuildingCost(building, owned)
            val buildingMultiplier = gameEngine.getBuildingMultiplier(building.id, gameState.purchasedUpgrades)
            val globalMultiplier = gameEngine.getGlobalMultiplier(gameState.purchasedUpgrades)
            val production = building.baseProduction * buildingMultiplier * globalMultiplier * gameState.prestigeMultiplier

            BuildingUiModel(
                id = building.id,
                name = building.name,
                description = building.description,
                iconEmoji = building.iconEmoji,
                count = owned,
                cost = cost,
                productionPerSecond = production,
                canAfford = gameState.resources >= cost
            )
        }

        val upgradeModels = Upgrade.ALL.map { upgrade ->
            val purchased = upgrade.id in gameState.purchasedUpgrades
            val eraReached = upgrade.era.eraIndex <= gameState.currentEra.eraIndex
            val targetName = upgrade.targetBuildingId?.let { targetId ->
                Building.ALL.find { it.id == targetId }?.name
            }

            UpgradeUiModel(
                id = upgrade.id,
                name = upgrade.name,
                description = upgrade.description,
                cost = upgrade.cost,
                multiplier = upgrade.multiplier,
                targetBuildingName = targetName,
                purchased = purchased,
                canAfford = gameState.resources >= upgrade.cost,
                eraReached = eraReached
            )
        }

        val nextMultiplier = gameEngine.calculatePrestigeBonus(gameState.totalResourcesEarned)
        val prestigeInfo = PrestigeUiModel(
            canPrestige = prestigeUseCase.canPrestige(gameState),
            currentMultiplier = gameState.prestigeMultiplier,
            nextMultiplier = nextMultiplier,
            prestigeCount = gameState.prestigeCount
        )

        val eraProgress = if (nextEra != null && nextEra.advancementCost > 0) {
            (gameState.totalResourcesEarned / nextEra.advancementCost).toFloat().coerceIn(0f, 1f)
        } else {
            1f
        }

        _uiState.value = GameUiState(
            resources = gameState.resources,
            resourcesPerSecond = productionPerSecond,
            currentEra = gameState.currentEra,
            buildings = buildingModels,
            upgrades = upgradeModels,
            canAdvanceEra = canAdvance,
            nextEra = nextEra,
            nextEraProgress = eraProgress,
            prestigeInfo = prestigeInfo,
            offlineEarnings = _uiState.value.offlineEarnings,
            achievements = gameState.achievements,
            loginReward = _uiState.value.loginReward,
            selectedTab = _uiState.value.selectedTab,
            clickCount = gameState.clickCount,
            totalClicks = gameState.totalClicks,
            prestigeCount = gameState.prestigeCount
        )
    }
}
