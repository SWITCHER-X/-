package com.nexus.android.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.nexus.android.ui.components.*
import com.nexus.android.ui.viewmodel.ChatViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChatScreen(
    viewModel: ChatViewModel = hiltViewModel()
) {
    val messages by viewModel.messages.collectAsState()
    val currentMode by viewModel.currentMode.collectAsState()
    val streamingMessage by viewModel.streamingMessage.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Nexus") },
                actions = {
                    ModeSelector(
                        selectedMode = currentMode,
                        onModeSelected = { viewModel.setMode(it) }
                    )
                }
            )
        },
        bottomBar = {
            ChatInput(
                onSendMessage = { viewModel.sendMessage(it) },
                onVoiceClick = { /* Handle Voice */ },
                onAttachClick = { /* Handle Attach */ }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            ) {
                items(messages) { message ->
                    MessageBubble(message = message)
                }
                streamingMessage?.let {
                    item { MessageBubble(message = it) }
                }
            }
        }
    }
}
