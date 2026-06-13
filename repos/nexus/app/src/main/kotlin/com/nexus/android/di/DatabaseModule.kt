package com.nexus.android.di

import android.content.Context
import androidx.room.Room
import com.nexus.android.data.local.NexusDatabase
import com.nexus.android.data.local.dao.*
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): NexusDatabase {
        return Room.databaseBuilder(
            context,
            NexusDatabase::class.java,
            "nexus_database"
        ).fallbackToDestructiveMigration().build()
    }

    @Provides
    fun provideConversationDao(db: NexusDatabase): ConversationDao = db.conversationDao()

    @Provides
    fun provideMessageDao(db: NexusDatabase): MessageDao = db.messageDao()

    @Provides
    fun provideMemoryDao(db: NexusDatabase): MemoryDao = db.memoryDao()

    @Provides
    fun provideUsageDao(db: NexusDatabase): UsageDao = db.usageDao()

    @Provides
    fun provideSearchDao(db: NexusDatabase): ConversationSearchDao = db.searchDao()
}
