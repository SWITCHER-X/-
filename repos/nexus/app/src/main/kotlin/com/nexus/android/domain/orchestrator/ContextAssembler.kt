package com.nexus.android.domain.orchestrator

import com.nexus.android.data.local.dao.MemoryDao
import com.nexus.android.data.local.dao.MessageDao
import com.nexus.android.data.remote.ChatMessage
import com.nexus.android.domain.model.AssistantMode
import kotlinx.coroutines.flow.first
import javax.inject.Inject

class ContextAssembler @Inject constructor(
    private val messageDao: MessageDao,
    private val memoryDao: MemoryDao
) {
    suspend fun assemble(conversationId: String, mode: AssistantMode): List<ChatMessage> {
        val messages = mutableListOf<ChatMessage>()

        // 1. Add System Prompt
        messages.add(ChatMessage("system", mode.systemPrompt))

        // 2. Add relevant memories (Simplified for now)
        val memories = memoryDao.getAllMemories().first()
        if (memories.isNotEmpty()) {
            val memoryContext = "Relevant information from memory:\n" +
                memories.take(5).joinToString("\n") { "- ${it.content}" }
            messages.add(ChatMessage("system", memoryContext))
        }

        // 3. Add conversation history
        val history = messageDao.getMessagesForConversation(conversationId).first()
        messages.addAll(history.map { ChatMessage(it.role, it.content) })

        return messages
    }
}
