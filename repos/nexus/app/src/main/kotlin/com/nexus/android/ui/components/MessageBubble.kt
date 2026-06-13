package com.nexus.android.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.nexus.android.data.local.entity.MessageEntity
import com.nexus.android.ui.theme.AccentColor
import com.nexus.android.ui.theme.SurfaceColor
import com.nexus.android.ui.theme.SubtextColor

@Composable
fun MessageBubble(
    message: MessageEntity,
    modifier: Modifier = Modifier
) {
    val isUser = message.role == "user"

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalAlignment = if (isUser) Alignment.End else Alignment.Start
    ) {
        Box(
            modifier = Modifier
                .clip(
                    RoundedCornerShape(
                        topStart = 16.dp,
                        topEnd = 16.dp,
                        bottomStart = if (isUser) 16.dp else 0.dp,
                        bottomEnd = if (isUser) 0.dp else 16.dp
                    )
                )
                .background(if (isUser) AccentColor else SurfaceColor)
                .padding(12.dp)
        ) {
            Text(
                text = message.content,
                modifier = Modifier.widthIn(max = 280.dp)
            )
        }

        if (message.modelName != null) {
            Text(
                text = message.modelName,
                style = MaterialTheme.typography.labelSmall,
                color = SubtextColor,
                modifier = Modifier.padding(top = 2.dp, start = 4.dp, end = 4.dp)
            )
        }
    }
}
