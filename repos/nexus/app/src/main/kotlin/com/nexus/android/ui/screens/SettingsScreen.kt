package com.nexus.android.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.nexus.android.ui.viewmodel.SettingsViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    viewModel: SettingsViewModel = hiltViewModel()
) {
    var apiKey by remember { mutableStateOf("") }
    val savedKey by viewModel.apiKey.collectAsState()

    Scaffold(
        topBar = { TopAppBar(title = { Text("Settings") }) }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            Text(
                "OpenRouter API Key",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            OutlinedTextField(
                value = apiKey,
                onValueChange = { apiKey = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text(if (savedKey != null) "••••••••••••••••" else "Enter API Key") },
                visualTransformation = PasswordVisualTransformation(),
                label = { Text("API Key") }
            )

            Button(
                onClick = { viewModel.saveApiKey(apiKey) },
                modifier = Modifier.padding(top = 16.dp).fillMaxWidth()
            ) {
                Text("Save Key")
            }

            if (savedKey != null) {
                TextButton(
                    onClick = { viewModel.clearApiKey() },
                    modifier = Modifier.padding(top = 8.dp).fillMaxWidth(),
                    colors = ButtonDefaults.textButtonColors(contentColor = MaterialTheme.colorScheme.error)
                ) {
                    Text("Delete Saved Key")
                }
            }
        }
    }
}
