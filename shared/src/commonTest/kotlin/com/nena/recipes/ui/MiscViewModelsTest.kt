package com.nena.recipes.ui

import com.nena.recipes.domain.usecase.ObserveFavoritesUseCase
import com.nena.recipes.domain.usecase.ObserveRecipesUseCase
import com.nena.recipes.domain.usecase.ToggleFavoriteUseCase
import com.nena.recipes.ui.auth.AuthIntent
import com.nena.recipes.ui.auth.AuthViewModel
import com.nena.recipes.ui.favorites.FavoritesIntent
import com.nena.recipes.ui.favorites.FavoritesViewModel
import com.nena.recipes.ui.profile.ProfileViewModel
import com.nena.recipes.util.FakeRecipeRepository
import com.nena.recipes.util.keepCollecting
import com.nena.recipes.util.recipe
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

@OptIn(ExperimentalCoroutinesApi::class)
class MiscViewModelsTest {

    @BeforeTest fun setup() = Dispatchers.setMain(UnconfinedTestDispatcher())
    @AfterTest fun teardown() = Dispatchers.resetMain()

    @Test
    fun favorites_only_lists_favorited() = runTest(UnconfinedTestDispatcher()) {
        val repo = FakeRecipeRepository(listOf(recipe("a", isFavorite = true), recipe("b", isFavorite = false)))
        val vm = FavoritesViewModel(ObserveFavoritesUseCase(repo), ToggleFavoriteUseCase(repo))
        backgroundScope.keepCollecting(vm.state)

        assertEquals(listOf("a"), vm.state.value.recipes.map { it.id })
    }

    @Test
    fun favorites_unfavorite_removes_from_list() = runTest(UnconfinedTestDispatcher()) {
        val repo = FakeRecipeRepository(listOf(recipe("a", isFavorite = true)))
        val vm = FavoritesViewModel(ObserveFavoritesUseCase(repo), ToggleFavoriteUseCase(repo))
        backgroundScope.keepCollecting(vm.state)

        vm.onIntent(FavoritesIntent.ToggleFavorite(repo.snapshot().first()))
        assertTrue(vm.state.value.recipes.isEmpty())
    }

    @Test
    fun profile_counts_recipes_and_favorites() = runTest(UnconfinedTestDispatcher()) {
        val repo = FakeRecipeRepository(listOf(recipe("a", isFavorite = true), recipe("b"), recipe("c", isFavorite = true)))
        val vm = ProfileViewModel(ObserveRecipesUseCase(repo), ObserveFavoritesUseCase(repo))
        backgroundScope.keepCollecting(vm.state)

        assertEquals(3, vm.state.value.recipeCount)
        assertEquals(2, vm.state.value.favoriteCount)
    }

    @Test
    fun auth_validation_requires_filled_fields() {
        val vm = AuthViewModel()
        assertFalse(vm.state.value.canLogin)

        vm.onIntent(AuthIntent.EmailChanged("a@b.com"))
        vm.onIntent(AuthIntent.PasswordChanged("123"))
        assertTrue(vm.state.value.canLogin)
        assertFalse(vm.state.value.canSignup) // falta nome

        vm.onIntent(AuthIntent.NameChanged("Maria"))
        assertTrue(vm.state.value.canSignup)
    }
}
