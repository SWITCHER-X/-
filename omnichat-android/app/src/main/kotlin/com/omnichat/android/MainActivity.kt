package com.omnichat.android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.omnichat.android.data.repository.MockChatProvider
import com.omnichat.android.data.repository.SmsChatProvider
import com.omnichat.android.data.repository.SmsProvider
import com.omnichat.android.data.repository.UnifiedRepository
import com.omnichat.android.domain.model.Platform
import com.omnichat.android.presentation.chatlist.ChatViewModel
import com.omnichat.android.presentation.chatlist.ChatListScreen
import com.omnichat.android.presentation.theme.OmniChatTheme
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val smsProvider = SmsProvider(this)
        val unifiedRepository = UnifiedRepository(
            listOf(
                SmsChatProvider(smsProvider),
                MockChatProvider(Platform.WHATSAPP),
                MockChatProvider(Platform.TELEGRAM),
                MockChatProvider(Platform.SNAPCHAT)
            )
        )

        setContent {
            OmniChatTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val viewModel: ChatViewModel = viewModel(
                        factory = object : ViewModelProvider.Factory {
                            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                                return ChatViewModel(unifiedRepository) as T
                            }
                        }
                    )
                    ChatListScreen(viewModel = viewModel)
                }
            }
        }
    }
}
