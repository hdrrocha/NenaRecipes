package com.nena.recipes.ui.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nena.recipes.ui.components.NenaButton
import com.nena.recipes.ui.icons.NenaIcons
import com.nena.recipes.ui.mascot.NenaMascot
import com.nena.recipes.ui.theme.DisplayFamily
import com.nena.recipes.ui.theme.NenaColors

/** Estado vazio da Home — convida o usuário a adicionar a primeira receita. */
@Composable
fun EmptyState(
    userName: String,
    onAddRecipe: () -> Unit,
    contentPadding: PaddingValues,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier
            .fillMaxSize()
            .background(NenaColors.Screen)
            .padding(bottom = contentPadding.calculateBottomPadding()),
    ) {
        Text(
            "Oi, $userName!",
            modifier = Modifier.padding(start = 22.dp, top = 52.dp),
            color = NenaColors.Ink2, fontWeight = FontWeight.Bold, fontSize = 14.5.sp,
        )
        Column(
            Modifier.fillMaxWidth().weight(1f).padding(horizontal = 38.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            Box(
                Modifier.size(180.dp).clip(CircleShape).background(NenaColors.BrandTint),
                contentAlignment = Alignment.Center,
            ) {
                NenaMascot(size = 156.dp)
                Icon(NenaIcons.Sparkle, null, tint = NenaColors.BrandDeep, modifier = Modifier.align(Alignment.TopEnd).padding(top = 6.dp, end = 8.dp).size(26.dp))
                Icon(NenaIcons.Sparkle, null, tint = NenaColors.OrangeSoft, modifier = Modifier.align(Alignment.BottomStart).padding(bottom = 16.dp).size(16.dp))
            }
            Text(
                "Vamos começar a cozinhar?",
                modifier = Modifier.padding(top = 18.dp),
                color = NenaColors.Ink, fontFamily = DisplayFamily, fontWeight = FontWeight.Bold, fontSize = 24.sp, textAlign = TextAlign.Center,
            )
            Text(
                "Sua primeira receita vai ficar deliciosa. Guarde aqui os pratos que aquecem a sua casa.",
                modifier = Modifier.padding(top = 8.dp, bottom = 22.dp).widthIn(max = 260.dp),
                color = NenaColors.Ink2, fontWeight = FontWeight.SemiBold, fontSize = 15.sp, lineHeight = 22.sp, textAlign = TextAlign.Center,
            )
            NenaButton("Adicionar receita", onClick = onAddRecipe, leadingIcon = NenaIcons.Plus, modifier = Modifier.widthIn(max = 240.dp))
        }
    }
}
