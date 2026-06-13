package com.nexus.android.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nexus.android.data.local.dao.MessageDao
import com.nexus.android.data.local.entity.MessageEntity
import com.nexus.android.domain.model.AssistantMode
import com.nexus.android.domain.orchestrator.NexusBrain
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ChatViewModel @Inject constructor(
    private val nexusBrain: NexusBrain,
    private val messageDao: MessageDao
) : ViewModel() {

    private val _currentMode = MutableStateFlow(AssistantMode.CHAT)
    val currentMode = _currentMode.asStateFlow()

    val streamingMessage = nexusBrain.streamingMessage

    @OptIn(kotlinx.coroutines.ExperimentalCoroutinesApi::class)
    val messages: StateFlow<List<MessageEntity>> = nexusBrain.currentConversationId
        .flatMapLatest { id ->
            if (id != null) messageDao.getMessagesForConversation(id)
            else flowOf(emptyList())
        }
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    fun setMode(mode: AssistantMode) {
        _currentMode.value = mode
    }

    fun sendMessage(content: String) {
        viewModelScope.launch {
            val convId = nexusBrain.currentConversationId.value
                ?: nexusBrain.startNewConversation(_currentMode.value)

            nexusBrain.sendMessage(content, convId)
        }
    }
}
