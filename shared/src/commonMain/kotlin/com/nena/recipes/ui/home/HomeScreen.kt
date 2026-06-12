package com.nena.recipes.ui.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyGridScope
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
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
import com.nena.recipes.ui.components.NenaChip
import com.nena.recipes.ui.components.NenaSearchField
import com.nena.recipes.ui.components.RecipeCard
import com.nena.recipes.ui.mascot.NenaMascot
import com.nena.recipes.ui.theme.DisplayFamily
import com.nena.recipes.ui.theme.NenaColors
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun HomeScreen(
    onOpenRecipe: (Recipe) -> Unit,
    onOpenProfile: () -> Unit,
    onAddRecipe: () -> Unit,
    contentPadding: PaddingValues,
    viewModel: HomeViewModel = koinViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    if (state.isEmpty) {
        EmptyState(userName = state.userName, onAddRecipe = onAddRecipe, contentPadding = contentPadding)
        return
    }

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
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text("Oi, ${state.userName}!", color = NenaColors.Ink2, fontWeight = FontWeight.Bold, fontSize = 14.5.sp)
                    Text(
                        "O que vamos\ncozinhar hoje?",
                        color = NenaColors.Ink, fontFamily = DisplayFamily, fontWeight = FontWeight.Bold, fontSize = 25.sp, lineHeight = 28.sp,
                        modifier = Modifier.padding(top = 2.dp),
                    )
                }
                Box(
                    Modifier.size(50.dp).clip(CircleShape).background(NenaColors.Cream).clickable(onClick = onOpenProfile),
                    contentAlignment = Alignment.Center,
                ) { NenaMascot(size = 46.dp) }
            }
        }

        fullRow {
            Box(Modifier.padding(top = 12.dp)) {
                NenaSearchField(
                    value = state.query,
                    onValueChange = { viewModel.onIntent(HomeIntent.QueryChanged(it)) },
                    placeholder = "Buscar receita, ingrediente...",
                )
            }
        }

        fullRow {
            Row(
                Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()).padding(top = 12.dp, bottom = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(9.dp),
            ) {
                state.categories.forEach { cat ->
                    NenaChip(cat, selected = state.selectedCategory == cat, onClick = { viewModel.onIntent(HomeIntent.CategorySelected(cat)) })
                }
            }
        }

        items(state.visibleRecipes, key = { it.id }) { recipe ->
            RecipeCard(
                recipe = recipe,
                onClick = { onOpenRecipe(recipe) },
                onToggleFavorite = { viewModel.onIntent(HomeIntent.ToggleFavorite(recipe)) },
            )
        }

        if (state.visibleRecipes.isEmpty()) {
            fullRow {
                Text(
                    "Nenhuma receita em \"${state.selectedCategory}\" ainda.",
                    modifier = Modifier.fillMaxWidth().padding(vertical = 40.dp),
                    color = NenaColors.Ink2, fontWeight = FontWeight.SemiBold, textAlign = TextAlign.Center,
                )
            }
        }
    }
}

/** Item que ocupa a largura inteira da grade (cabeçalhos/seções). */
private fun LazyGridScope.fullRow(content: @Composable () -> Unit) =
    item(span = { GridItemSpan(maxLineSpan) }) { content() }
