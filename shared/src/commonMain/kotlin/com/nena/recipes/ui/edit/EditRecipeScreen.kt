package com.nena.recipes.ui.edit

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.nena.recipes.ui.components.NenaButton
import com.nena.recipes.ui.components.NenaButtonVariant
import com.nena.recipes.ui.components.NenaChip
import com.nena.recipes.ui.components.NenaTextArea
import com.nena.recipes.ui.components.NenaTextField
import com.nena.recipes.ui.components.NenaTopBar
import com.nena.recipes.ui.components.RecipeImagePlaceholder
import com.nena.recipes.ui.components.UploadTile
import com.nena.recipes.ui.icons.NenaIcons
import com.nena.recipes.ui.theme.NenaColors
import com.nena.recipes.ui.theme.NenaShape
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun EditRecipeScreen(
    onCancel: () -> Unit,
    onSaved: (String) -> Unit,
    viewModel: EditRecipeViewModel = koinViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.effects.collect { effect ->
            when (effect) { is EditRecipeEffect.Saved -> onSaved(effect.recipeId) }
        }
    }

    Column(Modifier.fillMaxSize().background(NenaColors.Screen)) {
        NenaTopBar(title = if (state.isEditing) "Editar receita" else "Nova receita", onBack = onCancel)

        Column(
            Modifier.weight(1f).fillMaxWidth().verticalScroll(rememberScrollState()).padding(start = 22.dp, end = 22.dp, top = 10.dp, bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp),
        ) {
            // foto
            if (state.imagePath == null) {
                UploadTile(onClick = { viewModel.onIntent(EditRecipeIntent.ToggleSamplePhoto) })
            } else {
                Box(
                    Modifier.fillMaxWidth().height(200.dp).clip(NenaShape.lg)
                        .clickable { viewModel.onIntent(EditRecipeIntent.ToggleSamplePhoto) },
                ) { RecipeImagePlaceholder(Modifier.fillMaxSize()) }
            }

            NenaTextField(state.title, { viewModel.onIntent(EditRecipeIntent.TitleChanged(it)) }, "Ex: Bolo de fubá da vovó", label = "Título da receita")

            Column {
                Text("Categoria", color = NenaColors.Ink2, fontWeight = FontWeight.SemiBold, fontSize = 13.5.sp, modifier = Modifier.padding(start = 4.dp, bottom = 7.dp))
                Row(
                    Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(9.dp),
                ) {
                    state.categories.forEach { cat ->
                        NenaChip(cat, selected = state.category == cat, onClick = { viewModel.onIntent(EditRecipeIntent.CategorySelected(cat)) })
                    }
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                NenaTextField(state.time, { viewModel.onIntent(EditRecipeIntent.TimeChanged(it)) }, "40 min", label = "Tempo", leadingIcon = NenaIcons.Clock, modifier = Modifier.weight(1f))
                NenaTextField(state.serves, { viewModel.onIntent(EditRecipeIntent.ServesChanged(it)) }, "6", label = "Porções", leadingIcon = NenaIcons.Serving, modifier = Modifier.weight(1f))
            }

            NenaTextArea(
                value = state.description,
                onValueChange = { viewModel.onIntent(EditRecipeIntent.DescriptionChanged(it)) },
                placeholder = "Comece pelos ingredientes e vá contando o passo a passo do seu jeitinho...",
                label = "Descrição & modo de preparo",
                hint = "conte a história e o passo a passo",
                minHeight = 150,
            )
        }

        // ações fixas
        Row(
            Modifier.fillMaxWidth().background(NenaColors.Screen).navigationBarsPadding().padding(horizontal = 22.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            NenaButton("Cancelar", onClick = onCancel, variant = NenaButtonVariant.Soft, modifier = Modifier.weight(0.4f))
            NenaButton("Salvar", onClick = { viewModel.onIntent(EditRecipeIntent.Save) }, leadingIcon = NenaIcons.Check, modifier = Modifier.weight(0.6f))
        }
    }
}
