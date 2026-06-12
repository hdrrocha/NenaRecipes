package com.nena.recipes.ui.home

import com.nena.recipes.domain.usecase.ObserveRecipesUseCase
import com.nena.recipes.domain.usecase.ToggleFavoriteUseCase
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
class HomeViewModelTest {

    @BeforeTest fun setup() = Dispatchers.setMain(UnconfinedTestDispatcher())
    @AfterTest fun teardown() = Dispatchers.resetMain()

    private fun viewModel(repo: FakeRecipeRepository): HomeViewModel =
        HomeViewModel(ObserveRecipesUseCase(repo), ToggleFavoriteUseCase(repo))

    @Test
    fun emits_all_recipes_and_total() = runTest(UnconfinedTestDispatcher()) {
        val repo = FakeRecipeRepository(listOf(recipe("a"), recipe("b", category = "Doces")))
        val vm = viewModel(repo)
        backgroundScope.keepCollecting(vm.state)

        assertFalse(vm.state.value.isLoading)
        assertEquals(2, vm.state.value.totalRecipes)
        assertEquals(2, vm.state.value.visibleRecipes.size)
    }

    @Test
    fun filters_by_category() = runTest(UnconfinedTestDispatcher()) {
        val repo = FakeRecipeRepository(listOf(recipe("a", category = "Bolos"), recipe("b", category = "Doces")))
        val vm = viewModel(repo)
        backgroundScope.keepCollecting(vm.state)

        vm.onIntent(HomeIntent.CategorySelected("Doces"))

        assertEquals(listOf("b"), vm.state.value.visibleRecipes.map { it.id })
        assertEquals(2, vm.state.value.totalRecipes)
    }

    @Test
    fun filters_by_query_on_title() = runTest(UnconfinedTestDispatcher()) {
        val repo = FakeRecipeRepository(listOf(recipe("a", title = "Bolo de Fubá"), recipe("b", title = "Torta")))
        val vm = viewModel(repo)
        backgroundScope.keepCollecting(vm.state)

        vm.onIntent(HomeIntent.QueryChanged("fubá"))

        assertEquals(listOf("a"), vm.state.value.visibleRecipes.map { it.id })
    }

    @Test
    fun toggle_favorite_updates_repository() = runTest(UnconfinedTestDispatcher()) {
        val repo = FakeRecipeRepository(listOf(recipe("a", isFavorite = false)))
        val vm = viewModel(repo)
        backgroundScope.keepCollecting(vm.state)

        vm.onIntent(HomeIntent.ToggleFavorite(repo.snapshot().first()))

        assertTrue(repo.snapshot().first { it.id == "a" }.isFavorite)
    }

    @Test
    fun empty_state_when_no_recipes() = runTest(UnconfinedTestDispatcher()) {
        val vm = viewModel(FakeRecipeRepository(emptyList()))
        backgroundScope.keepCollecting(vm.state)

        assertTrue(vm.state.value.isEmpty)
    }
}
