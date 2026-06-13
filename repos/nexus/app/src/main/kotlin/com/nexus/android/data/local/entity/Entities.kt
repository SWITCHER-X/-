package com.nexus.android.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.Index
import androidx.room.Fts4

@Entity(tableName = "conversations")
data class ConversationEntity(
    @PrimaryKey val id: String,
    val title: String,
    val createdAt: Long,
    val updatedAt: Long,
    val mode: String
)

@Entity(
    tableName = "messages",
    indices = [Index(value = ["conversationId"])]
)
data class MessageEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val conversationId: String,
    val role: String, // "user", "assistant", "system", "tool"
    val content: String,
    val timestamp: Long,
    val modelName: String? = null,
    val tokens: Int? = null,
    val attachments: String? = null // JSON array of attachment data
)

@Entity(tableName = "memories")
data class MemoryEntity(
    @PrimaryKey val id: String,
    val content: String,
    val importance: Int,
    val timestamp: Long,
    val frequency: Int = 1,
    val tags: String? = null
)

@Entity(tableName = "usage_stats")
data class UsageEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val modelName: String,
    val tokensUsed: Int,
    val timestamp: Long,
    val latency: Long
)

@Entity(tableName = "prompt_templates")
data class PromptTemplateEntity(
    @PrimaryKey val id: String,
    val name: String,
    val content: String,
    val category: String
)

@Fts4(contentEntity = MessageEntity::class)
@Entity(tableName = "messages_fts")
data class MessageFtsEntity(
    val content: String,
    val conversationId: String
)
