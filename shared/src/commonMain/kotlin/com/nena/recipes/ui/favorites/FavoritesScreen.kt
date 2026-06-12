package com.nena.recipes.ui.favorites

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyGridScope
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.nena.recipes.domain.model.Recipe
import com.nena.recipes.ui.components.RecipeCard
import com.nena.recipes.ui.icons.NenaIcons
import com.nena.recipes.ui.theme.DisplayFamily
import com.nena.recipes.ui.theme.NenaColors
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun FavoritesScreen(
    onOpenRecipe: (Recipe) -> Unit,
    contentPadding: PaddingValues,
    viewModel: FavoritesViewModel = koinViewModel(),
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
            Column(Modifier.padding(bottom = 4.dp)) {
                Text("Favoritos", color = NenaColors.Ink, fontFamily = DisplayFamily, fontWeight = FontWeight.Bold, fontSize = 25.sp)
                Text("as receitas que você mais ama", color = NenaColors.Ink2, fontWeight = FontWeight.SemiBold, fontSize = 14.sp, modifier = Modifier.padding(top = 2.dp))
            }
        }

        items(state.recipes, key = { it.id }) { recipe ->
            RecipeCard(
                recipe = recipe,
                onClick = { onOpenRecipe(recipe) },
                onToggleFavorite = { viewModel.onIntent(FavoritesIntent.ToggleFavorite(recipe)) },
            )
        }

        if (state.recipes.isEmpty() && !state.isLoading) {
            fullRow {
                Column(
                    Modifier.fillMaxWidth().padding(top = 60.dp, start = 40.dp, end = 40.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Box(
                        Modifier.size(110.dp).clip(CircleShape).background(NenaColors.Cream),
                        contentAlignment = Alignment.Center,
                    ) { Icon(NenaIcons.Heart, null, tint = NenaColors.Honey, modifier = Modifier.size(44.dp)) }
                    Text(
                        "Toque no coração de uma receita para guardá-la aqui.",
                        modifier = Modifier.padding(top = 16.dp),
                        color = NenaColors.Ink2, fontWeight = FontWeight.SemiBold, textAlign = TextAlign.Center,
                    )
                }
            }
        }
    }
}

private fun LazyGridScope.fullRow(content: @Composable () -> Unit) =
    item(span = { GridItemSpan(maxLineSpan) }) { content() }
