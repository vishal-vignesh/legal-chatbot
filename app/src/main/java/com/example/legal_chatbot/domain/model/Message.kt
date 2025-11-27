package com.example.legal_chatbot.domain.model

sealed interface Message {
    val id: String
    val content: String
    val timestamp: Long

    data class UserMessage(
        override val id: String,
        override val content: String,
        override val timestamp: Long = System.currentTimeMillis()
    ) : Message

    data class BotMessage(
        override val id: String,
        override val content: String,
        override val timestamp: Long = System.currentTimeMillis(),
        val isError: Boolean = false
    ) : Message
}
