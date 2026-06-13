package com.nexus.android.data.vector

import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class EmbeddingEngine @Inject constructor() {
    suspend fun getEmbedding(text: String): FloatArray {
        // Mock embedding generation
        return FloatArray(384) { 0.1f }
    }
}

@Singleton
class VectorStore @Inject constructor() {
    private val vectors = mutableListOf<VectorEntry>()

    fun addVector(id: String, embedding: FloatArray, content: String) {
        vectors.add(VectorEntry(id, embedding, content))
    }

    fun search(queryEmbedding: FloatArray, limit: Int = 5): List<VectorEntry> {
        return vectors.sortedByDescending { cosineSimilarity(it.embedding, queryEmbedding) }
            .take(limit)
    }

    private fun cosineSimilarity(v1: FloatArray, v2: FloatArray): Float {
        var dotProduct = 0.0f
        var normA = 0.0f
        var normB = 0.0f
        for (i in v1.indices) {
            dotProduct += v1[i] * v2[i]
            normA += v1[i] * v1[i]
            normB += v2[i] * v2[i]
        }
        return (dotProduct / (Math.sqrt(normA.toDouble()) * Math.sqrt(normB.toDouble()))).toFloat()
    }
}

data class VectorEntry(
    val id: String,
    val embedding: FloatArray,
    val content: String
)
