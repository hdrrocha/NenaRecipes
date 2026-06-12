package com.nena.recipes.ui.main

import androidx.compose.animation.Crossfade
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.nena.recipes.domain.model.Recipe
import com.nena.recipes.ui.components.NenaBottomNav
import com.nena.recipes.ui.components.NenaFab
import com.nena.recipes.ui.components.NenaTab
import com.nena.recipes.ui.favorites.FavoritesScreen
import com.nena.recipes.ui.home.HomeScreen
import com.nena.recipes.ui.icons.NenaIcons
import com.nena.recipes.ui.profile.ProfileScreen
import com.nena.recipes.ui.search.SearchScreen
import com.nena.recipes.ui.theme.NenaColors

/**
 * Casca da área autenticada: hospeda as 4 abas (Início/Buscar/Favoritos/Perfil)
 * com a navegação inferior flutuante e o FAB, como no protótipo (NenaApp + BottomNav).
 */
@Composable
fun MainScreen(
    onOpenRecipe: (Recipe) -> Unit,
    onAddRecipe: () -> Unit,
    onLogout: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var tab by rememberSaveable { mutableStateOf(NenaTab.Home) }
    val contentPadding = remember { PaddingValues(bottom = 96.dp) }

    Box(modifier.fillMaxSize().background(NenaColors.Screen)) {
        Crossfade(targetState = tab, label = "tab") { current ->
            when (current) {
                NenaTab.Home -> HomeScreen(onOpenRecipe, onOpenProfile = { tab = NenaTab.Profile }, onAddRecipe = onAddRecipe, contentPadding = contentPadding)
                NenaTab.Search -> SearchScreen(onOpenRecipe, contentPadding)
                NenaTab.Favorites -> FavoritesScreen(onOpenRecipe, contentPadding)
                NenaTab.Profile -> ProfileScreen(onLogout, contentPadding)
            }
        }

        // FAB (não aparece no Perfil)
        if (tab != NenaTab.Profile) {
            NenaFab(
                icon = NenaIcons.Plus,
                contentDescription = "Adicionar receita",
                onClick = onAddRecipe,
                modifier = Modifier.align(Alignment.BottomEnd).navigationBarsPadding().padding(end = 20.dp, bottom = 90.dp),
            )
        }

        NenaBottomNav(
            selected = tab,
            onSelect = { tab = it },
            modifier = Modifier.align(Alignment.BottomCenter).navigationBarsPadding().padding(start = 16.dp, end = 16.dp, bottom = 16.dp),
        )
    }
}
