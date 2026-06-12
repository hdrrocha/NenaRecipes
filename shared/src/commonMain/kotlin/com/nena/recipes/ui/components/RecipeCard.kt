package com.nena.recipes.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nena.recipes.domain.model.Recipe
import com.nena.recipes.ui.icons.NenaIcons
import com.nena.recipes.ui.theme.DisplayFamily
import com.nena.recipes.ui.theme.NenaColors
import com.nena.recipes.ui.theme.NenaShape

/**
 * Cartão de receita (.rcard) da grade. Sem carregador de imagem remoto: o protótipo
 * usa fotos da web, mas offline-first mostramos um placeholder quente (pêssego/mel)
 * com o mesmo layout (selo de tempo + botão de favoritar).
 */
@Composable
fun RecipeCard(
    recipe: Recipe,
    onClick: () -> Unit,
    onToggleFavorite: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(NenaShape.card)
            .background(NenaColors.Card)
            .clickable(onClick = onClick),
    ) {
        Box(
            Modifier
                .fillMaxWidth()
                .aspectRatio(1f / 0.86f),
        ) {
            RecipeImagePlaceholder(Modifier.fillMaxSize())

            // favoritar
            Box(
                Modifier
                    .align(Alignment.TopEnd)
                    .padding(10.dp)
                    .size(34.dp)
                    .clip(CircleShape)
                    .background(NenaColors.Screen.copy(alpha = 0.92f))
                    .clickable(onClick = onToggleFavorite),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    if (recipe.isFavorite) NenaIcons.HeartFill else NenaIcons.Heart,
                    contentDescription = if (recipe.isFavorite) "Remover dos favoritos" else "Favoritar",
                    tint = if (recipe.isFavorite) NenaColors.Berry else NenaColors.Ink2,
                    modifier = Modifier.size(18.dp),
                )
            }

            // selo de tempo
            Row(
                Modifier
                    .align(Alignment.BottomStart)
                    .padding(10.dp)
                    .clip(NenaShape.pill)
                    .background(NenaColors.Screen.copy(alpha = 0.92f))
                    .padding(horizontal = 10.dp, vertical = 5.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(5.dp),
            ) {
                Icon(NenaIcons.Clock, null, tint = NenaColors.HoneyStrong, modifier = Modifier.size(13.dp))
                Text(recipe.time, color = NenaColors.HoneyStrong, fontFamily = DisplayFamily, fontWeight = FontWeight.Bold, fontSize = 11.5.sp)
            }
        }
        Column(Modifier.padding(start = 13.dp, end = 13.dp, top = 12.dp, bottom = 15.dp)) {
            Text(recipe.title, color = NenaColors.Ink, fontFamily = DisplayFamily, fontWeight = FontWeight.Bold, fontSize = 15.5.sp, lineHeight = 19.sp)
            Text(recipe.category, color = NenaColors.Ink2, fontWeight = FontWeight.SemiBold, fontSize = 12.5.sp, modifier = Modifier.padding(top = 5.dp))
        }
    }
}

/** Placeholder de imagem (gradiente pêssego→mel) com um ícone discreto. */
@Composable
fun RecipeImagePlaceholder(modifier: Modifier = Modifier, rounded: Boolean = false) {
    Box(
        modifier
            .then(if (rounded) Modifier.clip(RoundedCornerShape(0.dp)) else Modifier)
            .background(Brush.linearGradient(listOf(NenaColors.Peach, NenaColors.OrangeSoft))),
        contentAlignment = Alignment.Center,
    ) {
        Icon(NenaIcons.Image, null, tint = NenaColors.OnBrand.copy(alpha = 0.55f), modifier = Modifier.size(40.dp))
    }
}
