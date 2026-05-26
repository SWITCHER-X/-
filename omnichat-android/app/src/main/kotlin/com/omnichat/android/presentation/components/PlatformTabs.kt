package com.omnichat.android.presentation.components

import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.omnichat.android.domain.model.Platform

@Composable
fun PlatformTabs(
    selectedPlatform: Platform?,
    onPlatformSelected: (Platform?) -> Unit,
    modifier: Modifier = Modifier
) {
    NavigationBar(modifier = modifier) {
        NavigationBarItem(
            selected = selectedPlatform == null,
            onClick = { onPlatformSelected(null) },
            label = { Text("All") },
            icon = { /* Icon */ }
        )
        Platform.values().forEach { platform ->
            NavigationBarItem(
                selected = selectedPlatform == platform,
                onClick = { onPlatformSelected(platform) },
                label = { Text(platform.name) },
                icon = { /* Icon */ }
            )
        }
    }
}
