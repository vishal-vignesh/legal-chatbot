package com.example.legal_chatbot.ui.chat

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.legal_chatbot.data.repository.ChatRepository
import com.example.legal_chatbot.domain.model.Message
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ChatViewModel @Inject constructor(
    private val repository: ChatRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(ChatUiState())
    val uiState: StateFlow<ChatUiState> = _uiState.asStateFlow()

    fun sendMessage(message: String) {
        if (message.isBlank()) return

        // Add user message
        val userMessage = Message.UserMessage(
            id = System.currentTimeMillis().toString(),
            content = message
        )
        
        _uiState.value = _uiState.value.copy(
            messages = _uiState.value.messages + userMessage,
            isLoading = true
        )

        viewModelScope.launch {
            try {
                val response = repository.sendMessage(message)
                val botMessage = Message.BotMessage(
                    id = System.currentTimeMillis().toString(),
                    content = response
                )
                _uiState.value = _uiState.value.copy(
                    messages = _uiState.value.messages + botMessage,
                    isLoading = false
                )
            } catch (e: Exception) {
                val errorMessage = Message.BotMessage(
                    id = System.currentTimeMillis().toString(),
                    content = "Sorry, I encountered an error. Please try again.",
                    isError = true
                )
                _uiState.value = _uiState.value.copy(
                    messages = _uiState.value.messages + errorMessage,
                    isLoading = false
                )
            }
        }
    }
}

data class ChatUiState(
    val messages: List<Message> = emptyList(),
    val isLoading: Boolean = false
)
