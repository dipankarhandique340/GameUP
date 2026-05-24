package com.civclicker.game.ui.prestige

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.civclicker.game.ui.game.PrestigeUiModel
import com.civclicker.game.ui.theme.DarkCard
import com.civclicker.game.ui.theme.DisabledGray
import com.civclicker.game.ui.theme.ErrorRed
import com.civclicker.game.ui.theme.GoldPrimary
import com.civclicker.game.ui.theme.SuccessGreen
import com.civclicker.game.ui.theme.TextPrimary
import com.civclicker.game.ui.theme.TextSecondary

@Composable
fun PrestigeScreen(
    prestigeInfo: PrestigeUiModel,
    achievements: Set<String>,
    onPrestige: () -> Unit,
    modifier: Modifier = Modifier
) {
    var showConfirmation by remember { mutableStateOf(false) }

    if (showConfirmation) {
        AlertDialog(
            onDismissRequest = { showConfirmation = false },
            title = {
                Text(
                    text = "Confirm Prestige",
                    style = MaterialTheme.typography.titleLarge,
                    color = TextPrimary
                )
            },
            text = {
                Text(
                    text = "This will reset all progress but grant a permanent production multiplier. Are you sure?",
                    style = MaterialTheme.typography.bodyLarge,
                    color = TextSecondary
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        showConfirmation = false
                        onPrestige()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = ErrorRed)
                ) {
                    Text("Prestige")
                }
            },
            dismissButton = {
                TextButton(onClick = { showConfirmation = false }) {
                    Text("Cancel", color = TextSecondary)
                }
            }
        )
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        item {
            Text(
                text = "Prestige",
                style = MaterialTheme.typography.headlineMedium,
                color = GoldPrimary,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(16.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = DarkCard)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Prestige Level: ${prestigeInfo.prestigeCount}",
                        style = MaterialTheme.typography.titleLarge,
                        color = TextPrimary
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Current Multiplier: x${String.format("%.1f", prestigeInfo.currentMultiplier)}",
                        style = MaterialTheme.typography.bodyLarge,
                        color = GoldPrimary
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Next Prestige Multiplier: x${String.format("%.1f", prestigeInfo.nextMultiplier)}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextSecondary
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = DarkCard)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "How Prestige Works",
                        style = MaterialTheme.typography.titleMedium,
                        color = TextPrimary
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "When you reach the Space Age, you can prestige to restart with a permanent production multiplier. " +
                                "The multiplier is based on your total resources earned. " +
                                "All buildings and upgrades are reset, but your achievements and total click count are preserved.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextSecondary
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            if (!prestigeInfo.canPrestige) {
                Text(
                    text = "Reach the Space Age to prestige",
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextSecondary,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(8.dp))
            }

            Button(
                onClick = { showConfirmation = true },
                enabled = prestigeInfo.canPrestige,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = GoldPrimary,
                    disabledContainerColor = DisabledGray
                )
            ) {
                Text(
                    text = "Prestige",
                    style = MaterialTheme.typography.titleMedium
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Achievements",
                style = MaterialTheme.typography.titleLarge,
                color = GoldPrimary,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))
        }

        items(getAchievementList()) { achievement ->
            val unlocked = achievement.id in achievements
            AchievementRow(
                name = achievement.name,
                description = achievement.description,
                unlocked = unlocked
            )
        }
    }
}

@Composable
private fun AchievementRow(
    name: String,
    description: String,
    unlocked: Boolean
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 2.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (unlocked) SuccessGreen.copy(alpha = 0.1f) else DarkCard
        )
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(
                text = if (unlocked) "$name ✓" else name,
                style = MaterialTheme.typography.titleMedium,
                color = if (unlocked) SuccessGreen else DisabledGray
            )
            Text(
                text = description,
                style = MaterialTheme.typography.bodySmall,
                color = TextSecondary
            )
        }
    }
}

private data class AchievementInfo(val id: String, val name: String, val description: String)

private fun getAchievementList(): List<AchievementInfo> = listOf(
    AchievementInfo("clicker_100", "Dedicated Clicker", "Click 100 times"),
    AchievementInfo("clicker_1000", "Click Master", "Click 1,000 times"),
    AchievementInfo("clicker_10000", "Click Legend", "Click 10,000 times"),
    AchievementInfo("builder_10", "Small Village", "Own 10 buildings"),
    AchievementInfo("builder_50", "Growing Town", "Own 50 buildings"),
    AchievementInfo("builder_100", "Mighty City", "Own 100 buildings"),
    AchievementInfo("era_bronze", "Bronze Discovery", "Reach the Bronze Age"),
    AchievementInfo("era_medieval", "Medieval Times", "Reach the Medieval era"),
    AchievementInfo("era_industrial", "Industrial Revolution", "Reach the Industrial era"),
    AchievementInfo("era_space", "To the Stars", "Reach the Space Age"),
    AchievementInfo("prestige_1", "Fresh Start", "Prestige for the first time"),
    AchievementInfo("prestige_5", "Eternal Cycle", "Prestige 5 times"),
    AchievementInfo("millionaire", "Millionaire", "Earn 1 million total resources"),
    AchievementInfo("billionaire", "Billionaire", "Earn 1 billion total resources"),
    AchievementInfo("trillionaire", "Trillionaire", "Earn 1 trillion total resources")
)
