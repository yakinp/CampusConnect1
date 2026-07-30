package com.campusconnect.app.components

import androidx.compose.material3.*
import androidx.compose.runtime.Composable

@Composable
fun ComingSoonDialog(
    showDialog: Boolean,
    featureName: String,
    onDismiss: () -> Unit
) {

    if (showDialog) {

        AlertDialog(

            onDismissRequest = onDismiss,

            title = {
                Text("🚧 Coming Soon")
            },

            text = {
                Text(
                    "$featureName is currently under development.\n\nIt will be available in a future update of CampusConnect."
                )
            },

            confirmButton = {

                Button(
                    onClick = onDismiss
                ) {
                    Text("OK")
                }

            }

        )

    }

}