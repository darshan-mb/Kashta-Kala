package com.example.kashtakala.ui.quotes

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.kashtakala.data.local.dao.QuoteDao
import com.example.kashtakala.data.local.entity.QuoteEntity
import com.google.ai.client.generativeai.GenerativeModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

import androidx.compose.runtime.*

@HiltViewModel
class QuoteViewModel @Inject constructor(
    private val quoteDao: QuoteDao,
    private val geminiModel: GenerativeModel
) : ViewModel() {

    var furnitureType by mutableStateOf("")
    var materialCostInput by mutableStateOf("")
    var laborRateInput by mutableStateOf("")
    var laborDays by mutableIntStateOf(1)
    var profitMargin by mutableDoubleStateOf(0.15) // 15%

    private val _narrative = MutableStateFlow("")
    val narrative = _narrative.asStateFlow()

    fun generateNarrative() {
        viewModelScope.launch {
            val prompt = "Write a professional 3-sentence quote description for a carpenter named Darshan who is building a $furnitureType for ₹${calculateTotal()}. Sound professional and trustworthy. No markdown."
            val response = geminiModel.generateContent(prompt)
            _narrative.value = response.text ?: ""
        }
    }

    fun calculateTotal(): Double {
        val material = materialCostInput.toDoubleOrNull() ?: 0.0
        val labor = laborRateInput.toDoubleOrNull() ?: 0.0
        val laborTotal = labor * laborDays
        val subtotal = material + laborTotal
        return subtotal * (1 + profitMargin)
    }

    fun saveQuote(name: String, shop: String, phone: String) {
        viewModelScope.launch {
            val quote = QuoteEntity(
                id = UUID.randomUUID().toString(),
                estimationId = null,
                furnitureType = furnitureType,
                materialCost = materialCostInput.toDoubleOrNull() ?: 0.0,
                laborRate = laborRateInput.toDoubleOrNull() ?: 0.0,
                laborDays = laborDays,
                profitMargin = profitMargin,
                totalCost = calculateTotal(),
                status = "DRAFT",
                carpenterName = name,
                shopName = shop,
                phoneNumber = phone,
                narrative = _narrative.value
            )
            quoteDao.insert(quote)
        }
    }
}
