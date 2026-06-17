package com.omnichat.android.data.repository

import com.omnichat.android.data.ChatProvider
import com.omnichat.android.domain.model.ChatItem
import com.omnichat.android.domain.model.Platform

class SmsChatProvider(private val smsProvider: SmsProvider) : ChatProvider {
    override val platform: Platform = Platform.SMS

    override suspend fun getAllChats(): List<ChatItem> {
        return smsProvider.fetchSmsMessages().map { message ->
            ChatItem(
                id = try { message.id.toInt() } catch (e: Exception) { message.id.hashCode() },
                senderName = message.senderName,
                lastMessage = message.content,
                timestamp = message.timestamp,
                platform = Platform.SMS,
                unreadCount = 0 // SMS API doesn't easily give unread count per thread without more queries
            )
        }.distinctBy { it.senderName } // Simplistic grouping by sender for now
    }

    override suspend fun sendMessage(chatId: Int, text: String): Boolean {
        // In a real app we'd need to map chatId back to a phone number
        // For MVP we assume we have it or use a stub
        return try {
            // Stub phone number for demonstration
            smsProvider.sendSms("5550199", text)
            true
        } catch (e: Exception) {
            false
        }
    }
}
