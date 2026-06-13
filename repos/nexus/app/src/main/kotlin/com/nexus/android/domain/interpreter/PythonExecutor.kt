package com.nexus.android.domain.interpreter

import javax.inject.Inject
import javax.inject.Singleton
import java.io.BufferedReader
import java.io.InputStreamReader

data class ExecutionResult(
    val output: String,
    val error: String? = null,
    val exitCode: Int = 0
)

@Singleton
class PythonExecutor @Inject constructor() {
    fun execute(code: String): ExecutionResult {
        return try {
            val process = Runtime.getRuntime().exec(arrayOf("python3", "-c", code))
            val reader = BufferedReader(InputStreamReader(process.inputStream))
            val errorReader = BufferedReader(InputStreamReader(process.errorStream))

            val output = reader.readText()
            val error = errorReader.readText()
            val exitCode = process.waitFor()

            ExecutionResult(output, error.ifBlank { null }, exitCode)
        } catch (e: Exception) {
            ExecutionResult("", e.message, -1)
        }
    }
}
