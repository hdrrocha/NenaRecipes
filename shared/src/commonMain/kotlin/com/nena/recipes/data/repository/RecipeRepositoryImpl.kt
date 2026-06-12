package com.nena.recipes.data.repository

import com.nena.recipes.data.local.RecipeLocalDataSource
import com.nena.recipes.data.seed.SeedRecipes
import com.nena.recipes.domain.model.Recipe
import com.nena.recipes.domain.repository.RecipeRepository
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

/**
 * Implementação offline-first: o banco local ([RecipeLocalDataSource]) é a fonte
 * única da verdade. Toda escrita grava localmente e marca o registro como pendente
 * de sync ([com.nena.recipes.domain.model.SyncState.PENDING]).
 */
class RecipeRepositoryImpl(
    private val local: RecipeLocalDataSource,
    private val now: () -> Long = { defaultNow() },
    private val ioDispatcher: CoroutineDispatcher = Dispatchers.Default,
) : RecipeRepository {

    override fun observeRecipes(): Flow<List<Recipe>> = local.observeAll()

    override fun observeByCategory(category: String): Flow<List<Recipe>> =
        local.observeByCategory(category)

    override fun observeFavorites(): Flow<List<Recipe>> = local.observeFavorites()

    override fun observeRecipe(id: String): Flow<Recipe?> = local.observeById(id)

    override suspend fun upsert(recipe: Recipe) = withContext(ioDispatcher) {
        local.upsert(recipe.copy(updatedAt = now(), syncState = com.nena.recipes.domain.model.SyncState.PENDING))
    }

    override suspend fun setFavorite(id: String, favorite: Boolean) = withContext(ioDispatcher) {
        local.setFavorite(id, favorite, now())
    }

    override suspend fun delete(id: String) = withContext(ioDispatcher) {
        local.delete(id)
    }

    override suspend fun ensureSeeded() = withContext(ioDispatcher) {
        local.insertSeedIfEmpty(SeedRecipes.recipes)
    }
}

/** Relógio padrão multiplataforma (sem depender de kotlinx-datetime). */
internal expect fun defaultNow(): Long
