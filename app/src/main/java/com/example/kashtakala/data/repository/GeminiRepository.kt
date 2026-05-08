package com.example.kashtakala.data.repository

import com.google.ai.client.generativeai.GenerativeModel
import com.google.ai.client.generativeai.type.content
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class GeminiRepository @Inject constructor(
    private val geminiModel: GenerativeModel
) {
    private var chatSession = geminiModel.startChat(
        history = listOf(
            content("user") { text("You are Kala, an expert carpentry assistant for Indian craftsmen. You help with wood selection, dimensions, cost, and tips. Keep answers short (under 60 words), practical, and friendly. Respond in the user's language (English or Kannada).") },
            content("model") { text("Namaste! I am Kala, your carpentry assistant. I understand my role and I'm ready to help you with any wood-related queries in English or Kannada. How can I assist you today?") }
        )
    )

    suspend fun sendMessage(message: String): String {
        return try {
            val response = chatSession.sendMessage(message)
            response.text ?: "I heard you, but I couldn't form a response. Could you try rephrasing?"
        } catch (e: Exception) {
            val errorMsg = e.localizedMessage ?: ""
            when {
                errorMsg.contains("404") || errorMsg.contains("not found") -> 
                    "I'm having trouble finding the right AI model. Please check if your Gemini API key is valid and has access to the Gemini AI model."
                errorMsg.contains("403") || errorMsg.contains("Permission") ->
                    "It looks like I don't have permission to talk right now. Please verify your API key settings."
                else -> "I'm having a bit of a connection hiccup. Could you try again in a moment?"
            }
        }
    }

    fun clearHistory() {
        chatSession = geminiModel.startChat(
            history = listOf(
                content("user") { text("You are Kala, an expert carpentry assistant for Indian craftsmen. You help with wood selection, dimensions, cost, and tips. Keep answers short (under 60 words), practical, and friendly. Respond in the user's language (English or Kannada).") },
                content("model") { text("Namaste! I am Kala, your carpentry assistant. How can I help you today?") }
            )
        )
    }
}
