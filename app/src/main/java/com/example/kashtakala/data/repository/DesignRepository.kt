package com.example.kashtakala.data.repository

import com.example.kashtakala.data.local.dao.DesignDao
import com.example.kashtakala.data.local.entity.Category
import com.example.kashtakala.data.local.entity.DesignItem
import com.google.ai.client.generativeai.GenerativeModel
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class DesignRepository @Inject constructor(
    private val designDao: DesignDao,
    private val geminiModel: GenerativeModel
) {
    fun getAllDesigns(): Flow<List<DesignItem>> = designDao.getAll()
    fun getDesignsByCategory(category: Category): Flow<List<DesignItem>> = designDao.getByCategory(category)
    fun getFavoriteDesigns(): Flow<List<DesignItem>> = designDao.getFavorites()

    suspend fun toggleFavorite(id: String) = designDao.toggleFavorite(id)
    suspend fun incrementViewCount(id: String) = designDao.incrementViewCount(id)

    suspend fun updateStyleTagIfNeeded(design: DesignItem) {
        if (design.styleTag == null) {
            try {
                val prompt = "Look at this furniture image: ${design.imageUrl}. Classify its design style as exactly one of: Minimalist, Contemporary, Royal, Industrial, Rustic, Scandinavian, Traditional. Return only the single word, nothing else."
                val response = geminiModel.generateContent(prompt)
                val tag = response.text?.trim() ?: "Unknown"
                designDao.updateStyleTag(design.id, tag)
            } catch (e: Exception) {
                // Retry logic or log error
            }
        }
    }

    suspend fun prePopulateIfNeeded() {
        // Logic to insert sample items if DB is empty
        val samples = listOf(
            DesignItem("1", "Royal Teak Bed", Category.BEDROOM, "https://images.unsplash.com/photo-1540518614846-7eded433c457?w=600"),
            DesignItem("2", "Velvet Modern Sofa", Category.LIVING_ROOM, "https://images.unsplash.com/photo-1555041469-a586c61ea9bc?w=600"),
            DesignItem("3", "Modular Grey Kitchen", Category.KITCHEN, "https://images.unsplash.com/photo-1556911220-e15b29be8c8f?w=600"),
            DesignItem("4", "Ergonomic Office Chair", Category.OFFICE, "https://images.unsplash.com/photo-1519947486511-46149fa0a254?w=600"),
            DesignItem("5", "Oak Dining Table", Category.DINING, "https://images.unsplash.com/photo-1577140917170-285929fb55b7?w=600"),
            DesignItem("6", "Rosewood Wardrobe", Category.BEDROOM, "https://images.unsplash.com/photo-1595428774223-ef52624120d2?w=600"),
            DesignItem("7", "Chesterfield Leather Sofa", Category.LIVING_ROOM, "https://images.unsplash.com/photo-1583847268964-b28dc8f51f92?w=600"),
            DesignItem("8", "Industrial Pipe Bookshelf", Category.OFFICE, "https://images.unsplash.com/photo-1594620302200-9a762244a156?w=600"),
            DesignItem("9", "Handcrafted Pooja Mandir", Category.LIVING_ROOM, "https://images.unsplash.com/photo-1615873968403-89e068628265?w=600"),
            DesignItem("10", "Scandinavian Coffee Table", Category.LIVING_ROOM, "https://images.unsplash.com/photo-1532372320572-cda25653a26d?w=600"),
            DesignItem("11", "Modern Bar Stools", Category.KITCHEN, "https://images.unsplash.com/photo-1505015920881-0f83c2f7c95e?w=600"),
            DesignItem("12", "Tufted Bedroom Bench", Category.BEDROOM, "https://images.unsplash.com/photo-1560185127-6a43058a01aa?w=600")
        )
        designDao.insertAll(samples)
    }
}
