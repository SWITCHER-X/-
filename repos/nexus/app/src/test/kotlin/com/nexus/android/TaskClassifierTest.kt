package com.nexus.android

import com.nexus.android.domain.orchestrator.TaskClassifier
import com.nexus.android.domain.model.AssistantMode
import org.junit.Assert.assertEquals
import org.junit.Test

class TaskClassifierTest {
    private val classifier = TaskClassifier()

    @Test
    fun testClassification() {
        assertEquals(AssistantMode.RESEARCH, classifier.classify("research the latest AI trends"))
        assertEquals(AssistantMode.THINK, classifier.classify("reason about this complex math problem"))
        assertEquals(AssistantMode.CREATE, classifier.classify("write a story about a robot"))
        assertEquals(AssistantMode.CHAT, classifier.classify("hello there"))
    }
}
