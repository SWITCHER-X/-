package com.omnichat.android.domain.model

data class ChatMessage(
    val id: String,
    val threadId: String,
    val content: String,
    val timestamp: Long,
    val platform: MessagePlatform,
    val senderName: String,
    val isFromMe: Boolean,
    val selfDestructSeconds: Int? = null
)
