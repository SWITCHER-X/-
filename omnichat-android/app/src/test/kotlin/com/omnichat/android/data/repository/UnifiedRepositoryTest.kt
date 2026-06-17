package com.omnichat.android.data.repository

import com.omnichat.android.data.ChatProvider
import com.omnichat.android.domain.model.ChatItem
import com.omnichat.android.domain.model.Platform
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Test

class UnifiedRepositoryTest {

    private class StubProvider(
        override val platform: Platform,
        private val chats: List<ChatItem>
    ) : ChatProvider {
        override suspend fun getAllChats() = chats
        override suspend fun sendMessage(chatId: Int, text: String) = true
    }

    @Test
    fun `allChats should merge chats from all platforms and sort by timestamp`() = runBlocking {
        val now = System.currentTimeMillis()
        val provider1 = StubProvider(Platform.SMS, listOf(ChatItem(1, "SmsUser", "Msg1", now - 1000, Platform.SMS)))
        val provider2 = StubProvider(Platform.WHATSAPP, listOf(ChatItem(2, "WaUser", "Msg2", now, Platform.WHATSAPP)))

        val repository = UnifiedRepository(listOf(provider1, provider2))
        val result = repository.allChats.first()

        assertEquals(2, result.size)
        assertEquals("WaUser", result[0].senderName)
        assertEquals("SmsUser", result[1].senderName)
    }

    @Test
    fun `allChats should deduplicate by platform and chat ID`() = runBlocking {
        val now = System.currentTimeMillis()
        // Same platform and ID should be deduplicated
        val provider1 = StubProvider(Platform.SMS, listOf(ChatItem(1, "User", "Msg1", now, Platform.SMS)))
        val provider2 = StubProvider(Platform.SMS, listOf(ChatItem(1, "User", "Msg1", now, Platform.SMS)))

        val repository = UnifiedRepository(listOf(provider1, provider2))
        val result = repository.allChats.first()

        assertEquals(1, result.size)
    }

    @Test
    fun `allChats should NOT deduplicate different platforms with same ID`() = runBlocking {
        val now = System.currentTimeMillis()
        // Different platforms but same ID should NOT be deduplicated
        val provider1 = StubProvider(Platform.SMS, listOf(ChatItem(1, "SmsUser", "Msg1", now, Platform.SMS)))
        val provider2 = StubProvider(Platform.WHATSAPP, listOf(ChatItem(1, "WaUser", "Msg2", now, Platform.WHATSAPP)))

        val repository = UnifiedRepository(listOf(provider1, provider2))
        val result = repository.allChats.first()

        assertEquals(2, result.size)
    }

    @Test
    fun `filteredChats should return only chats for the selected platform`() = runBlocking {
        val provider1 = StubProvider(Platform.SMS, listOf(ChatItem(1, "SmsUser", "Msg1", 100, Platform.SMS)))
        val provider2 = StubProvider(Platform.WHATSAPP, listOf(ChatItem(2, "WaUser", "Msg2", 200, Platform.WHATSAPP)))

        val repository = UnifiedRepository(listOf(provider1, provider2))

        repository.setFilter(Platform.SMS)
        val result = repository.filteredChats.first()

        assertEquals(1, result.size)
        assertEquals(Platform.SMS, result[0].platform)
    }
}
