package com.example.kashtakala.ui.portfolio

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.kashtakala.data.local.dao.PortfolioDao
import com.example.kashtakala.data.local.entity.PortfolioItem
import com.example.kashtakala.util.CompressImageUseCase
import com.google.ai.client.generativeai.GenerativeModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

@HiltViewModel
class PortfolioViewModel @Inject constructor(
    private val portfolioDao: PortfolioDao,
    private val compressImageUseCase: CompressImageUseCase,
    private val geminiModel: GenerativeModel
) : ViewModel() {

    val portfolioItems = portfolioDao.getAll()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    init {
        viewModelScope.launch {
            prePopulate()
        }
    }

    private suspend fun prePopulate() {
        val samples = listOf(
            PortfolioItem(
                id = "p1",
                title = "Handcrafted Mandir",
                beforePhotoPath = null,
                afterPhotoPath = "https://images.unsplash.com/photo-1618221195710-dd6b41faaea6?q=80&w=1000",
                materialUsed = "Teak Wood",
                completionDays = 15,
                costRange = "₹45,000 - ₹60,000",
                caption = "Intricately carved traditional mandir with gold leaf accents."
            ),
            PortfolioItem(
                id = "p2",
                title = "Floating TV Unit",
                beforePhotoPath = null,
                afterPhotoPath = "https://images.unsplash.com/photo-1594026112284-02bb6f3352fe?q=80&w=1000",
                materialUsed = "MDF & Charcoal Panels",
                completionDays = 5,
                costRange = "₹25,000 - ₹35,000",
                caption = "Modern minimalist TV unit with hidden cable management and LED backlighting."
            ),
            PortfolioItem(
                id = "p3",
                title = "Modular Kitchen Island",
                beforePhotoPath = null,
                afterPhotoPath = "https://images.unsplash.com/photo-1565182999561-18d7dc63c394?q=80&w=1000",
                materialUsed = "Oak Wood & Granite",
                completionDays = 7,
                costRange = "₹55,000 - ₹75,000",
                caption = "Spacious kitchen island with built-in drawers and premium oak finish."
            ),
            PortfolioItem(
                id = "p4",
                title = "Custom Queen Bed",
                beforePhotoPath = null,
                afterPhotoPath = "https://images.unsplash.com/photo-1540518614846-7eded433c457?q=80&w=1000",
                materialUsed = "Sheesham Wood",
                completionDays = 10,
                costRange = "₹40,000 - ₹55,000",
                caption = "Elegant sheesham wood bed with a classic headboard and storage under the frame."
            ),
            PortfolioItem(
                id = "p5",
                title = "Wooden Wardrobe",
                beforePhotoPath = null,
                afterPhotoPath = "https://images.unsplash.com/photo-1595428774223-ef52624120d2?q=80&w=1000",
                materialUsed = "Walnut Finish Plywood",
                completionDays = 12,
                costRange = "₹65,000 - ₹90,000",
                caption = "Six-door wall-to-wall wardrobe with soft-close hinges and internal organizer."
            ),
            PortfolioItem(
                id = "p6",
                title = "Minimalist Office Desk",
                beforePhotoPath = null,
                afterPhotoPath = "https://images.unsplash.com/photo-1518455027359-f3f8164ba6bd?q=80&w=1000",
                materialUsed = "Pine Wood",
                completionDays = 4,
                costRange = "₹15,000 - ₹22,000",
                caption = "Ergonomic work-from-home desk with a natural pine texture and steel legs."
            )
        )
        samples.forEach { portfolioDao.insert(it) }
    }

    fun addProject(
        title: String,
        afterPhotoPath: String,
        material: String,
        days: Int,
        cost: String,
        caption: String
    ) {
        viewModelScope.launch {
            val item = PortfolioItem(
                id = UUID.randomUUID().toString(),
                title = title,
                beforePhotoPath = null,
                afterPhotoPath = afterPhotoPath,
                materialUsed = material,
                completionDays = days,
                costRange = cost,
                caption = caption
            )
            portfolioDao.insert(item)
        }
    }

    suspend fun generateCaption(imagePath: String): String {
        // In a real app, convert image to base64 and send to Gemini Vision
        val prompt = "Write a proud, professional 2-sentence caption for a carpenter's portfolio. Mention craftsmanship. Max 30 words."
        val response = geminiModel.generateContent(prompt)
        return response.text ?: ""
    }
}
