package com.omnichat.android.data.remote

import com.omnichat.android.domain.model.ChatMessage

interface TelegramClient {
    suspend fun login()
    suspend fun sendMessage(message: ChatMessage)
    fun observeUpdates(onUpdate: (ChatMessage) -> Unit)
}
