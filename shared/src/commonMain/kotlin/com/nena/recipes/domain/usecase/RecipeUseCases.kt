package com.nena.recipes.domain.usecase

import com.nena.recipes.domain.model.Categories
import com.nena.recipes.domain.model.Recipe
import com.nena.recipes.domain.repository.RecipeRepository
import kotlinx.coroutines.flow.Flow

/**
 * Casos de uso (Clean Architecture): cada um tem uma única responsabilidade e
 * depende da abstração [RecipeRepository], não da implementação. Os ViewModels
 * dependem destes casos de uso — nunca do repositório direto.
 */

/** Observa receitas, opcionalmente filtrando por categoria ([Categories.ALL] = todas). */
class ObserveRecipesUseCase(private val repository: RecipeRepository) {
    operator fun invoke(category: String = Categories.ALL): Flow<List<Recipe>> =
        if (category == Categories.ALL) repository.observeRecipes()
        else repository.observeByCategory(category)
}

class ObserveFavoritesUseCase(private val repository: RecipeRepository) {
    operator fun invoke(): Flow<List<Recipe>> = repository.observeFavorites()
}

class ObserveRecipeUseCase(private val repository: RecipeRepository) {
    operator fun invoke(id: String): Flow<Recipe?> = repository.observeRecipe(id)
}

class ToggleFavoriteUseCase(private val repository: RecipeRepository) {
    suspend operator fun invoke(id: String, favorite: Boolean) =
        repository.setFavorite(id, favorite)
}

class SaveRecipeUseCase(private val repository: RecipeRepository) {
    suspend operator fun invoke(recipe: Recipe) = repository.upsert(recipe)
}

class DeleteRecipeUseCase(private val repository: RecipeRepository) {
    suspend operator fun invoke(id: String) = repository.delete(id)
}

class SeedDatabaseUseCase(private val repository: RecipeRepository) {
    suspend operator fun invoke() = repository.ensureSeeded()
}
