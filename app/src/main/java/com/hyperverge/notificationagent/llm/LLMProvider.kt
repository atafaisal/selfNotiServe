package com.hyperverge.notificationagent.llm

interface LLMProvider {
    suspend fun generateSuggestions(text: String, context: Map<String, String>? = null): List<String>
}
