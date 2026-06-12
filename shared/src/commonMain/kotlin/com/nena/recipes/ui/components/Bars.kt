package com.nena.recipes.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nena.recipes.ui.icons.NenaIcons
import com.nena.recipes.ui.theme.DisplayFamily
import com.nena.recipes.ui.theme.NenaColors

/** Barra superior do app (TopBar): título centralizado, voltar opcional, ação à direita. */
@Composable
fun NenaTopBar(
    title: String,
    modifier: Modifier = Modifier,
    onBack: (() -> Unit)? = null,
    actions: @Composable () -> Unit = {},
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(NenaColors.Screen)
            .statusBarsPadding()
            .padding(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(Modifier.size(44.dp), contentAlignment = Alignment.Center) {
            if (onBack != null) {
                NenaIconButton(NenaIcons.Back, "Voltar", onBack, bare = true)
            }
        }
        Text(
            text = title,
            modifier = Modifier.weight(1f),
            textAlign = TextAlign.Center,
            color = NenaColors.Ink,
            fontFamily = DisplayFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 18.5.sp,
        )
        Box(Modifier.size(44.dp), contentAlignment = Alignment.Center) { actions() }
    }
}

enum class NenaTab(val label: String, val on: ImageVector, val off: ImageVector) {
    Home("Início", NenaIcons.HomeFill, NenaIcons.Home),
    Search("Buscar", NenaIcons.Search, NenaIcons.Search),
    Favorites("Favoritos", NenaIcons.HeartFill, NenaIcons.Heart),
    Profile("Perfil", NenaIcons.UserFill, NenaIcons.User),
}

/** Navegação inferior flutuante (.fnav) — pílula aconchegante com aba ativa em dourado. */
@Composable
fun NenaBottomNav(
    selected: NenaTab,
    onSelect: (NenaTab) -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(30.dp))
            .background(NenaColors.Screen.copy(alpha = 0.96f))
            .padding(7.dp),
        horizontalArrangement = Arrangement.spacedBy(2.dp),
    ) {
        NenaTab.entries.forEach { tab ->
            val on = tab == selected
            Column(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(20.dp))
                    .background(if (on) NenaColors.Brand else Color.Transparent)
                    .clickable(
                        interactionSource = remember(tab) { MutableInteractionSource() },
                        indication = null,
                        onClick = { onSelect(tab) },
                    )
                    .padding(vertical = 10.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(3.dp),
            ) {
                Icon(
                    imageVector = if (on) tab.on else tab.off,
                    contentDescription = tab.label,
                    tint = if (on) NenaColors.OnBrand else NenaColors.Ink3,
                    modifier = Modifier.size(25.dp),
                )
                Text(
                    text = tab.label,
                    color = if (on) NenaColors.OnBrand else NenaColors.Ink3,
                    fontFamily = DisplayFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 10.5.sp,
                )
            }
        }
    }
}
