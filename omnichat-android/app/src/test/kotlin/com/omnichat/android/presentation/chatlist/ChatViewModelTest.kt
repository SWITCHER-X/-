package com.omnichat.android.presentation.chatlist

import com.omnichat.android.data.ChatProvider
import com.omnichat.android.data.repository.UnifiedRepository
import com.omnichat.android.domain.model.ChatItem
import com.omnichat.android.domain.model.Platform
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class ChatViewModelTest {

    private val testDispatcher = StandardTestDispatcher()

    private class StubProvider(
        override val platform: Platform,
        private val chats: List<ChatItem>
    ) : ChatProvider {
        override suspend fun getAllChats() = chats
        override suspend fun sendMessage(chatId: Int, text: String) = true
    }

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `initial state should have empty chats and no filter`() {
        val repository = UnifiedRepository(emptyList())
        val viewModel = ChatViewModel(repository)

        assertEquals(emptyList<ChatItem>(), viewModel.state.value.chats)
        assertEquals(null, viewModel.state.value.selectedPlatform)
    }

    @Test
    fun `FilterByPlatform intent should update state platform`() {
        val repository = UnifiedRepository(emptyList())
        val viewModel = ChatViewModel(repository)

        viewModel.processIntent(ChatIntent.FilterByPlatform(Platform.WHATSAPP))
        testDispatcher.scheduler.runCurrent()

        assertEquals(Platform.WHATSAPP, viewModel.state.value.selectedPlatform)
    }
}
