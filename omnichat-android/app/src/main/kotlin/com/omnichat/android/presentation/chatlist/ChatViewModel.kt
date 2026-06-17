package com.omnichat.android.presentation.chatlist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.omnichat.android.data.repository.UnifiedRepository
import com.omnichat.android.domain.model.ChatItem
import com.omnichat.android.domain.model.Platform
import com.omnichat.android.presentation.base.MviIntent
import com.omnichat.android.presentation.base.MviState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class ChatState(
    val isLoading: Boolean = false,
    val chats: List<ChatItem> = emptyList(),
    val selectedPlatform: Platform? = null,
    val error: String? = null
) : MviState

sealed class ChatIntent : MviIntent {
    object Refresh : ChatIntent()
    data class FilterByPlatform(val platform: Platform?) : ChatIntent()
}

class ChatViewModel(private val repository: UnifiedRepository) : ViewModel() {

    private val _isLoading = MutableStateFlow(false)
    private val _selectedPlatform = MutableStateFlow<Platform?>(null)

    val state: StateFlow<ChatState> = combine(
        repository.filteredChats,
        _isLoading,
        _selectedPlatform
    ) { chats, loading, platform ->
        ChatState(isLoading = loading, chats = chats, selectedPlatform = platform)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), ChatState())

    fun processIntent(intent: ChatIntent) {
        when (intent) {
            is ChatIntent.Refresh -> refreshChats()
            is ChatIntent.FilterByPlatform -> filterChats(intent.platform)
        }
    }

    private fun refreshChats() {
        viewModelScope.launch {
            _isLoading.value = true
            repository.refreshAll()
            _isLoading.value = false
        }
    }

    private fun filterChats(platform: Platform?) {
        _selectedPlatform.value = platform
        repository.setFilter(platform)
    }
}
