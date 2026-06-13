package com.nexus.android.core

import timber.log.Timber

object NexusLogger {
    fun d(message: String, vararg args: Any?) {
        Timber.d(message, *args)
    }

    fun e(t: Throwable?, message: String, vararg args: Any?) {
        Timber.e(t, message, *args)
    }

    fun i(message: String, vararg args: Any?) {
        Timber.i(message, *args)
    }

    fun w(message: String, vararg args: Any?) {
        Timber.w(message, *args)
    }
}

sealed class NexusException(message: String, cause: Throwable? = null) : Exception(message, cause) {
    class NetworkException(message: String, cause: Throwable? = null) : NexusException(message, cause)
    class ApiException(val code: Int, message: String) : NexusException("API Error $code: $message")
    class ModelUnavailableException(modelName: String) : NexusException("Model $modelName is currently unavailable")
    class SecurityException(message: String) : NexusException(message)
}
