package com.omnichat.android.presentation.chatlist

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import com.omnichat.android.domain.model.Platform
import com.omnichat.android.presentation.components.ConnectionStatusBar
import com.omnichat.android.presentation.components.PlatformTabs

@Composable
fun ChatListScreen(viewModel: ChatViewModel) {
    val state by viewModel.state.collectAsState()

    Scaffold(
        topBar = {
            ConnectionStatusBar(
                platformStatuses = mapOf(
                    Platform.SMS to true,
                    Platform.TELEGRAM to false,
                    Platform.WHATSAPP to false,
                    Platform.SNAPCHAT to false
                )
            )
        },
        bottomBar = {
            PlatformTabs(
                selectedPlatform = state.selectedPlatform,
                onPlatformSelected = { platform ->
                    viewModel.processIntent(ChatIntent.FilterByPlatform(platform))
                }
            )
        }
    ) { paddingValues ->
        UnifiedChatList(
            chats = state.chats,
            modifier = Modifier.padding(paddingValues)
        )
    }
}
