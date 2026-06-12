package com.nena.recipes.ui.detail

import androidx.lifecycle.SavedStateHandle
import com.nena.recipes.domain.usecase.DeleteRecipeUseCase
import com.nena.recipes.domain.usecase.ObserveRecipeUseCase
import com.nena.recipes.domain.usecase.ToggleFavoriteUseCase
import com.nena.recipes.ui.nav.RecipesDestinations
import com.nena.recipes.util.FakeRecipeRepository
import com.nena.recipes.util.keepCollecting
import com.nena.recipes.util.recipe
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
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
class RecipeDetailViewModelTest {

    @BeforeTest fun setup() = Dispatchers.setMain(UnconfinedTestDispatcher())
    @AfterTest fun teardown() = Dispatchers.resetMain()

    private fun viewModel(repo: FakeRecipeRepository, id: String): RecipeDetailViewModel {
        val handle = SavedStateHandle(mapOf(RecipesDestinations.ARG_RECIPE_ID to id))
        return RecipeDetailViewModel(handle, ObserveRecipeUseCase(repo), ToggleFavoriteUseCase(repo), DeleteRecipeUseCase(repo))
    }

    @Test
    fun loads_recipe_by_id() = runTest(UnconfinedTestDispatcher()) {
        val repo = FakeRecipeRepository(listOf(recipe("a", title = "Bolo")))
        val vm = viewModel(repo, "a")
        backgroundScope.keepCollecting(vm.state)

        assertEquals("Bolo", vm.state.value.recipe?.title)
    }

    @Test
    fun toggle_favorite_flips_state() = runTest(UnconfinedTestDispatcher()) {
        val repo = FakeRecipeRepository(listOf(recipe("a", isFavorite = false)))
        val vm = viewModel(repo, "a")
        backgroundScope.keepCollecting(vm.state)

        vm.onIntent(RecipeDetailIntent.ToggleFavorite)
        assertTrue(vm.state.value.recipe?.isFavorite == true)
    }

    @Test
    fun delete_removes_recipe_and_emits_effect() = runTest(UnconfinedTestDispatcher()) {
        val repo = FakeRecipeRepository(listOf(recipe("a")))
        val vm = viewModel(repo, "a")
        backgroundScope.keepCollecting(vm.state)

        vm.onIntent(RecipeDetailIntent.Delete)
        val effect = vm.effects.first()

        assertTrue(effect is RecipeDetailEffect.Deleted)
        assertFalse(repo.snapshot().any { it.id == "a" })
    }
}
