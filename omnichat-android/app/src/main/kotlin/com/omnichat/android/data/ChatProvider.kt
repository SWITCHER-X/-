package com.omnichat.android.data

import com.omnichat.android.domain.model.ChatItem
import com.omnichat.android.domain.model.Platform

interface ChatProvider {
    val platform: Platform
    suspend fun getAllChats(): List<ChatItem>
    suspend fun sendMessage(chatId: Int, text: String): Boolean
}
