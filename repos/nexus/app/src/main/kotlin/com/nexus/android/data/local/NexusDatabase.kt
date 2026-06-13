package com.nexus.android.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.nexus.android.data.local.dao.*
import com.nexus.android.data.local.entity.*

@Database(
    entities = [
        ConversationEntity::class,
        MessageEntity::class,
        MemoryEntity::class,
        UsageEntity::class,
        PromptTemplateEntity::class,
        MessageFtsEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class NexusDatabase : RoomDatabase() {
    abstract fun conversationDao(): ConversationDao
    abstract fun messageDao(): MessageDao
    abstract fun memoryDao(): MemoryDao
    abstract fun usageDao(): UsageDao
    abstract fun searchDao(): ConversationSearchDao
}
