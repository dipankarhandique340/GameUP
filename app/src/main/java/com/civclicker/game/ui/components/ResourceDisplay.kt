package com.civclicker.game.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.civclicker.game.ui.theme.GoldPrimary
import com.civclicker.game.ui.theme.TextSecondary

fun formatNumber(value: Double): String {
    return when {
        value >= 1_000_000_000_000_000_000.0 -> String.format("%.1fQi", value / 1_000_000_000_000_000_000.0)
        value >= 1_000_000_000_000_000.0 -> String.format("%.1fQa", value / 1_000_000_000_000_000.0)
        value >= 1_000_000_000_000.0 -> String.format("%.1fT", value / 1_000_000_000_000.0)
        value >= 1_000_000_000.0 -> String.format("%.1fB", value / 1_000_000_000.0)
        value >= 1_000_000.0 -> String.format("%.1fM", value / 1_000_000.0)
        value >= 1_000.0 -> String.format("%.1fK", value / 1_000.0)
        else -> String.format("%.0f", value)
    }
}

@Composable
fun ResourceDisplay(
    resources: Double,
    resourcesPerSecond: Double,
    modifier: Modifier = Modifier
) {
    val animatedResources by animateFloatAsState(
        targetValue = resources.toFloat(),
        animationSpec = tween(durationMillis = 200),
        label = "resource_anim"
    )

    Column(
        modifier = modifier.padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = formatNumber(animatedResources.toDouble()),
            style = MaterialTheme.typography.displayLarge,
            color = GoldPrimary
        )
        Text(
            text = "${formatNumber(resourcesPerSecond)}/sec",
            style = MaterialTheme.typography.bodyMedium,
            color = TextSecondary
        )
    }
}
