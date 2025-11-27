package com.example.legal_chatbot.data.repository

import com.example.legal_chatbot.data.api.GeminiApiService
import com.example.legal_chatbot.di.ChatRepository
import javax.inject.Inject

class ChatRepositoryImpl @Inject constructor(
    private val apiService: GeminiApiService
) : ChatRepository {
    override suspend fun sendMessage(userMessage: String): String {
        val prompt = """
            You are a legal assistant for Indian law. 
            Provide clear, concise answers in simple language.
            If the question is not related to Indian law, politely decline to answer.
            
            Question: $userMessage
            Answer:
        """.trimIndent()
        
        return apiService.getLegalResponse(prompt)
    }
}
