package com.civclicker.game.ui.upgrades

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.civclicker.game.data.model.Era
import com.civclicker.game.data.model.Upgrade
import com.civclicker.game.ui.components.UpgradeRow
import com.civclicker.game.ui.game.UpgradeUiModel
import com.civclicker.game.ui.theme.GoldPrimary

@Composable
fun UpgradesPanel(
    upgrades: List<UpgradeUiModel>,
    onBuyUpgrade: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val upgradeEraMap = Upgrade.ALL.associate { it.id to it.era }

    val groupedUpgrades = Era.entries.mapNotNull { era ->
        val eraUpgrades = upgrades.filter { upgradeEraMap[it.id] == era }
        if (eraUpgrades.isNotEmpty()) era to eraUpgrades else null
    }

    LazyColumn(
        modifier = modifier.fillMaxSize()
    ) {
        groupedUpgrades.forEach { (era, eraUpgrades) ->
            item(key = "header_${era.name}") {
                Text(
                    text = era.displayName,
                    style = MaterialTheme.typography.titleLarge,
                    color = GoldPrimary,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                )
            }
            items(eraUpgrades, key = { it.id }) { upgrade ->
                UpgradeRow(
                    upgrade = upgrade,
                    onBuy = { onBuyUpgrade(upgrade.id) }
                )
            }
        }
    }
}
