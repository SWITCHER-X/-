package com.nexus.android.domain.agent

data class ToolCall(
    val name: String,
    val arguments: Map<String, Any>
)

data class ToolResult(
    val toolName: String,
    val result: String,
    val isError: Boolean = false
)

interface Tool {
    val name: String
    val description: String
    val parameters: Map<String, Any>
    suspend fun execute(args: Map<String, Any>): ToolResult
}
