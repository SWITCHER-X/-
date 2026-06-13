package com.nexus.android.domain.model

data class AssistantMode(
    val id: String,
    val label: String,
    val description: String,
    val icon: String,
    val systemPrompt: String,
    val preferredModels: List<String>
) {
    companion object {
        val CHAT = AssistantMode(
            "chat", "Chat", "Everyday conversation", "chat_bubble",
            "You are Nexus, a helpful AI assistant. Be concise and accurate.",
            listOf("google/gemini-pro-1.5", "anthropic/claude-3-sonnet")
        )
        val THINK = AssistantMode(
            "think", "Think", "Deep reasoning and logic", "psychology",
            "You are a deep thinking assistant. Break down problems step-by-step.",
            listOf("anthropic/claude-3-opus", "openai/gpt-4-turbo")
        )
        val RESEARCH = AssistantMode(
            "research", "Research", "Search and synthesize", "search",
            "You are a research assistant. Provide citations and comprehensive summaries.",
            listOf("perplexity/sonar-reasoning", "anthropic/claude-3.5-sonnet")
        )
        val CREATE = AssistantMode(
            "create", "Create", "Creative writing and generation", "edit",
            "You are a creative assistant. Focus on storytelling and content generation.",
            listOf("anthropic/claude-3-opus", "openai/gpt-4o")
        )

        fun getAll() = listOf(CHAT, THINK, RESEARCH, CREATE)
        fun fromId(id: String) = getAll().find { it.id == id } ?: CHAT
    }
}
