package com.example.kashtakala.di

import android.content.Context
import androidx.room.Room
import com.example.kashtakala.data.local.KashtaKalaDatabase
import com.example.kashtakala.data.local.dao.*
import com.google.ai.client.generativeai.GenerativeModel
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
    fun provideDatabase(@ApplicationContext context: Context): KashtaKalaDatabase {
        return Room.databaseBuilder(
            context,
            KashtaKalaDatabase::class.java,
            "kashta_kala_db"
        ).build()
    }

    @Provides
    fun provideDesignDao(db: KashtaKalaDatabase): DesignDao = db.designDao()

    @Provides
    fun provideEstimationDao(db: KashtaKalaDatabase): EstimationDao = db.estimationDao()

    @Provides
    fun provideQuoteDao(db: KashtaKalaDatabase): QuoteDao = db.quoteDao()

    @Provides
    fun providePortfolioDao(db: KashtaKalaDatabase): PortfolioDao = db.portfolioDao()

    @Provides
    @Singleton
    fun provideGeminiModel(): GenerativeModel {
        val config = com.google.ai.client.generativeai.type.generationConfig {
            temperature = 0.7f
            topK = 40
            topP = 0.95f
            maxOutputTokens = 1024
        }
        
        return GenerativeModel(
            modelName = "gemini-pro",
            apiKey = "AIzaSyC8vjvmGLDOf6sBIY8wqXzUe2KAuWg5BqY",
            generationConfig = config
        )
    }
}
