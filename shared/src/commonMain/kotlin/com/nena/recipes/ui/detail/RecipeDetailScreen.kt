package com.nena.recipes.ui.detail

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.nena.recipes.domain.model.Recipe
import com.nena.recipes.ui.components.ConfirmDialog
import com.nena.recipes.ui.components.Meta
import com.nena.recipes.ui.components.NenaIconButton
import com.nena.recipes.ui.components.RecipeImagePlaceholder
import com.nena.recipes.ui.icons.NenaIcons
import com.nena.recipes.ui.mascot.NenaMascot
import com.nena.recipes.ui.theme.DisplayFamily
import com.nena.recipes.ui.theme.NenaColors
import com.nena.recipes.ui.theme.NenaShape
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun RecipeDetailScreen(
    onBack: () -> Unit,
    onEdit: (String) -> Unit,
    viewModel: RecipeDetailViewModel = koinViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.effects.collect { effect ->
            when (effect) { RecipeDetailEffect.Deleted -> onBack() }
        }
    }

    val recipe = state.recipe
    Box(Modifier.fillMaxSize().background(NenaColors.Screen)) {
        if (recipe == null) {
            if (!state.isLoading) {
                Text("Receita não encontrada.", Modifier.align(Alignment.Center), color = NenaColors.Ink2, fontWeight = FontWeight.SemiBold)
            }
        } else {
            RecipeContent(
                recipe = recipe,
                onBack = onBack,
                onEdit = { onEdit(recipe.id) },
                onToggleFavorite = { viewModel.onIntent(RecipeDetailIntent.ToggleFavorite) },
                onDelete = { viewModel.onIntent(RecipeDetailIntent.Delete) },
            )
        }
    }
}

@Composable
private fun RecipeContent(
    recipe: Recipe,
    onBack: () -> Unit,
    onEdit: () -> Unit,
    onToggleFavorite: () -> Unit,
    onDelete: () -> Unit,
) {
    var menuOpen by remember { mutableStateOf(false) }
    var confirmOpen by remember { mutableStateOf(false) }

    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        // hero
        Box(Modifier.fillMaxWidth().height(320.dp)) {
            RecipeImagePlaceholder(Modifier.fillMaxSize())
            // gradiente para fundir no conteúdo
            Box(
                Modifier.fillMaxSize().background(
                    Brush.verticalGradient(
                        0f to NenaColors.Ink.copy(alpha = 0.28f),
                        0.26f to NenaColors.Ink.copy(alpha = 0f),
                        0.72f to NenaColors.Ink.copy(alpha = 0f),
                        1f to NenaColors.Screen,
                    ),
                ),
            )
            Row(
                Modifier.fillMaxWidth().statusBarsPadding().padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                NenaIconButton(NenaIcons.Back, "Voltar", onBack)
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    NenaIconButton(
                        if (recipe.isFavorite) NenaIcons.HeartFill else NenaIcons.Heart,
                        "Favoritar", onToggleFavorite,
                        tint = if (recipe.isFavorite) NenaColors.Berry else NenaColors.Ink,
                    )
                    Box {
                        NenaIconButton(NenaIcons.More, "Mais opções", { menuOpen = true })
                        DropdownMenu(expanded = menuOpen, onDismissRequest = { menuOpen = false }) {
                            DropdownMenuItem(
                                text = { Text("Editar receita", fontFamily = DisplayFamily, fontWeight = FontWeight.SemiBold) },
                                leadingIcon = { Icon(NenaIcons.Edit, null, tint = NenaColors.Ink) },
                                onClick = { menuOpen = false; onEdit() },
                            )
                            DropdownMenuItem(
                                text = { Text("Excluir receita", color = NenaColors.Berry, fontFamily = DisplayFamily, fontWeight = FontWeight.SemiBold) },
                                leadingIcon = { Icon(NenaIcons.Trash, null, tint = NenaColors.Berry) },
                                onClick = { menuOpen = false; confirmOpen = true },
                            )
                        }
                    }
                }
            }
        }

        // corpo
        Column(Modifier.fillMaxWidth().padding(start = 24.dp, end = 24.dp, bottom = 40.dp)) {
            Box(
                Modifier.clip(NenaShape.pill).background(NenaColors.Cream).padding(horizontal = 13.dp, vertical = 6.dp),
            ) {
                Text(recipe.category, color = NenaColors.HoneyStrong, fontFamily = DisplayFamily, fontWeight = FontWeight.Bold, fontSize = 12.5.sp)
            }
            Text(
                recipe.title,
                modifier = Modifier.padding(top = 12.dp, bottom = 14.dp),
                color = NenaColors.Ink, fontFamily = DisplayFamily, fontWeight = FontWeight.Bold, fontSize = 28.sp, lineHeight = 32.sp,
            )
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Meta(NenaIcons.Clock, "Tempo", recipe.time, Modifier.weight(1f))
                Meta(NenaIcons.Serving, "Rende", recipe.serves, Modifier.weight(1f))
            }
            Text(
                "Descrição",
                modifier = Modifier.padding(top = 22.dp, bottom = 10.dp),
                color = NenaColors.Ink, fontFamily = DisplayFamily, fontWeight = FontWeight.Bold, fontSize = 17.sp,
            )
            recipe.description.split("\n\n").forEachIndexed { i, paragraph ->
                Text(
                    paragraph,
                    modifier = Modifier.padding(top = if (i == 0) 0.dp else 14.dp),
                    color = NenaColors.Ink.copy(alpha = 0.82f), fontWeight = FontWeight.Medium, fontSize = 15.5.sp, lineHeight = 25.sp,
                )
            }

            // assinatura
            Row(
                Modifier.padding(top = 28.dp).fillMaxWidth().clip(NenaShape.lg).background(NenaColors.Cream).padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Box(Modifier.size(46.dp).clip(CircleShape).background(NenaColors.Screen), contentAlignment = Alignment.Center) {
                    NenaMascot(size = 42.dp)
                }
                Column {
                    Text("Feito com carinho", color = NenaColors.HoneyStrong, fontFamily = DisplayFamily, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    Text("da cozinha da Nena", color = NenaColors.Ink2, fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
                }
            }
            Spacer(Modifier.height(8.dp))
        }
    }

    if (confirmOpen) {
        ConfirmDialog(
            title = "Excluir esta receita?",
            body = "\"${recipe.title}\" será removida da sua cozinha. Essa ação não pode ser desfeita.",
            confirmLabel = "Excluir",
            onConfirm = { confirmOpen = false; onDelete() },
            onDismiss = { confirmOpen = false },
        )
    }
}
