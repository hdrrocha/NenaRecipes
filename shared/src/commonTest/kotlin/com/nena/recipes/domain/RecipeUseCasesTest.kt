package com.nena.recipes.domain

import com.nena.recipes.domain.model.Categories
import com.nena.recipes.domain.model.SyncState
import com.nena.recipes.domain.usecase.ObserveRecipesUseCase
import com.nena.recipes.domain.usecase.SaveRecipeUseCase
import com.nena.recipes.domain.usecase.ToggleFavoriteUseCase
import com.nena.recipes.util.FakeRecipeRepository
import com.nena.recipes.util.recipe
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class RecipeUseCasesTest {

    @Test
    fun observe_recipes_all_returns_full_list() = runTest {
        val repo = FakeRecipeRepository(listOf(recipe("a", category = "Bolos"), recipe("b", category = "Doces")))
        val result = ObserveRecipesUseCase(repo)(Categories.ALL).first()
        assertEquals(2, result.size)
    }

    @Test
    fun observe_recipes_by_category_filters() = runTest {
        val repo = FakeRecipeRepository(listOf(recipe("a", category = "Bolos"), recipe("b", category = "Doces")))
        val result = ObserveRecipesUseCase(repo)("Doces").first()
        assertEquals(listOf("b"), result.map { it.id })
    }

    @Test
    fun toggle_favorite_marks_pending() = runTest {
        val repo = FakeRecipeRepository(listOf(recipe("a", isFavorite = false)))
        ToggleFavoriteUseCase(repo)("a", true)
        val updated = repo.snapshot().first { it.id == "a" }
        assertTrue(updated.isFavorite)
        assertEquals(SyncState.PENDING, updated.syncState)
    }

    @Test
    fun save_recipe_persists_as_pending() = runTest {
        val repo = FakeRecipeRepository()
        SaveRecipeUseCase(repo)(recipe("new", title = "Nova"))
        val stored = repo.snapshot().first { it.id == "new" }
        assertEquals("Nova", stored.title)
        assertEquals(SyncState.PENDING, stored.syncState)
    }
}
