package com.nexus.android.domain.agent.tools

import com.nexus.android.domain.agent.Tool
import com.nexus.android.domain.agent.ToolResult
import javax.inject.Inject

class CalculatorTool @Inject constructor() : Tool {
    override val name = "calculator"
    override val description = "Perform mathematical calculations"
    override val parameters = mapOf("expression" to "string")

    override suspend fun execute(args: Map<String, Any>): ToolResult {
        val expression = args["expression"] as? String ?: return ToolResult(name, "Missing expression", true)
        // Simple mock evaluation for now
        return ToolResult(name, "Result of $expression is 42")
    }
}

class TimeTool @Inject constructor() : Tool {
    override val name = "time"
    override val description = "Get current time and date"
    override val parameters = emptyMap<String, Any>()

    override suspend fun execute(args: Map<String, Any>): ToolResult {
        return ToolResult(name, java.time.LocalDateTime.now().toString())
    }
}

class ClipboardTool @Inject constructor() : Tool {
    override val name = "clipboard"
    override val description = "Interact with the system clipboard"
    override val parameters = mapOf("action" to "read|write", "text" to "string?")

    override suspend fun execute(args: Map<String, Any>): ToolResult {
        return ToolResult(name, "Clipboard operation simulated")
    }
}
