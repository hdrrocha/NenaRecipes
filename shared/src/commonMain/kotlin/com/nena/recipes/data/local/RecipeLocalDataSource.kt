package com.nena.recipes.data.local

import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import app.cash.sqldelight.coroutines.mapToOneOrNull
import com.nena.recipes.data.mapper.toDomain
import com.nena.recipes.db.NenaDatabase
import com.nena.recipes.domain.model.Recipe
import com.nena.recipes.domain.model.SyncState
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

/**
 * Acesso reativo ao banco local (SQLDelight). Expõe Flows que reemitem a cada
 * escrita — base do offline-first: a UI nunca espera a rede.
 */
class RecipeLocalDataSource(
    private val database: NenaDatabase,
    private val dispatcher: CoroutineDispatcher = Dispatchers.Default,
) {
    private val queries get() = database.recipeQueries

    fun observeAll(): Flow<List<Recipe>> =
        queries.selectAll().asFlow().mapToList(dispatcher).map { it.map { row -> row.toDomain() } }

    fun observeByCategory(category: String): Flow<List<Recipe>> =
        queries.selectByCategory(category).asFlow().mapToList(dispatcher)
            .map { it.map { row -> row.toDomain() } }

    fun observeFavorites(): Flow<List<Recipe>> =
        queries.selectFavorites().asFlow().mapToList(dispatcher).map { it.map { row -> row.toDomain() } }

    fun observeById(id: String): Flow<Recipe?> =
        queries.selectById(id).asFlow().mapToOneOrNull(dispatcher).map { it?.toDomain() }

    fun upsert(recipe: Recipe) = queries.upsert(
        id = recipe.id,
        title = recipe.title,
        category = recipe.category,
        time = recipe.time,
        serves = recipe.serves,
        imagePath = recipe.imagePath,
        description = recipe.description,
        isFavorite = if (recipe.isFavorite) 1L else 0L,
        updatedAt = recipe.updatedAt,
        syncState = recipe.syncState.name,
    )

    fun setFavorite(id: String, favorite: Boolean, updatedAt: Long) =
        queries.setFavorite(if (favorite) 1L else 0L, updatedAt, id)

    fun delete(id: String) = queries.deleteById(id)

    fun count(): Long = queries.countAll().executeAsOne()

    fun insertSeedIfEmpty(seed: List<Recipe>) {
        queries.transaction {
            if (queries.countAll().executeAsOne() == 0L) {
                seed.forEach { recipe ->
                    queries.upsert(
                        id = recipe.id,
                        title = recipe.title,
                        category = recipe.category,
                        time = recipe.time,
                        serves = recipe.serves,
                        imagePath = recipe.imagePath,
                        description = recipe.description,
                        isFavorite = if (recipe.isFavorite) 1L else 0L,
                        updatedAt = recipe.updatedAt,
                        syncState = SyncState.SYNCED.name,
                    )
                }
            }
        }
    }
}
