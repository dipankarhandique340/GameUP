package com.civclicker.game.ui.game

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.civclicker.game.ui.components.BottomTabs
import com.civclicker.game.ui.components.BuildingRow
import com.civclicker.game.ui.components.ClickButton
import com.civclicker.game.ui.components.EraHeader
import com.civclicker.game.ui.components.OfflineProgressDialog
import com.civclicker.game.ui.components.ResourceDisplay
import com.civclicker.game.ui.components.formatNumber
import com.civclicker.game.ui.prestige.PrestigeScreen
import com.civclicker.game.ui.upgrades.UpgradesPanel

@Composable
fun GameScreen(
    viewModel: GameViewModel
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(uiState.loginReward) {
        uiState.loginReward?.let { reward ->
            snackbarHostState.showSnackbar(
                "Daily login bonus: +${formatNumber(reward)} resources!"
            )
            viewModel.onDismissLoginReward()
        }
    }

    if (uiState.offlineEarnings != null) {
        OfflineProgressDialog(
            earnings = uiState.offlineEarnings!!,
            onDismiss = { viewModel.onDismissOfflineDialog() }
        )
    }

    Scaffold(
        bottomBar = {
            BottomTabs(
                selectedTab = uiState.selectedTab,
                onTabSelected = { viewModel.onTabSelected(it) }
            )
        },
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState) { data ->
                Snackbar(snackbarData = data)
            }
        }
    ) { paddingValues ->
        when (uiState.selectedTab) {
            0 -> BuildingsTab(
                uiState = uiState,
                onBuyBuilding = { viewModel.onBuyBuilding(it) },
                onClick = { viewModel.onClick() },
                onAdvanceEra = { viewModel.onAdvanceEra() },
                modifier = Modifier.padding(paddingValues)
            )
            1 -> UpgradesPanel(
                upgrades = uiState.upgrades,
                onBuyUpgrade = { viewModel.onBuyUpgrade(it) },
                modifier = Modifier.padding(paddingValues)
            )
            2 -> PrestigeScreen(
                prestigeInfo = uiState.prestigeInfo,
                achievements = uiState.achievements,
                onPrestige = { viewModel.onPrestige() },
                modifier = Modifier.padding(paddingValues)
            )
        }
    }
}

@Composable
private fun BuildingsTab(
    uiState: GameUiState,
    onBuyBuilding: (String) -> Unit,
    onClick: () -> Unit,
    onAdvanceEra: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxSize()
    ) {
        EraHeader(
            currentEra = uiState.currentEra,
            nextEra = uiState.nextEra,
            progress = uiState.nextEraProgress,
            canAdvanceEra = uiState.canAdvanceEra,
            onAdvanceEra = onAdvanceEra
        )

        ResourceDisplay(
            resources = uiState.resources,
            resourcesPerSecond = uiState.resourcesPerSecond
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .weight(1f),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {
            ClickButton(
                onClick = onClick
            )

            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn {
                items(uiState.buildings) { building ->
                    BuildingRow(
                        building = building,
                        onBuy = { onBuyBuilding(building.id) }
                    )
                }
            }
        }
    }
}
