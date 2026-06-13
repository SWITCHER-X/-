package com.nexus.android.domain.orchestrator

import com.nexus.android.domain.model.AssistantMode
import javax.inject.Inject

class TaskClassifier @Inject constructor() {
    fun classify(text: String): AssistantMode {
        val lowerText = text.lowercase()

        return when {
            containsAny(lowerText, listOf("research", "search", "find", "who is", "what is", "calculate")) -> AssistantMode.RESEARCH
            containsAny(lowerText, listOf("reason", "step by step", "complex", "solve", "math")) -> AssistantMode.THINK
            containsAny(lowerText, listOf("write", "create", "generate", "story", "poem", "code")) -> AssistantMode.CREATE
            else -> AssistantMode.CHAT
        }
    }

    private fun containsAny(text: String, keywords: List<String>): Boolean {
        return keywords.any { text.contains(it) }
    }
}
