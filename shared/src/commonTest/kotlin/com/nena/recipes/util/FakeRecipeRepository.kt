package com.nena.recipes.util

import com.nena.recipes.domain.model.Recipe
import com.nena.recipes.domain.model.SyncState
import com.nena.recipes.domain.repository.RecipeRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map

/** Repositório em memória para testes — implementa o contrato sem banco/driver. */
class FakeRecipeRepository(initial: List<Recipe> = emptyList()) : RecipeRepository {

    private val recipes = MutableStateFlow(initial)
    var seedCalls = 0
        private set

    fun snapshot(): List<Recipe> = recipes.value

    override fun observeRecipes(): Flow<List<Recipe>> = recipes

    override fun observeByCategory(category: String): Flow<List<Recipe>> =
        recipes.map { list -> list.filter { it.category == category } }

    override fun observeFavorites(): Flow<List<Recipe>> =
        recipes.map { list -> list.filter { it.isFavorite } }

    override fun observeRecipe(id: String): Flow<Recipe?> =
        recipes.map { list -> list.firstOrNull { it.id == id } }

    override suspend fun upsert(recipe: Recipe) {
        val stamped = recipe.copy(syncState = SyncState.PENDING)
        recipes.value = recipes.value.filterNot { it.id == recipe.id } + stamped
    }

    override suspend fun setFavorite(id: String, favorite: Boolean) {
        recipes.value = recipes.value.map { if (it.id == id) it.copy(isFavorite = favorite, syncState = SyncState.PENDING) else it }
    }

    override suspend fun delete(id: String) {
        recipes.value = recipes.value.filterNot { it.id == id }
    }

    override suspend fun ensureSeeded() {
        seedCalls++
    }
}

/** Construtor enxuto de [Recipe] para testes. */
fun recipe(
    id: String,
    title: String = "Receita $id",
    category: String = "Bolos",
    isFavorite: Boolean = false,
    description: String = "Descrição $id",
): Recipe = Recipe(
    id = id, title = title, category = category, time = "30 min", serves = "4 porções",
    imagePath = null, description = description, isFavorite = isFavorite, updatedAt = 0L,
)
