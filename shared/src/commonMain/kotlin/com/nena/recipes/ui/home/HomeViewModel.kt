package com.nena.recipes.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nena.recipes.domain.model.Categories
import com.nena.recipes.domain.model.Recipe
import com.nena.recipes.domain.model.UserProfile
import com.nena.recipes.domain.usecase.ObserveRecipesUseCase
import com.nena.recipes.domain.usecase.ToggleFavoriteUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class HomeState(
    val userName: String = UserProfile.Demo.name,
    val query: String = "",
    val selectedCategory: String = Categories.ALL,
    val categories: List<String> = Categories.all,
    val visibleRecipes: List<Recipe> = emptyList(),
    val totalRecipes: Int = 0,
    val isLoading: Boolean = true,
) {
    val isEmpty: Boolean get() = !isLoading && totalRecipes == 0
}

sealed interface HomeIntent {
    data class QueryChanged(val value: String) : HomeIntent
    data class CategorySelected(val category: String) : HomeIntent
    data class ToggleFavorite(val recipe: Recipe) : HomeIntent
}

/**
 * ViewModel da Home (MVI). Combina a lista do banco com a categoria/busca selecionadas
 * — a filtragem é reativa e local (offline-first), nunca espera a rede.
 */
class HomeViewModel(
    observeRecipes: ObserveRecipesUseCase,
    private val toggleFavorite: ToggleFavoriteUseCase,
) : ViewModel() {

    private val query = MutableStateFlow("")
    private val category = MutableStateFlow(Categories.ALL)

    val state: StateFlow<HomeState> =
        combine(observeRecipes(Categories.ALL), query, category) { all, q, cat ->
            val visible = all.filter { recipe ->
                (cat == Categories.ALL || recipe.category == cat) &&
                    (q.isBlank() || recipe.title.contains(q, ignoreCase = true) ||
                        recipe.category.contains(q, ignoreCase = true))
            }
            HomeState(
                query = q,
                selectedCategory = cat,
                visibleRecipes = visible,
                totalRecipes = all.size,
                isLoading = false,
            )
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), HomeState())

    fun onIntent(intent: HomeIntent) {
        when (intent) {
            is HomeIntent.QueryChanged -> query.update { intent.value }
            is HomeIntent.CategorySelected -> category.update { intent.category }
            is HomeIntent.ToggleFavorite -> viewModelScope.launch {
                toggleFavorite(intent.recipe.id, !intent.recipe.isFavorite)
            }
        }
    }
}
