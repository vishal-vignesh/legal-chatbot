package com.example.legal_chatbot.di

import android.content.Context
import com.example.legal_chatbot.data.api.GeminiApiService
import com.example.legal_chatbot.data.repository.ChatRepository
import com.example.legal_chatbot.data.repository.ChatRepositoryImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    
    @Provides
    @Singleton
    fun provideGeminiApiService(@ApplicationContext context: Context): GeminiApiService {
        // Note: In production, you should get this from a secure source like BuildConfig
        // or a secure properties file
        val apiKey = "AIzaSyAJLQ4haBE6XRYUd1qL95zAepFwsLhXpIs" // TODO: Replace with actual API key
        return GeminiApiService(apiKey)
    }
    
    @Provides
    @Singleton
    fun provideChatRepository(apiService: GeminiApiService): ChatRepository {
        return ChatRepositoryImpl(apiService)
    }
}

// Create a repository interface if not already created
interface ChatRepository {
    suspend fun sendMessage(message: String): String
}
