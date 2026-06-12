package com.nena.recipes.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.nena.recipes.ui.icons.NenaIcons
import com.nena.recipes.ui.theme.DisplayFamily
import com.nena.recipes.ui.theme.NenaColors
import com.nena.recipes.ui.theme.NenaShape

/** Diálogo de confirmação destrutiva (.dialog) — excluir receita / conta. */
@Composable
fun ConfirmDialog(
    title: String,
    body: String,
    confirmLabel: String,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit,
) {
    Dialog(onDismissRequest = onDismiss) {
        Column(
            modifier = Modifier
                .widthIn(max = 320.dp)
                .clip(NenaShape.lg)
                .background(NenaColors.Screen)
                .padding(horizontal = 22.dp, vertical = 26.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Box(
                Modifier.size(56.dp).clip(CircleShape).background(Color(0xFFFCE9E7)),
                contentAlignment = Alignment.Center,
            ) {
                Icon(NenaIcons.Trash, null, tint = NenaColors.Berry, modifier = Modifier.size(26.dp))
            }
            Text(
                title,
                modifier = Modifier.padding(top = 14.dp),
                color = NenaColors.Ink, fontFamily = DisplayFamily, fontWeight = FontWeight.Bold, fontSize = 19.sp, textAlign = TextAlign.Center,
            )
            Text(
                body,
                modifier = Modifier.padding(top = 8.dp),
                color = NenaColors.Ink2, fontWeight = FontWeight.Medium, fontSize = 14.5.sp, lineHeight = 21.sp, textAlign = TextAlign.Center,
            )
            Row(
                Modifier.fillMaxWidth().padding(top = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                NenaButton(text = "Cancelar", onClick = onDismiss, variant = NenaButtonVariant.Soft, modifier = Modifier.weight(1f))
                Box(
                    Modifier.weight(1f).clip(NenaShape.pill).background(NenaColors.Berry)
                        .clickable(onClick = onConfirm).padding(vertical = 16.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(confirmLabel, color = Color.White, fontFamily = DisplayFamily, fontWeight = FontWeight.Bold, fontSize = 16.5.sp)
                }
            }
        }
    }
}
