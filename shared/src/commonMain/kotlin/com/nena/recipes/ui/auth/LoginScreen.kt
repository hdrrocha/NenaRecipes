package com.nena.recipes.ui.auth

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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.nena.recipes.ui.components.NenaButton
import com.nena.recipes.ui.components.NenaButtonVariant
import com.nena.recipes.ui.components.NenaPasswordField
import com.nena.recipes.ui.components.NenaTextField
import com.nena.recipes.ui.icons.NenaIcons
import com.nena.recipes.ui.mascot.NenaMascot
import com.nena.recipes.ui.theme.DisplayFamily
import com.nena.recipes.ui.theme.NenaColors
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun LoginScreen(
    onLoggedIn: () -> Unit,
    onSignup: () -> Unit,
    viewModel: AuthViewModel = koinViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    Column(
        Modifier
            .fillMaxSize()
            .background(NenaColors.Screen)
            .verticalScroll(rememberScrollState()),
    ) {
        // ===== cabeçalho amarelo com ilustração =====
        Column(
            Modifier
                .fillMaxWidth()
                .background(Brush.verticalGradient(listOf(NenaColors.BrandHead2, NenaColors.Brand)))
                .padding(start = 26.dp, end = 26.dp, top = 68.dp, bottom = 30.dp),
        ) {
            Text("Nena", color = NenaColors.Ink, fontFamily = DisplayFamily, fontWeight = FontWeight.Bold, fontSize = 44.sp, lineHeight = 44.sp)
            Text(
                "as receitas da família, sempre à mão",
                modifier = Modifier.padding(top = 8.dp).width(220.dp),
                color = NenaColors.Terra600, fontFamily = DisplayFamily, fontWeight = FontWeight.Bold, fontSize = 14.5.sp, lineHeight = 19.sp,
            )
            Box(Modifier.fillMaxWidth().padding(top = 14.dp), contentAlignment = Alignment.Center) {
                NenaMascot(size = 168.dp, halo = true)
            }
        }

        // ===== formulário branco =====
        Column(
            Modifier.fillMaxWidth().padding(start = 26.dp, end = 26.dp, top = 22.dp, bottom = 30.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            NenaTextField(
                value = state.email,
                onValueChange = { viewModel.onIntent(AuthIntent.EmailChanged(it)) },
                placeholder = "voce@email.com",
                label = "E-mail",
                leadingIcon = NenaIcons.Mail,
            )
            Column {
                NenaPasswordField(
                    value = state.password,
                    onValueChange = { viewModel.onIntent(AuthIntent.PasswordChanged(it)) },
                    placeholder = "••••••••",
                    label = "Senha",
                )
                Text(
                    "Esqueci a senha",
                    modifier = Modifier.align(Alignment.End).padding(top = 10.dp, end = 4.dp).clickable(onClick = onLoggedIn),
                    color = NenaColors.Ink2, fontFamily = DisplayFamily, fontWeight = FontWeight.Bold, fontSize = 13.5.sp,
                )
            }
            NenaButton("Entrar", onClick = onLoggedIn, enabled = state.canLogin)

            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Box(Modifier.weight(1f).height(1.dp).background(NenaColors.Line2))
                Text("ou", color = NenaColors.Ink3, fontFamily = DisplayFamily, fontWeight = FontWeight.Bold, fontSize = 12.5.sp)
                Box(Modifier.weight(1f).height(1.dp).background(NenaColors.Line2))
            }

            NenaButton("Entrar com Google", onClick = onLoggedIn, variant = NenaButtonVariant.Outline)

            Row(
                Modifier.fillMaxWidth().padding(top = 4.dp),
                horizontalArrangement = Arrangement.Center,
            ) {
                Text("Ainda não tem conta? ", color = NenaColors.Ink2, fontWeight = FontWeight.SemiBold, fontSize = 14.5.sp)
                Text(
                    "Criar conta",
                    modifier = Modifier.clickable(onClick = onSignup),
                    color = NenaColors.HoneyStrong, fontFamily = DisplayFamily, fontWeight = FontWeight.ExtraBold, fontSize = 14.5.sp,
                )
            }
            Spacer(Modifier.height(0.dp))
        }
    }
}
