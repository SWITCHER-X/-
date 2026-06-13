package com.nexus.android.domain.orchestrator

import com.nexus.android.data.local.dao.ConversationDao
import com.nexus.android.data.local.dao.MessageDao
import com.nexus.android.data.local.entity.ConversationEntity
import com.nexus.android.data.local.entity.MessageEntity
import com.nexus.android.data.remote.OpenRouterApi
import com.nexus.android.data.remote.ChatCompletionRequest
import com.nexus.android.data.remote.stream.SseEventParser
import com.nexus.android.data.remote.stream.StreamEvent
import com.nexus.android.data.secure.ApiKeyManager
import com.nexus.android.domain.model.AssistantMode
import kotlinx.coroutines.flow.*
import java.util.*
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

@Singleton
class NexusBrain @Inject constructor(
    private val conversationDao: ConversationDao,
    private val messageDao: MessageDao,
    private val modelRouter: ModelSelector,
    private val contextAssembler: ContextAssembler,
    private val openRouterApi: OpenRouterApi,
    private val apiKeyManager: ApiKeyManager,
    private val sseEventParser: SseEventParser
) {
    private val _currentConversationId = MutableStateFlow<String?>(null)
    val currentConversationId = _currentConversationId.asStateFlow()

    private val _streamingMessage = MutableStateFlow<MessageEntity?>(null)
    val streamingMessage = _streamingMessage.asStateFlow()

    suspend fun startNewConversation(mode: AssistantMode): String {
        val id = UUID.randomUUID().toString()
        val conversation = ConversationEntity(
            id = id,
            title = "New Conversation",
            createdAt = System.currentTimeMillis(),
            updatedAt = System.currentTimeMillis(),
            mode = mode.id
        )
        conversationDao.insertConversation(conversation)
        _currentConversationId.value = id
        return id
    }

    suspend fun sendMessage(content: String, conversationId: String) {
        val userMessage = MessageEntity(
            conversationId = conversationId,
            role = "user",
            content = content,
            timestamp = System.currentTimeMillis()
        )
        messageDao.insertMessage(userMessage)
        conversationDao.updateTimestamp(conversationId, System.currentTimeMillis())

        val conversations = conversationDao.getAllConversations().first()
        val conversation = conversations.find { it.id == conversationId }
        val mode = AssistantMode.fromId(conversation?.mode ?: "chat")

        val model = modelRouter.route(mode)
        val messages = contextAssembler.assemble(conversationId, mode)
        val apiKey = apiKeyManager.getOpenRouterKey() ?: return

        try {
            val response = withContext(Dispatchers.IO) {
                openRouterApi.getChatCompletionsStream(
                    "Bearer $apiKey",
                    ChatCompletionRequest(model = model, messages = messages)
                ).execute()
            }

            val responseBody = response.body()
            if (responseBody != null) {
                var fullResponse = ""

                sseEventParser.parseOpenRouterStream(responseBody)
                    .onEach { event: StreamEvent ->
                        when (event) {
                            is StreamEvent.Content -> {
                                fullResponse += event.text
                                _streamingMessage.value = MessageEntity(
                                    conversationId = conversationId,
                                    role = "assistant",
                                    content = fullResponse,
                                    timestamp = System.currentTimeMillis(),
                                    modelName = model
                                )
                            }
                            is StreamEvent.Done -> {
                                val assistantMessage = MessageEntity(
                                    conversationId = conversationId,
                                    role = "assistant",
                                    content = fullResponse,
                                    timestamp = System.currentTimeMillis(),
                                    modelName = model
                                )
                                messageDao.insertMessage(assistantMessage)
                                _streamingMessage.value = null
                            }
                            is StreamEvent.Error -> {
                                _streamingMessage.value = null
                            }
                        }
                    }.collect()
            }
        } catch (e: Exception) {
            _streamingMessage.value = null
        }
    }
}
