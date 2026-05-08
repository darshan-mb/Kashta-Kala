package com.example.kashtakala.ui.catalog

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.kashtakala.data.local.entity.Category
import com.example.kashtakala.data.local.entity.DesignItem
import com.example.kashtakala.data.repository.DesignRepository
import com.google.ai.client.generativeai.GenerativeModel
import androidx.compose.runtime.*
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class CatalogUiState {
    object Loading : CatalogUiState()
    data class Success(
        val designs: List<DesignItem>,
        val selectedCategory: Category?,
        val searchQuery: String = ""
    ) : CatalogUiState()
    data class Error(val message: String) : CatalogUiState()
}

@HiltViewModel
class CatalogViewModel @Inject constructor(
    private val repository: DesignRepository,
    private val geminiModel: GenerativeModel
) : ViewModel() {

    var dailyTip by mutableStateOf("Loading artisan wisdom...")
        private set

    private val _selectedCategory = MutableStateFlow<Category?>(null)
    private val _searchQuery = MutableStateFlow("")

    val uiState: StateFlow<CatalogUiState> = combine(
        repository.getAllDesigns(),
        _selectedCategory,
        _searchQuery
    ) { designs, category, query ->
        val filtered = designs.filter { 
            (category == null || it.category == category) &&
            (query.isEmpty() || it.title.contains(query, ignoreCase = true))
        }
        CatalogUiState.Success(filtered, category, query)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), CatalogUiState.Loading)

    init {
        viewModelScope.launch { repository.prePopulateIfNeeded() }
        fetchDailyTip()
    }

    private fun fetchDailyTip() {
        viewModelScope.launch {
            try {
                val response = geminiModel.generateContent("Give a very short, professional 1-sentence woodworking tip for an Indian carpenter. Focus on wood quality or finishing. No markdown.")
                dailyTip = response.text ?: "Wood is the soul of furniture. Treat it with respect."
            } catch (e: Exception) {
                dailyTip = "Measure twice, cut once. The gold standard of craftsmanship."
            }
        }
    }

    fun selectCategory(category: Category?) {
        _selectedCategory.value = category
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun toggleFavorite(id: String) {
        viewModelScope.launch { repository.toggleFavorite(id) }
    }
}
