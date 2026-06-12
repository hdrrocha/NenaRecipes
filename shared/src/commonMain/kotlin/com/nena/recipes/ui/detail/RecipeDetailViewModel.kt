package com.nena.recipes.ui.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nena.recipes.domain.model.Recipe
import com.nena.recipes.domain.usecase.DeleteRecipeUseCase
import com.nena.recipes.domain.usecase.ObserveRecipeUseCase
import com.nena.recipes.domain.usecase.ToggleFavoriteUseCase
import com.nena.recipes.ui.nav.RecipesDestinations
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class RecipeDetailState(
    val recipe: Recipe? = null,
    val isLoading: Boolean = true,
)

sealed interface RecipeDetailIntent {
    data object ToggleFavorite : RecipeDetailIntent
    data object Delete : RecipeDetailIntent
}

/** Efeitos one-shot da tela de detalhe (navegação). */
sealed interface RecipeDetailEffect {
    data object Deleted : RecipeDetailEffect
}

class RecipeDetailViewModel(
    savedStateHandle: SavedStateHandle,
    private val observeRecipe: ObserveRecipeUseCase,
    private val toggleFavorite: ToggleFavoriteUseCase,
    private val deleteRecipe: DeleteRecipeUseCase,
) : ViewModel() {

    private val recipeId: String =
        savedStateHandle.get<String>(RecipesDestinations.ARG_RECIPE_ID).orEmpty()

    val state: StateFlow<RecipeDetailState> =
        observeRecipe(recipeId)
            .map { RecipeDetailState(recipe = it, isLoading = false) }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), RecipeDetailState())

    private val _effects = Channel<RecipeDetailEffect>(Channel.BUFFERED)
    val effects: Flow<RecipeDetailEffect> = _effects.receiveAsFlow()

    fun onIntent(intent: RecipeDetailIntent) {
        val current = state.value.recipe ?: return
        when (intent) {
            RecipeDetailIntent.ToggleFavorite -> viewModelScope.launch {
                toggleFavorite(current.id, !current.isFavorite)
            }
            RecipeDetailIntent.Delete -> viewModelScope.launch {
                deleteRecipe(current.id)
                _effects.send(RecipeDetailEffect.Deleted)
            }
        }
    }
}
