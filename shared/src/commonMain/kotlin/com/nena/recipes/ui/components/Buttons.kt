package com.nena.recipes.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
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
import com.nena.recipes.ui.theme.DisplayFamily
import com.nena.recipes.ui.theme.NenaColors
import com.nena.recipes.ui.theme.NenaShape

enum class NenaButtonVariant { Primary, Soft, Outline, Ghost, Danger }

/**
 * Botão do design Nena (.nbtn). Cobre as variantes primary/soft/outline/ghost/danger
 * com a mesma assinatura — um único componente, vários estilos (SOLID/OCP).
 */
@Composable
fun NenaButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    variant: NenaButtonVariant = NenaButtonVariant.Primary,
    leadingIcon: ImageVector? = null,
    enabled: Boolean = true,
) {
    val container: Color
    val content: Color
    var border: BorderStroke? = null
    when (variant) {
        NenaButtonVariant.Primary -> { container = NenaColors.Brand; content = NenaColors.OnBrand }
        NenaButtonVariant.Soft -> { container = NenaColors.Cream; content = NenaColors.Ink }
        NenaButtonVariant.Outline -> { container = NenaColors.Card; content = NenaColors.Ink; border = BorderStroke(1.6.dp, NenaColors.Line2) }
        NenaButtonVariant.Ghost -> { container = Color.Transparent; content = NenaColors.Ink2 }
        NenaButtonVariant.Danger -> { container = NenaColors.Card; content = NenaColors.Berry; border = BorderStroke(1.6.dp, Color(0xFFF1D7D5)) }
    }

    Row(
        modifier = modifier
            .then(if (variant == NenaButtonVariant.Ghost) Modifier else Modifier.fillMaxWidth())
            .height(54.dp)
            .clip(NenaShape.pill)
            .background(if (enabled) container else container.copy(alpha = 0.5f))
            .then(border?.let { Modifier.border(it, NenaShape.pill) } ?: Modifier)
            .clickable(enabled = enabled, onClick = onClick)
            .padding(horizontal = 22.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (leadingIcon != null) {
            Icon(leadingIcon, contentDescription = null, tint = content, modifier = Modifier.size(20.dp).padding(end = 0.dp))
            androidx.compose.foundation.layout.Spacer(Modifier.size(10.dp))
        }
        Text(
            text = text,
            color = content,
            fontFamily = DisplayFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 16.5.sp,
            textAlign = TextAlign.Center,
        )
    }
}

/** Botão de ícone redondo das barras (.iconbtn). */
@Composable
fun NenaIconButton(
    icon: ImageVector,
    contentDescription: String?,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    tint: Color = NenaColors.Ink,
    bare: Boolean = false,
) {
    Box(
        modifier = modifier
            .size(44.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(if (bare) Color.Transparent else NenaColors.Card)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        Icon(icon, contentDescription = contentDescription, tint = tint, modifier = Modifier.size(22.dp))
    }
}

/** Botão flutuante (.fab). */
@Composable
fun NenaFab(
    icon: ImageVector,
    contentDescription: String?,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .size(60.dp)
            .clip(RoundedCornerShape(22.dp))
            .background(NenaColors.Brand)
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onClick,
            ),
        contentAlignment = Alignment.Center,
    ) {
        Icon(icon, contentDescription = contentDescription, tint = NenaColors.OnBrand, modifier = Modifier.size(27.dp))
    }
}
