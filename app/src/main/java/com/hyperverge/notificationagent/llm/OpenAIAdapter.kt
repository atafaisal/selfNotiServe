package com.hyperverge.notificationagent.llm

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONObject

class OpenAIAdapter(private val apiKey: String) : LLMProvider {
    private val client = OkHttpClient()

    override suspend fun generateSuggestions(text: String, context: Map<String, String>?): List<String> {
        return withContext(Dispatchers.IO) {
            // Simple example using OpenAI completions endpoint (prompt crafting omitted)
            val prompt = "Suggest 3 short reply options for this notification:\n\n" + text
            val json = JSONObject()
            json.put("model", "gpt-3.5-turbo")
            json.put("messages", org.json.JSONArray().put(JSONObject().put("role","user").put("content", prompt)))
            val body = json.toString().toRequestBody("application/json".toMediaType())
            val req = Request.Builder()
                .url("https://api.openai.com/v1/chat/completions")
                .post(body)
                .addHeader("Authorization", "Bearer $apiKey")
                .build()
            val resp = client.newCall(req).execute()
            if (!resp.isSuccessful) return@withContext emptyList<String>()
            val respJson = JSONObject(resp.body?.string() ?: "{}")
            val content = respJson.optJSONArray("choices")?.getJSONObject(0)?.optJSONObject("message")?.optString("content") ?: ""
            return@withContext content.split("\n").filter { it.isNotBlank() }.take(3)
        }
    }
}
