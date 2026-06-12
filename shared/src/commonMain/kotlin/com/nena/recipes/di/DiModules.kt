package com.nena.recipes.di

import com.nena.recipes.data.local.DatabaseDriverFactory
import com.nena.recipes.data.local.RecipeLocalDataSource
import com.nena.recipes.data.repository.RecipeRepositoryImpl
import com.nena.recipes.db.NenaDatabase
import com.nena.recipes.domain.repository.RecipeRepository
import com.nena.recipes.domain.usecase.DeleteRecipeUseCase
import com.nena.recipes.domain.usecase.ObserveFavoritesUseCase
import com.nena.recipes.domain.usecase.ObserveRecipeUseCase
import com.nena.recipes.domain.usecase.ObserveRecipesUseCase
import com.nena.recipes.domain.usecase.SaveRecipeUseCase
import com.nena.recipes.domain.usecase.SeedDatabaseUseCase
import com.nena.recipes.domain.usecase.ToggleFavoriteUseCase
import com.nena.recipes.ui.auth.AuthViewModel
import com.nena.recipes.ui.detail.RecipeDetailViewModel
import com.nena.recipes.ui.edit.EditRecipeViewModel
import com.nena.recipes.ui.favorites.FavoritesViewModel
import com.nena.recipes.ui.home.HomeViewModel
import com.nena.recipes.ui.profile.ProfileViewModel
import com.nena.recipes.ui.search.SearchViewModel
import org.koin.core.context.startKoin
import org.koin.core.module.Module
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.KoinAppDeclaration
import org.koin.dsl.module

/** Fábrica do driver/banco: implementada por plataforma (Android precisa de Context). */
expect fun platformModule(): Module

val dataModule = module {
    single { NenaDatabase(get<DatabaseDriverFactory>().create()) }
    single { RecipeLocalDataSource(get()) }
    single<RecipeRepository> { RecipeRepositoryImpl(get()) }
}

val domainModule = module {
    factory { ObserveRecipesUseCase(get()) }
    factory { ObserveFavoritesUseCase(get()) }
    factory { ObserveRecipeUseCase(get()) }
    factory { ToggleFavoriteUseCase(get()) }
    factory { SaveRecipeUseCase(get()) }
    factory { DeleteRecipeUseCase(get()) }
    factory { SeedDatabaseUseCase(get()) }
}

val viewModelModule = module {
    viewModel { AuthViewModel() }
    viewModel { HomeViewModel(get(), get()) }
    viewModel { SearchViewModel(get(), get()) }
    viewModel { FavoritesViewModel(get(), get()) }
    viewModel { RecipeDetailViewModel(get(), get(), get(), get()) }
    viewModel { EditRecipeViewModel(get(), get(), get()) }
    viewModel { ProfileViewModel(get(), get()) }
}

/** Inicializa o Koin com os módulos comuns + o módulo da plataforma. */
fun initKoin(config: KoinAppDeclaration? = null) {
    startKoin {
        config?.invoke(this)
        modules(platformModule(), dataModule, domainModule, viewModelModule)
    }
}
