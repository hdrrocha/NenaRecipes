package com.nena.recipes.ui.edit

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nena.recipes.domain.model.Categories
import com.nena.recipes.domain.model.Recipe
import com.nena.recipes.domain.usecase.ObserveRecipeUseCase
import com.nena.recipes.domain.usecase.SaveRecipeUseCase
import com.nena.recipes.ui.nav.RecipesDestinations
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

data class EditRecipeState(
    val recipeId: String? = null,
    val title: String = "",
    val category: String = Categories.default,
    val time: String = "",
    val serves: String = "",
    val description: String = "",
    val imagePath: String? = null,
    val categories: List<String> = Categories.selectable,
) {
    val isEditing: Boolean get() = recipeId != null
}

sealed interface EditRecipeIntent {
    data class TitleChanged(val value: String) : EditRecipeIntent
    data class CategorySelected(val value: String) : EditRecipeIntent
    data class TimeChanged(val value: String) : EditRecipeIntent
    data class ServesChanged(val value: String) : EditRecipeIntent
    data class DescriptionChanged(val value: String) : EditRecipeIntent
    data object ToggleSamplePhoto : EditRecipeIntent
    data object Save : EditRecipeIntent
}

sealed interface EditRecipeEffect {
    data class Saved(val recipeId: String) : EditRecipeEffect
}

/**
 * ViewModel de criar/editar receita (MVI). Se a rota traz um id, pré-carrega a
 * receita; ao salvar grava localmente (offline-first) e emite [EditRecipeEffect.Saved].
 */
@OptIn(ExperimentalUuidApi::class)
class EditRecipeViewModel(
    savedStateHandle: SavedStateHandle,
    private val observeRecipe: ObserveRecipeUseCase,
    private val saveRecipe: SaveRecipeUseCase,
) : ViewModel() {

    private val incomingId: String? =
        savedStateHandle.get<String>(RecipesDestinations.ARG_RECIPE_ID)?.takeIf { it.isNotBlank() }

    private val _state = MutableStateFlow(EditRecipeState())
    val state: StateFlow<EditRecipeState> = _state.asStateFlow()

    private val _effects = Channel<EditRecipeEffect>(Channel.BUFFERED)
    val effects: Flow<EditRecipeEffect> = _effects.receiveAsFlow()

    // preservado ao editar para não zerar o favorito ao salvar
    private var originalFavorite = false

    init {
        if (incomingId != null) {
            viewModelScope.launch {
                observeRecipe(incomingId).first()?.let { r ->
                    originalFavorite = r.isFavorite
                    _state.update {
                        it.copy(
                            recipeId = r.id, title = r.title, category = r.category,
                            time = r.time, serves = r.serves, description = r.description, imagePath = r.imagePath,
                        )
                    }
                }
            }
        }
    }

    fun onIntent(intent: EditRecipeIntent) {
        when (intent) {
            is EditRecipeIntent.TitleChanged -> _state.update { it.copy(title = intent.value) }
            is EditRecipeIntent.CategorySelected -> _state.update { it.copy(category = intent.value) }
            is EditRecipeIntent.TimeChanged -> _state.update { it.copy(time = intent.value) }
            is EditRecipeIntent.ServesChanged -> _state.update { it.copy(serves = intent.value) }
            is EditRecipeIntent.DescriptionChanged -> _state.update { it.copy(description = intent.value) }
            EditRecipeIntent.ToggleSamplePhoto -> _state.update {
                it.copy(imagePath = if (it.imagePath == null) SAMPLE_IMG else null)
            }
            EditRecipeIntent.Save -> save()
        }
    }

    private fun save() {
        val s = _state.value
        val recipe = Recipe(
            id = s.recipeId ?: ("r" + Uuid.random().toString().replace("-", "").take(10)),
            title = s.title.ifBlank { "Receita sem título" },
            category = s.category,
            time = s.time.ifBlank { "—" },
            serves = s.serves.ifBlank { "—" },
            imagePath = s.imagePath,
            description = s.description,
            isFavorite = originalFavorite,
        )
        viewModelScope.launch {
            saveRecipe(recipe)
            _effects.send(EditRecipeEffect.Saved(recipe.id))
        }
    }

    private companion object {
        const val SAMPLE_IMG =
            "https://images.unsplash.com/photo-1482049016688-2d3e1b311543?w=900&q=72&auto=format&fit=crop"
    }
}
