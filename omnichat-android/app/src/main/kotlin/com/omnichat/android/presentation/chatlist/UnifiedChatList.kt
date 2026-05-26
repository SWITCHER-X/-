package com.omnichat.android.presentation.chatlist

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.ListItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.omnichat.android.domain.model.ChatItem

@Composable
fun UnifiedChatList(
    chats: List<ChatItem>,
    modifier: Modifier = Modifier
) {
    LazyColumn(modifier = modifier) {
        items(chats) { chat ->
            ListItem(
                headlineContent = { Text(chat.senderName) },
                supportingContent = { Text(chat.lastMessage) },
                overlineContent = { Text(chat.platform.name) },
                trailingContent = { Text(if (chat.unreadCount > 0) chat.unreadCount.toString() else "") }
            )
            HorizontalDivider()
        }
    }
}
