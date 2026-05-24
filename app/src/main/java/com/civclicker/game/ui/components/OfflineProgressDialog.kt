package com.civclicker.game.ui.components

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.civclicker.game.ui.theme.GoldPrimary
import com.civclicker.game.ui.theme.TextPrimary
import com.civclicker.game.ui.theme.TextSecondary

@Composable
fun OfflineProgressDialog(
    earnings: Double,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = "Welcome Back!",
                style = MaterialTheme.typography.titleLarge,
                color = TextPrimary
            )
        },
        text = {
            Text(
                text = "While you were away, your civilization earned ${formatNumber(earnings)} resources!",
                style = MaterialTheme.typography.bodyLarge,
                color = TextSecondary
            )
        },
        confirmButton = {
            Button(
                onClick = onDismiss,
                colors = ButtonDefaults.buttonColors(containerColor = GoldPrimary)
            ) {
                Text(
                    text = "Collect",
                    style = MaterialTheme.typography.labelLarge
                )
            }
        }
    )
}
