package com.omnichat.android.data.remote

import com.omnichat.android.domain.model.ChatMessage

interface SnapchatClient {
    suspend fun fetchStories()
    suspend fun sendSnap(message: ChatMessage)
}
