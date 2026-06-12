package com.nena.recipes.ui.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nena.recipes.domain.model.UserProfile
import com.nena.recipes.domain.usecase.ObserveFavoritesUseCase
import com.nena.recipes.domain.usecase.ObserveRecipesUseCase
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

data class ProfileState(
    val user: UserProfile = UserProfile.Demo,
    val recipeCount: Int = 0,
    val favoriteCount: Int = 0,
)

/** Perfil — apenas observa contagens; ações (sair/excluir) são navegação da tela. */
class ProfileViewModel(
    observeRecipes: ObserveRecipesUseCase,
    observeFavorites: ObserveFavoritesUseCase,
) : ViewModel() {

    val state: StateFlow<ProfileState> =
        combine(observeRecipes(), observeFavorites()) { recipes, favorites ->
            ProfileState(recipeCount = recipes.size, favoriteCount = favorites.size)
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), ProfileState())
}
