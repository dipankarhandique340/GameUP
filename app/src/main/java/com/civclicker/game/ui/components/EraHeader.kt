package com.civclicker.game.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.dp
import com.civclicker.game.data.model.Era
import com.civclicker.game.ui.theme.GoldPrimary
import com.civclicker.game.ui.theme.LocalEraColors
import com.civclicker.game.ui.theme.TextPrimary
import com.civclicker.game.ui.theme.TextSecondary

@Composable
fun EraHeader(
    currentEra: Era,
    nextEra: Era?,
    progress: Float,
    canAdvanceEra: Boolean,
    onAdvanceEra: () -> Unit,
    modifier: Modifier = Modifier
) {
    val eraColors = LocalEraColors.current

    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(
                brush = Brush.horizontalGradient(
                    colors = listOf(eraColors.start, eraColors.end)
                )
            )
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = currentEra.displayName,
            style = MaterialTheme.typography.headlineMedium,
            color = TextPrimary
        )

        if (nextEra != null) {
            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                color = GoldPrimary,
                trackColor = TextSecondary.copy(alpha = 0.3f)
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Next: ${nextEra.displayName}",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary
                )

                if (canAdvanceEra) {
                    Button(
                        onClick = onAdvanceEra,
                        colors = ButtonDefaults.buttonColors(containerColor = GoldPrimary)
                    ) {
                        Text(
                            text = "Advance to ${nextEra.displayName}!",
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                }
            }
        }
    }
}
