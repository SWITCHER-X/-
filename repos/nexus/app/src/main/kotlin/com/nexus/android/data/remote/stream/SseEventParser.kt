package com.nexus.android.data.remote.stream

import com.google.gson.Gson
import com.google.gson.JsonObject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import okhttp3.ResponseBody
import javax.inject.Inject
import javax.inject.Singleton

sealed class StreamEvent {
    data class Content(val text: String) : StreamEvent()
    data object Done : StreamEvent()
    data class Error(val message: String) : StreamEvent()
}

@Singleton
class SseEventParser @Inject constructor() {
    private val gson = Gson()

    fun parseOpenRouterStream(responseBody: ResponseBody): Flow<StreamEvent> = flow {
        try {
            val reader = responseBody.byteStream().bufferedReader()
            reader.useLines { lines ->
                lines.forEach { line ->
                    if (line.isBlank()) return@forEach
                    if (line.startsWith("data: ")) {
                        val data = line.substring(6).trim()
                        if (data == "[DONE]") {
                            emit(StreamEvent.Done)
                            return@forEach
                        }

                        try {
                            val jsonObject = gson.fromJson(data, JsonObject::class.java)
                            val choices = jsonObject.getAsJsonArray("choices")
                            if (choices != null && choices.size() > 0) {
                                val delta = choices[0].asJsonObject.getAsJsonObject("delta")
                                if (delta != null && delta.has("content")) {
                                    val content = delta.get("content").asString
                                    emit(StreamEvent.Content(content))
                                }
                            }
                        } catch (e: Exception) {
                            // Skip malformed chunks in production
                        }
                    }
                }
            }
        } catch (e: Exception) {
            emit(StreamEvent.Error(e.message ?: "Unknown stream error"))
        }
    }
}
