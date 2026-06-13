package com.nexus.android.data.repository

import com.nexus.android.data.local.dao.MemoryDao
import com.nexus.android.data.local.entity.MemoryEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MemoryRepository @Inject constructor(
    private val memoryDao: MemoryDao
) {
    fun getAllMemories(): Flow<List<MemoryEntity>> = memoryDao.getAllMemories()

    suspend fun addMemory(content: String, importance: Int = 1) {
        val id = java.util.UUID.randomUUID().toString()
        val memory = MemoryEntity(
            id = id,
            content = content,
            importance = importance,
            timestamp = System.currentTimeMillis()
        )
        memoryDao.insertMemory(memory)
    }

    suspend fun deleteMemory(id: String) {
        memoryDao.deleteMemory(id)
    }
}

class MemoryScorer @Inject constructor() {
    fun score(memory: MemoryEntity): Float {
        val recency = System.currentTimeMillis() - memory.timestamp
        val importance = memory.importance.toFloat()
        val frequency = memory.frequency.toFloat()

        // Simplified scoring algorithm
        return (importance * 0.5f) + (frequency * 0.3f) - (recency / 1000000000f)
    }
}
