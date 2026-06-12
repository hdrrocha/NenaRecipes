package com.nena.recipes.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nena.recipes.ui.icons.NenaIcons
import com.nena.recipes.ui.theme.DisplayFamily
import com.nena.recipes.ui.theme.NenaColors
import com.nena.recipes.ui.theme.NenaShape

/** Cartão de meta-info (tempo/rende) usado na tela de detalhe. */
@Composable
fun Meta(icon: ImageVector, label: String, value: String, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .clip(NenaShape.md)
            .background(NenaColors.Card)
            .border(1.dp, NenaColors.Line, NenaShape.md)
            .padding(horizontal = 14.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(11.dp),
    ) {
        Icon(icon, null, tint = NenaColors.Honey, modifier = Modifier.size(18.dp))
        Column {
            Text(label, color = NenaColors.Ink3, fontWeight = FontWeight.Bold, fontSize = 11.5.sp)
            Text(value, color = NenaColors.Ink, fontFamily = DisplayFamily, fontWeight = FontWeight.Bold, fontSize = 15.sp)
        }
    }
}

/** Linha de lista (.lrow) usada no perfil. */
@Composable
fun ListRow(icon: ImageVector, label: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 15.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        Box(
            Modifier.size(40.dp).clip(RoundedCornerShape(13.dp)).background(NenaColors.Cream),
            contentAlignment = Alignment.Center,
        ) {
            Icon(icon, null, tint = NenaColors.HoneyStrong, modifier = Modifier.size(21.dp))
        }
        Text(label, modifier = Modifier.weight(1f), color = NenaColors.Ink, fontFamily = DisplayFamily, fontWeight = FontWeight.Bold, fontSize = 15.5.sp)
        Icon(NenaIcons.Chev, null, tint = NenaColors.Ink3, modifier = Modifier.size(20.dp))
    }
}

/** Tile de upload de foto (.uploadtile) — usado na tela de nova/editar receita. */
@Composable
fun UploadTile(onClick: () -> Unit, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .height(184.dp)
            .clip(NenaShape.lg)
            .background(NenaColors.BrandTint)
            .border(2.dp, NenaColors.BrandDeep, NenaShape.lg)
            .clickable(onClick = onClick)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Box(
            Modifier.size(54.dp).clip(RoundedCornerShape(18.dp)).background(NenaColors.Card),
            contentAlignment = Alignment.Center,
        ) {
            Icon(NenaIcons.Image, null, tint = NenaColors.HoneyStrong, modifier = Modifier.size(26.dp))
        }
        Text("Adicionar foto", color = NenaColors.HoneyStrong, fontFamily = DisplayFamily, fontWeight = FontWeight.Bold, fontSize = 15.sp, modifier = Modifier.padding(top = 9.dp))
        Text("opcional · toque para escolher", color = NenaColors.Ink3, fontWeight = FontWeight.SemiBold, fontSize = 12.5.sp, modifier = Modifier.padding(top = 4.dp))
    }
}
