package com.nexus.android.domain.orchestrator

import com.nexus.android.domain.model.AssistantMode
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ModelSelector @Inject constructor(
    private val healthTracker: ModelHealthTracker
) {
    fun route(mode: AssistantMode): String {
        val preferred = mode.preferredModels

        // Return first healthy model
        for (model in preferred) {
            if (healthTracker.isHealthy(model)) {
                return model
            }
        }

        // Fallback
        return "google/gemini-pro-1.5"
    }
}

@Singleton
class ModelHealthTracker @Inject constructor() {
    private val healthMap = mutableMapOf<String, ModelHealth>()

    fun isHealthy(model: String): Boolean {
        val health = healthMap[model] ?: return true
        return health.successRate >= 0.5 && health.errorCount < 5
    }

    fun reportSuccess(model: String, latency: Long) {
        val current = healthMap[model] ?: ModelHealth()
        healthMap[model] = current.copy(
            successCount = current.successCount + 1,
            totalCount = current.totalCount + 1,
            averageLatency = (current.averageLatency + latency) / 2
        )
    }

    fun reportFailure(model: String) {
        val current = healthMap[model] ?: ModelHealth()
        healthMap[model] = current.copy(
            errorCount = current.errorCount + 1,
            totalCount = current.totalCount + 1
        )
    }
}

data class ModelHealth(
    val successCount: Int = 0,
    val errorCount: Int = 0,
    val totalCount: Int = 0,
    val averageLatency: Long = 0
) {
    val successRate: Float get() = if (totalCount == 0) 1f else successCount.toFloat() / totalCount
}
