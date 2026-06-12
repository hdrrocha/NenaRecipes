package com.nena.recipes.ui.favorites

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nena.recipes.domain.model.Recipe
import com.nena.recipes.domain.usecase.ObserveFavoritesUseCase
import com.nena.recipes.domain.usecase.ToggleFavoriteUseCase
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class FavoritesState(
    val recipes: List<Recipe> = emptyList(),
    val isLoading: Boolean = true,
)

sealed interface FavoritesIntent {
    data class ToggleFavorite(val recipe: Recipe) : FavoritesIntent
}

class FavoritesViewModel(
    observeFavorites: ObserveFavoritesUseCase,
    private val toggleFavorite: ToggleFavoriteUseCase,
) : ViewModel() {

    val state: StateFlow<FavoritesState> =
        observeFavorites()
            .map { FavoritesState(recipes = it, isLoading = false) }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), FavoritesState())

    fun onIntent(intent: FavoritesIntent) {
        when (intent) {
            is FavoritesIntent.ToggleFavorite -> viewModelScope.launch {
                toggleFavorite(intent.recipe.id, !intent.recipe.isFavorite)
            }
        }
    }
}
