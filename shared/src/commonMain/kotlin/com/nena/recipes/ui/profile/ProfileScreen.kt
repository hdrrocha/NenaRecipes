package com.nena.recipes.ui.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.nena.recipes.ui.components.ConfirmDialog
import com.nena.recipes.ui.components.ListRow
import com.nena.recipes.ui.components.NenaButton
import com.nena.recipes.ui.components.NenaButtonVariant
import com.nena.recipes.ui.components.NenaTopBar
import com.nena.recipes.ui.icons.NenaIcons
import com.nena.recipes.ui.mascot.NenaMascot
import com.nena.recipes.ui.theme.DisplayFamily
import com.nena.recipes.ui.theme.NenaColors
import com.nena.recipes.ui.theme.NenaShape
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun ProfileScreen(
    onLogout: () -> Unit,
    contentPadding: PaddingValues,
    viewModel: ProfileViewModel = koinViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    var confirmDelete by remember { mutableStateOf(false) }

    Column(Modifier.fillMaxSize().background(NenaColors.Screen)) {
        NenaTopBar(title = "Perfil")
        Column(
            Modifier.fillMaxWidth().verticalScroll(rememberScrollState())
                .padding(start = 22.dp, end = 22.dp, bottom = contentPadding.calculateBottomPadding() + 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            // identidade
            Box(contentAlignment = Alignment.BottomEnd, modifier = Modifier.padding(top = 8.dp)) {
                Box(
                    Modifier.size(110.dp).clip(CircleShape).background(NenaColors.Cream),
                    contentAlignment = Alignment.Center,
                ) { NenaMascot(size = 98.dp) }
                Box(
                    Modifier.size(34.dp).clip(CircleShape).background(NenaColors.Brand).border(3.dp, NenaColors.Screen, CircleShape),
                    contentAlignment = Alignment.Center,
                ) { Icon(NenaIcons.Camera, "Alterar foto", tint = NenaColors.OnBrand, modifier = Modifier.size(16.dp)) }
            }
            Text(state.user.fullName, modifier = Modifier.padding(top = 14.dp), color = NenaColors.Ink, fontFamily = DisplayFamily, fontWeight = FontWeight.Bold, fontSize = 22.sp)
            Text(state.user.email, modifier = Modifier.padding(top = 2.dp), color = NenaColors.Ink2, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)

            Row(Modifier.padding(top = 18.dp), horizontalArrangement = Arrangement.spacedBy(28.dp), verticalAlignment = Alignment.CenterVertically) {
                Stat(state.recipeCount, "receitas")
                Box(Modifier.width(1.dp).height(34.dp).background(NenaColors.Line2))
                Stat(state.favoriteCount, "favoritas")
            }

            // lista de ajustes
            Column(
                Modifier.padding(top = 22.dp).fillMaxWidth().clip(NenaShape.lg).background(NenaColors.Card),
            ) {
                ListRow(NenaIcons.Camera, "Alterar foto", onClick = {})
                Box(Modifier.fillMaxWidth().height(1.dp).background(NenaColors.Line))
                ListRow(NenaIcons.Edit, "Alterar nome", onClick = {})
                Box(Modifier.fillMaxWidth().height(1.dp).background(NenaColors.Line))
                ListRow(NenaIcons.Lock, "Mudar senha", onClick = {})
            }

            NenaButton("Sair da conta", onClick = onLogout, variant = NenaButtonVariant.Outline, leadingIcon = NenaIcons.Logout, modifier = Modifier.padding(top = 18.dp))

            Text(
                "Excluir minha conta",
                modifier = Modifier.padding(top = 26.dp).clickable { confirmDelete = true }.padding(8.dp),
                color = NenaColors.Berry, fontWeight = FontWeight.Bold, fontSize = 13.5.sp,
            )
        }
    }

    if (confirmDelete) {
        ConfirmDialog(
            title = "Excluir sua conta?",
            body = "Todas as suas receitas e favoritos serão apagados para sempre. Tem certeza?",
            confirmLabel = "Excluir conta",
            onConfirm = { confirmDelete = false; onLogout() },
            onDismiss = { confirmDelete = false },
        )
    }
}

@Composable
private fun Stat(value: Int, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text("$value", color = NenaColors.Honey, fontFamily = DisplayFamily, fontWeight = FontWeight.Bold, fontSize = 22.sp)
        Text(label, color = NenaColors.Ink2, fontWeight = FontWeight.SemiBold, fontSize = 12.5.sp)
    }
}
