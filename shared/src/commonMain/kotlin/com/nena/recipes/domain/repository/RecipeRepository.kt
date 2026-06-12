package com.nena.recipes.domain.repository

import com.nena.recipes.domain.model.Recipe
import kotlinx.coroutines.flow.Flow

/**
 * Fonte única da verdade das receitas (offline-first).
 *
 * A UI lê **somente** daqui (que por sua vez lê do banco local). Toda escrita
 * grava primeiro localmente e marca o registro como pendente de sync.
 */
interface RecipeRepository {
    fun observeRecipes(): Flow<List<Recipe>>
    fun observeByCategory(category: String): Flow<List<Recipe>>
    fun observeFavorites(): Flow<List<Recipe>>
    fun observeRecipe(id: String): Flow<Recipe?>

    suspend fun upsert(recipe: Recipe)
    suspend fun setFavorite(id: String, favorite: Boolean)
    suspend fun delete(id: String)

    /** Insere as receitas-semente apenas se o banco estiver vazio. */
    suspend fun ensureSeeded()
}
