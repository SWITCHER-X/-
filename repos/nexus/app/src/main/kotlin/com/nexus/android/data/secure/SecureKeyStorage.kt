package com.nexus.android.data.secure

import android.content.Context
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SecureKeyStorage @Inject constructor(
    @ApplicationContext context: Context
) {
    private val masterKey = MasterKey.Builder(context)
        .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
        .build()

    private val sharedPreferences = EncryptedSharedPreferences.create(
        context,
        "nexus_secure_prefs",
        masterKey,
        EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
        EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
    )

    fun saveKey(key: String, value: String) {
        sharedPreferences.edit().putString(key, value).apply()
    }

    fun getKey(key: String): String? {
        return sharedPreferences.getString(key, null)
    }

    fun removeKey(key: String) {
        sharedPreferences.edit().remove(key).apply()
    }
}

@Singleton
class ApiKeyManager @Inject constructor(
    private val secureKeyStorage: SecureKeyStorage
) {
    companion object {
        private const val OPENROUTER_API_KEY = "openrouter_api_key"
    }

    fun saveOpenRouterKey(key: String) {
        secureKeyStorage.saveKey(OPENROUTER_API_KEY, key)
    }

    fun getOpenRouterKey(): String? {
        return secureKeyStorage.getKey(OPENROUTER_API_KEY)
    }

    fun clearOpenRouterKey() {
        secureKeyStorage.removeKey(OPENROUTER_API_KEY)
    }

    fun hasOpenRouterKey(): Boolean {
        return !getOpenRouterKey().isNullOrBlank()
    }
}
