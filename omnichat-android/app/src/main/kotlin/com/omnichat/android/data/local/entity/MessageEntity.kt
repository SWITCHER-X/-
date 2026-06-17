package com.omnichat.android.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.omnichat.android.domain.model.MessagePlatform

@Entity(tableName = "messages")
data class MessageEntity(
    @PrimaryKey val id: String,
    val threadId: String,
    val content: String,
    val timestamp: Long,
    val platform: MessagePlatform,
    val senderName: String,
    val isFromMe: Boolean,
    val selfDestructSeconds: Int? = null
)
