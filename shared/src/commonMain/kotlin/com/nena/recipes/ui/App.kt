package com.nena.recipes.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import com.nena.recipes.domain.usecase.SeedDatabaseUseCase
import com.nena.recipes.ui.nav.RecipesNavHost
import com.nena.recipes.ui.theme.AppTheme
import com.nena.recipes.ui.theme.NenaColors
import org.koin.compose.koinInject

/** Raiz da UI compartilhada: tema + seed inicial + grafo de navegação. */
@Composable
fun App() {
    AppTheme {
        // Offline-first: garante o seed do banco local no primeiro start.
        val seedDatabase = koinInject<SeedDatabaseUseCase>()
        LaunchedEffect(Unit) { seedDatabase() }

        Box(Modifier.fillMaxSize().background(NenaColors.Screen)) {
            RecipesNavHost()
        }
    }
}
