package com.omnichat.android.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.omnichat.android.data.local.dao.MessageDao
import com.omnichat.android.data.local.entity.MessageEntity

@Database(entities = [MessageEntity::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun messageDao(): MessageDao
}
