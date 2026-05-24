package com.civclicker.game.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.civclicker.game.ui.game.UpgradeUiModel
import com.civclicker.game.ui.theme.DarkCard
import com.civclicker.game.ui.theme.DisabledGray
import com.civclicker.game.ui.theme.GoldPrimary
import com.civclicker.game.ui.theme.SuccessGreen
import com.civclicker.game.ui.theme.TextPrimary
import com.civclicker.game.ui.theme.TextSecondary

@Composable
fun UpgradeRow(
    upgrade: UpgradeUiModel,
    onBuy: () -> Unit,
    modifier: Modifier = Modifier
) {
    val backgroundColor = when {
        upgrade.purchased -> SuccessGreen.copy(alpha = 0.15f)
        !upgrade.eraReached -> DisabledGray.copy(alpha = 0.1f)
        else -> DarkCard
    }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 4.dp),
        colors = CardDefaults.cardColors(containerColor = backgroundColor)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = upgrade.name,
                    style = MaterialTheme.typography.titleMedium,
                    color = if (upgrade.eraReached) TextPrimary else DisabledGray
                )
                Text(
                    text = upgrade.description,
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary
                )
                val effectText = if (upgrade.targetBuildingName != null) {
                    "x${upgrade.multiplier} to ${upgrade.targetBuildingName}"
                } else {
                    "x${upgrade.multiplier} Global"
                }
                Text(
                    text = effectText,
                    style = MaterialTheme.typography.bodySmall,
                    color = GoldPrimary.copy(alpha = 0.8f)
                )
            }

            when {
                upgrade.purchased -> {
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = "Purchased",
                        tint = SuccessGreen
                    )
                }
                !upgrade.eraReached -> {
                    Icon(
                        imageVector = Icons.Default.Lock,
                        contentDescription = "Locked",
                        tint = DisabledGray
                    )
                }
                else -> {
                    Button(
                        onClick = onBuy,
                        enabled = upgrade.canAfford,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = GoldPrimary,
                            disabledContainerColor = DisabledGray
                        )
                    ) {
                        Text(
                            text = formatNumber(upgrade.cost),
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                }
            }
        }
    }
}
