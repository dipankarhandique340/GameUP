package com.civclicker.game.domain.usecase

import com.civclicker.game.data.model.GameState
import com.civclicker.game.data.model.Upgrade
import javax.inject.Inject

class BuyUpgradeUseCase @Inject constructor() {
    operator fun invoke(state: GameState, upgradeId: String): GameState? {
        val upgrade = Upgrade.ALL.find { it.id == upgradeId } ?: return null

        if (upgradeId in state.purchasedUpgrades) return null
        if (state.resources < upgrade.cost) return null
        if (upgrade.era.eraIndex > state.currentEra.eraIndex) return null

        return state.copy(
            resources = state.resources - upgrade.cost,
            purchasedUpgrades = state.purchasedUpgrades + upgradeId
        )
    }
}
