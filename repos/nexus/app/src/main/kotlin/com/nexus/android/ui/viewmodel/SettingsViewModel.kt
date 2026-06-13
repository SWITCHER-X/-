package com.nexus.android.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.nexus.android.data.secure.ApiKeyManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val apiKeyManager: ApiKeyManager
) : ViewModel() {

    private val _apiKey = MutableStateFlow(apiKeyManager.getOpenRouterKey())
    val apiKey = _apiKey.asStateFlow()

    fun saveApiKey(key: String) {
        if (key.isNotBlank()) {
            apiKeyManager.saveOpenRouterKey(key)
            _apiKey.value = key
        }
    }

    fun clearApiKey() {
        apiKeyManager.clearOpenRouterKey()
        _apiKey.value = null
    }
}
