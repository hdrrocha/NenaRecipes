package com.nena.recipes.ui.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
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
import com.nena.recipes.ui.components.NenaButton
import com.nena.recipes.ui.components.NenaPasswordField
import com.nena.recipes.ui.components.NenaTextField
import com.nena.recipes.ui.components.NenaTopBar
import com.nena.recipes.ui.icons.NenaIcons
import com.nena.recipes.ui.mascot.NenaMascot
import com.nena.recipes.ui.theme.DisplayFamily
import com.nena.recipes.ui.theme.NenaColors
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun SignupScreen(
    onSignedUp: () -> Unit,
    onBack: () -> Unit,
    viewModel: AuthViewModel = koinViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    Column(Modifier.fillMaxSize().background(NenaColors.Screen)) {
        NenaTopBar(title = "Criar conta", onBack = onBack)
        Column(
            Modifier.fillMaxWidth().verticalScroll(rememberScrollState()).padding(start = 26.dp, end = 26.dp, bottom = 30.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                "Bem-vindo à cozinha! Vamos criar seu cantinho de receitas.",
                modifier = Modifier.padding(top = 4.dp, bottom = 18.dp),
                color = NenaColors.Ink2, fontWeight = FontWeight.SemiBold, fontSize = 14.5.sp, textAlign = TextAlign.Center,
            )

            // avatar de upload
            Box(contentAlignment = Alignment.BottomEnd) {
                Box(
                    Modifier.size(104.dp).clip(CircleShape).background(NenaColors.BrandTint)
                        .border(2.dp, NenaColors.BrandDeep, CircleShape),
                    contentAlignment = Alignment.Center,
                ) { NenaMascot(size = 92.dp) }
                Box(
                    Modifier.size(34.dp).clip(CircleShape).background(NenaColors.Brand)
                        .border(3.dp, NenaColors.Screen, CircleShape),
                    contentAlignment = Alignment.Center,
                ) { Icon(NenaIcons.Camera, "Adicionar foto", tint = NenaColors.OnBrand, modifier = Modifier.size(17.dp)) }
            }
            Text(
                "Foto de perfil (opcional)",
                modifier = Modifier.padding(top = 8.dp, bottom = 22.dp),
                color = NenaColors.Ink3, fontWeight = FontWeight.SemiBold, fontSize = 12.5.sp,
            )

            Column(Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                NenaTextField(state.name, { viewModel.onIntent(AuthIntent.NameChanged(it)) }, "Como podemos te chamar?", label = "Nome", leadingIcon = NenaIcons.User)
                NenaTextField(state.email, { viewModel.onIntent(AuthIntent.EmailChanged(it)) }, "voce@email.com", label = "E-mail", leadingIcon = NenaIcons.Mail)
                NenaPasswordField(state.password, { viewModel.onIntent(AuthIntent.PasswordChanged(it)) }, "crie uma senha", label = "Senha")
                NenaButton("Criar conta", onClick = onSignedUp, enabled = state.canSignup, modifier = Modifier.padding(top = 6.dp))
            }

            Row(Modifier.padding(top = 20.dp), horizontalArrangement = Arrangement.Center) {
                Text("Já tem conta? ", color = NenaColors.Ink2, fontWeight = FontWeight.SemiBold, fontSize = 14.5.sp)
                Text(
                    "Entrar",
                    modifier = Modifier.clickable(onClick = onBack),
                    color = NenaColors.HoneyStrong, fontFamily = DisplayFamily, fontWeight = FontWeight.ExtraBold, fontSize = 14.5.sp,
                )
            }
        }
    }
}
