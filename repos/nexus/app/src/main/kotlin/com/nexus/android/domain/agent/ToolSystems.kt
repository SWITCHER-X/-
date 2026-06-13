package com.nexus.android.domain.agent

import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ToolExecutor @Inject constructor(
    private val toolRegistry: ToolRegistry
) {
    suspend fun execute(toolCall: ToolCall): ToolResult {
        val tool = toolRegistry.getTool(toolCall.name)
            ?: return ToolResult(toolCall.name, "Tool not found", true)

        return try {
            tool.execute(toolCall.arguments)
        } catch (e: Exception) {
            ToolResult(toolCall.name, "Error: ${e.message}", true)
        }
    }
}

@Singleton
class ToolRegistry @Inject constructor() {
    private val tools = mutableMapOf<String, Tool>()

    fun registerTool(tool: Tool) {
        tools[tool.name] = tool
    }

    fun getTool(name: String): Tool? = tools[name]
    fun getAllTools(): List<Tool> = tools.values.toList()
}
