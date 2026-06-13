package com.nexus.android.data.remote

import okhttp3.ResponseBody
import retrofit2.Call
import retrofit2.http.*

interface OpenRouterApi {
    @POST("api/v1/chat/completions")
    @Streaming
    fun getChatCompletionsStream(
        @Header("Authorization") apiKey: String,
        @Body request: ChatCompletionRequest
    ): Call<ResponseBody>
}

interface OllamaApi {
    @POST("api/chat")
    @Streaming
    fun getChatStream(
        @Body request: OllamaChatRequest
    ): Call<ResponseBody>
}

data class ChatCompletionRequest(
    val model: String,
    val messages: List<ChatMessage>,
    val stream: Boolean = true,
    val temperature: Float? = null,
    val max_tokens: Int? = null
)

data class ChatMessage(
    val role: String,
    val content: String,
    val name: String? = null
)

data class OllamaChatRequest(
    val model: String,
    val messages: List<ChatMessage>,
    val stream: Boolean = true
)
