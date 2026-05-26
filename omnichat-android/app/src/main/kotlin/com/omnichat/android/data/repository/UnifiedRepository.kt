package com.omnichat.android.data.repository

import com.omnichat.android.data.ChatProvider
import com.omnichat.android.domain.model.ChatItem
import com.omnichat.android.domain.model.Platform
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow

class UnifiedRepository(private val providers: List<ChatProvider>) {

    private val _filter = MutableStateFlow<Platform?>(null)
    private val _refreshTrigger = MutableStateFlow(Unit)

    @OptIn(ExperimentalCoroutinesApi::class)
    val allChats: Flow<List<ChatItem>> = _refreshTrigger.flatMapLatest {
        combine(
            providers.map { provider ->
                flow {
                    emit(provider.getAllChats())
                }
            }
        ) { providerLists ->
            providerLists.flatten()
                .sortedByDescending { it.timestamp }
                .distinctBy { it.id } // User specifically said "deduplicating by chat ID"
        }
    }

    val filteredChats: Flow<List<ChatItem>> = combine(allChats, _filter) { chats, filter ->
        if (filter == null) chats else chats.filter { it.platform == filter }
    }

    fun setFilter(platform: Platform?) {
        _filter.value = platform
    }

    fun refreshAll() {
        _refreshTrigger.value = Unit
    }
}
