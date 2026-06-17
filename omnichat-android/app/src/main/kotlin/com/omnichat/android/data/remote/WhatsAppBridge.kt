package com.omnichat.android.data.remote

import com.omnichat.android.domain.model.ChatMessage

interface WhatsAppBridge {
    suspend fun connect()
    suspend fun disconnect()
    suspend fun sendMessage(message: ChatMessage)
    fun observeMessages(onMessageReceived: (ChatMessage) -> Unit)
}
