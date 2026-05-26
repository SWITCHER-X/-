package com.omnichat.android.data

import com.omnichat.android.domain.model.ChatItem
import com.omnichat.android.domain.model.Platform

object DummyData {
    val chats = listOf(
        ChatItem(1, "Alice", "Hey there!", System.currentTimeMillis() - 100000, Platform.WHATSAPP, 1),
        ChatItem(2, "Bob", "See you later", System.currentTimeMillis() - 500000, Platform.TELEGRAM, 0),
        ChatItem(3, "Charlie", "Check this out!", System.currentTimeMillis() - 1000000, Platform.SNAPCHAT, 2),
        ChatItem(4, "David", "Got the SMS", System.currentTimeMillis() - 2000000, Platform.SMS, 0)
    )
}
