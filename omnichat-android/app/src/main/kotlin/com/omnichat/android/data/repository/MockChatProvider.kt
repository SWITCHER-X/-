package com.omnichat.android.data.repository

import com.omnichat.android.data.ChatProvider
import com.omnichat.android.data.DummyData
import com.omnichat.android.domain.model.ChatItem
import com.omnichat.android.domain.model.Platform

class MockChatProvider(override val platform: Platform) : ChatProvider {
    override suspend fun getAllChats(): List<ChatItem> {
        return DummyData.chats.filter { it.platform == platform }
    }

    override suspend fun sendMessage(chatId: Int, text: String): Boolean {
        return true
    }
}
