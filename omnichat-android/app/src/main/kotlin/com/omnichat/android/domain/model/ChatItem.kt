package com.omnichat.android.domain.model

data class ChatItem(
    val id: Int,
    val senderName: String,
    val lastMessage: String,
    val timestamp: Long,
    val platform: Platform,
    val unreadCount: Int = 0
)
