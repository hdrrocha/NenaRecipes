package com.nena.recipes.ui.search

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyGridScope
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.nena.recipes.domain.model.Recipe
import com.nena.recipes.ui.components.NenaSearchField
import com.nena.recipes.ui.components.RecipeCard
import com.nena.recipes.ui.theme.DisplayFamily
import com.nena.recipes.ui.theme.NenaColors
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun SearchScreen(
    onOpenRecipe: (Recipe) -> Unit,
    contentPadding: PaddingValues,
    viewModel: SearchViewModel = koinViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = Modifier.fillMaxSize().background(NenaColors.Screen),
        contentPadding = PaddingValues(
            start = 22.dp, end = 22.dp,
            top = 52.dp, bottom = contentPadding.calculateBottomPadding() + 24.dp,
        ),
        horizontalArrangement = Arrangement.spacedBy(15.dp),
        verticalArrangement = Arrangement.spacedBy(15.dp),
    ) {
        fullRow {
            Column {
                Text("Buscar", color = NenaColors.Ink, fontFamily = DisplayFamily, fontWeight = FontWeight.Bold, fontSize = 25.sp)
                Box(Modifier.padding(top = 12.dp)) {
                    NenaSearchField(
                        value = state.query,
                        onValueChange = { viewModel.onIntent(SearchIntent.QueryChanged(it)) },
                        placeholder = "Buscar receita, ingrediente...",
                    )
                }
            }
        }

        items(state.results, key = { it.id }) { recipe ->
            RecipeCard(
                recipe = recipe,
                onClick = { onOpenRecipe(recipe) },
                onToggleFavorite = { viewModel.onIntent(SearchIntent.ToggleFavorite(recipe)) },
            )
        }

        if (state.results.isEmpty() && !state.isLoading) {
            fullRow {
                Text(
                    "Nada encontrado. Tente outro termo.",
                    modifier = Modifier.fillMaxWidth().padding(vertical = 40.dp),
                    color = NenaColors.Ink2, fontWeight = FontWeight.SemiBold, textAlign = TextAlign.Center,
                )
            }
        }
    }
}

private fun LazyGridScope.fullRow(content: @Composable () -> Unit) =
    item(span = { GridItemSpan(maxLineSpan) }) { content() }
