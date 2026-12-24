package com.example.hw1.model

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class MainUiState(
    val isLoading: Boolean = true,
    val showOnboarding: Boolean = false,
    val sortOrder: SortOrder = SortOrder.ALPHABETICAL,
    val animeList: List<AnimeItem> = emptyList()
)

class ViewModel(application: Application) : AndroidViewModel(application) {

    private val storage = Storage(application)

    private val exceptionHandler = CoroutineExceptionHandler { _, throwable ->
        Log.e("MainViewModel", "Coroutine error", throwable)
        _uiState.update { it.copy(isLoading = false) }
    }

    private val _uiState = MutableStateFlow(MainUiState())
    val uiState: StateFlow<MainUiState> = _uiState.asStateFlow()

    init {
        loadInitialState()
    }

    private fun loadInitialState() {
        viewModelScope.launch(exceptionHandler) {
            val completed = storage.isOnboardingCompleted()
            val sortOrder = storage.getSortOrder()
            _uiState.value = MainUiState(
                isLoading = false,
                showOnboarding = !completed,
                sortOrder = sortOrder,
                animeList = sortAnime(SampleAnime.items, sortOrder)
            )
        }
    }

    fun completeOnboarding() {
        viewModelScope.launch(exceptionHandler) {
            storage.setOnboardingCompleted(true)
            _uiState.update { it.copy(showOnboarding = false) }
        }
    }

    fun updateSortOrder(order: SortOrder) {
        viewModelScope.launch(exceptionHandler) {
            storage.setSortOrder(order)
            _uiState.update { current ->
                current.copy(
                    sortOrder = order,
                    animeList = sortAnime(SampleAnime.items, order)
                )
            }
        }
    }

    private fun sortAnime(items: List<AnimeItem>, order: SortOrder): List<AnimeItem> =
        when (order) {
            SortOrder.ALPHABETICAL -> items.sortedBy { it.title.lowercase() }
            SortOrder.ID -> items.sortedBy { it.id }
            SortOrder.DATE_DESC -> items.sortedByDescending { it.releaseDateSortKey }

        }
}
//