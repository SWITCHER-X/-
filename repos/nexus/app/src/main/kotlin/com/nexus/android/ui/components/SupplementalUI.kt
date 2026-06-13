package com.nexus.android.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.nexus.android.ui.theme.SurfaceColor
import com.nexus.android.ui.theme.SubtextColor
import coil.compose.AsyncImage

@Composable
fun MessageActions(
    onCopy: () -> Unit,
    onShare: () -> Unit,
    onDelete: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.padding(horizontal = 4.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        IconButton(onClick = onCopy, modifier = Modifier.size(24.dp)) {
            Icon(Icons.Default.ContentCopy, contentDescription = "Copy", tint = SubtextColor, modifier = Modifier.size(16.dp))
        }
        IconButton(onClick = onShare, modifier = Modifier.size(24.dp)) {
            Icon(Icons.Default.Share, contentDescription = "Share", tint = SubtextColor, modifier = Modifier.size(16.dp))
        }
        IconButton(onClick = onDelete, modifier = Modifier.size(24.dp)) {
            Icon(Icons.Default.Delete, contentDescription = "Delete", tint = SubtextColor, modifier = Modifier.size(16.dp))
        }
    }
}

@Composable
fun UsageBadge(
    tokens: Int,
    latency: Long,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(8.dp))
            .background(SurfaceColor)
            .padding(horizontal = 8.dp, vertical = 4.dp)
    ) {
        Text(
            text = "$tokens tokens • ${latency}ms",
            style = MaterialTheme.typography.labelSmall,
            color = SubtextColor
        )
    }
}

@Composable
fun ImagePreview(
    uri: String,
    onRemove: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(modifier = modifier.size(60.dp)) {
        AsyncImage(
            model = uri,
            contentDescription = "Preview",
            modifier = Modifier
                .fillMaxSize()
                .clip(RoundedCornerShape(8.dp))
        )
        IconButton(
            onClick = onRemove,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .size(20.dp)
                .background(MaterialTheme.colorScheme.error, RoundedCornerShape(10.dp))
        ) {
            Icon(Icons.Default.Delete, contentDescription = "Remove", tint = androidx.compose.ui.graphics.Color.White, modifier = Modifier.size(12.dp))
        }
    }
}
