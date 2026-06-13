package com.nexus.android.domain.agent

import com.nexus.android.data.remote.OpenRouterApi
import com.nexus.android.data.remote.ChatCompletionRequest
import com.nexus.android.data.remote.ChatMessage
import com.nexus.android.data.secure.ApiKeyManager
import com.google.gson.Gson
import kotlinx.coroutines.flow.first
import javax.inject.Inject

class AgentOrchestrator @Inject constructor(
    private val toolExecutor: ToolExecutor,
    private val openRouterApi: OpenRouterApi,
    private val apiKeyManager: ApiKeyManager
) {
    private val gson = Gson()

    suspend fun runLoop(
        initialPrompt: String,
        model: String,
        maxTurns: Int = 5,
        onUpdate: (String) -> Unit
    ): String {
        val messages = mutableListOf(ChatMessage("user", initialPrompt))
        val apiKey = apiKeyManager.getOpenRouterKey() ?: return "API Key missing"

        var turns = 0
        while (turns < maxTurns) {
            val response = openRouterApi.getChatCompletionsStream(
                "Bearer $apiKey",
                ChatCompletionRequest(model = model, messages = messages, stream = false)
            ).execute().body()?.string() ?: break

            // Extract content and check for tool calls in the response
            val content = extractContent(response)
            messages.add(ChatMessage("assistant", content))

            val toolCall = parseToolCall(content)
            if (toolCall != null) {
                onUpdate("Executing ${toolCall.name}...")
                val result = toolExecutor.execute(toolCall)
                messages.add(ChatMessage("tool", result.result, name = toolCall.name))
                onUpdate("Tool ${toolCall.name} finished.")
            } else {
                return content
            }
            turns++
        }
        return messages.last().content
    }

    private fun extractContent(json: String): String {
        // Simplified content extraction from non-streaming JSON response
        return try {
            val obj = gson.fromJson(json, com.google.gson.JsonObject::class.java)
            obj.getAsJsonArray("choices")[0].asJsonObject.getAsJsonObject("message").get("content").asString
        } catch (e: Exception) {
            ""
        }
    }

    private fun parseToolCall(text: String): ToolCall? {
        // Look for [TOOL: name, args: {json}] pattern
        val regex = Regex("\\[TOOL:\\s*(\\w+),\\s*args:\\s*(\\{.*?\\})\\]")
        val match = regex.find(text) ?: return null
        val name = match.groupValues[1]
        val argsJson = match.groupValues[2]
        val args = gson.fromJson(argsJson, Map::class.java) as Map<String, Any>
        return ToolCall(name, args)
    }
}
