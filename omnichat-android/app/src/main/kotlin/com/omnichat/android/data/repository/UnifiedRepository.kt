package com.omnichat.android.data.repository

import com.omnichat.android.data.ChatProvider
import com.omnichat.android.domain.model.ChatItem
import com.omnichat.android.domain.model.Platform
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.update

class UnifiedRepository(private val providers: List<ChatProvider>) {

    private val _filter = MutableStateFlow<Platform?>(null)
    private val _refreshTrigger = MutableStateFlow(0) // Use counter to ensure emissions

    @OptIn(ExperimentalCoroutinesApi::class)
    val allChats: Flow<List<ChatItem>> = _refreshTrigger.flatMapLatest {
        combine(
            providers.map { provider ->
                flow {
                    while(true) {
                        emit(provider.getAllChats())
                        delay(10000)
                    }
                }
            }
        ) { providerLists ->
            providerLists.flatten()
                .sortedByDescending { it.timestamp }
                .distinctBy { "${it.platform}_${it.id}" }
        }
    }

    val filteredChats: Flow<List<ChatItem>> = combine(allChats, _filter) { chats, filter ->
        if (filter == null) chats else chats.filter { it.platform == filter }
    }

    fun setFilter(platform: Platform?) {
        _filter.value = platform
    }

    fun refreshAll() {
        _refreshTrigger.update { it + 1 }
    }
}
