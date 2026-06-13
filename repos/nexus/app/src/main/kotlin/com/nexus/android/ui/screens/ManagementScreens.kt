package com.nexus.android.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.nexus.android.ui.viewmodel.MemoryViewModel
import com.nexus.android.ui.viewmodel.UsageViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MemoryScreen(
    viewModel: MemoryViewModel = hiltViewModel()
) {
    val memories by viewModel.memories.collectAsState()

    Scaffold(
        topBar = { TopAppBar(title = { Text("Memory") }) }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding)
        ) {
            items(memories) { memory ->
                ListItem(
                    headlineContent = { Text(memory.content) },
                    supportingContent = { Text("Importance: ${memory.importance}") },
                    trailingContent = {
                        IconButton(onClick = { viewModel.deleteMemory(memory.id) }) {
                            Icon(Icons.Default.Delete, "Delete")
                        }
                    }
                )
                HorizontalDivider()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UsageScreen(
    viewModel: UsageViewModel = hiltViewModel()
) {
    val usageStats by viewModel.usageStats.collectAsState()

    Scaffold(
        topBar = { TopAppBar(title = { Text("Usage Analytics") }) }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding)
        ) {
            items(usageStats) { stat ->
                ListItem(
                    headlineContent = { Text(stat.modelName) },
                    supportingContent = { Text("${stat.tokensUsed} tokens used") },
                    trailingContent = { Text("${stat.latency}ms") }
                )
                HorizontalDivider()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TemplatesScreen() {
    Scaffold(
        topBar = { TopAppBar(title = { Text("Prompt Templates") }) }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
            Text("Manage your custom prompt templates here.")
        }
    }
}
