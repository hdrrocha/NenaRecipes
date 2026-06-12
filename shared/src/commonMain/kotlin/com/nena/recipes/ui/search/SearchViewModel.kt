package com.nena.recipes.ui.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nena.recipes.domain.model.Categories
import com.nena.recipes.domain.model.Recipe
import com.nena.recipes.domain.usecase.ObserveRecipesUseCase
import com.nena.recipes.domain.usecase.ToggleFavoriteUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class SearchState(
    val query: String = "",
    val results: List<Recipe> = emptyList(),
    val isLoading: Boolean = true,
)

sealed interface SearchIntent {
    data class QueryChanged(val value: String) : SearchIntent
    data class ToggleFavorite(val recipe: Recipe) : SearchIntent
}

/** Aba Buscar — filtra todas as receitas locais por título/categoria. */
class SearchViewModel(
    observeRecipes: ObserveRecipesUseCase,
    private val toggleFavorite: ToggleFavoriteUseCase,
) : ViewModel() {

    private val query = MutableStateFlow("")

    val state: StateFlow<SearchState> =
        combine(observeRecipes(Categories.ALL), query) { all, q ->
            val results = if (q.isBlank()) all
            else all.filter { it.title.contains(q, ignoreCase = true) || it.category.contains(q, ignoreCase = true) }
            SearchState(query = q, results = results, isLoading = false)
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), SearchState())

    fun onIntent(intent: SearchIntent) {
        when (intent) {
            is SearchIntent.QueryChanged -> query.update { intent.value }
            is SearchIntent.ToggleFavorite -> viewModelScope.launch {
                toggleFavorite(intent.recipe.id, !intent.recipe.isFavorite)
            }
        }
    }
}
