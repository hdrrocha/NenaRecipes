package com.nena.recipes.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nena.recipes.ui.icons.NenaIcons
import com.nena.recipes.ui.theme.DisplayFamily
import com.nena.recipes.ui.theme.NenaColors
import com.nena.recipes.ui.theme.NenaShape

@Composable
private fun FieldLabel(text: String) {
    Text(
        text = text,
        color = NenaColors.Ink2,
        fontFamily = DisplayFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 13.5.sp,
        modifier = Modifier.padding(start = 4.dp, bottom = 7.dp),
    )
}

/** Caixa de campo do design (.nfield-box) com borda que destaca no foco. */
@Composable
private fun FieldBox(
    focused: Boolean,
    modifier: Modifier = Modifier,
    minHeight: Int = 54,
    topAlign: Boolean = false,
    content: @Composable RowScope.() -> Unit,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .defaultMinSize(minHeight = minHeight.dp)
            .clip(NenaShape.md)
            .background(NenaColors.Card)
            .border(1.6.dp, if (focused) NenaColors.BrandDeep else NenaColors.Line2, NenaShape.md)
            .padding(horizontal = 16.dp, vertical = if (topAlign) 14.dp else 0.dp),
        verticalAlignment = if (topAlign) Alignment.Top else Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(11.dp),
    ) { content() }
}

@Composable
fun NenaTextField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    modifier: Modifier = Modifier,
    label: String? = null,
    leadingIcon: ImageVector? = null,
) {
    val interaction = remember { MutableInteractionSource() }
    val focused by interaction.collectIsFocusedAsState()
    Column(modifier) {
        if (label != null) FieldLabel(label)
        FieldBox(focused) {
            if (leadingIcon != null) {
                Icon(leadingIcon, contentDescription = null, tint = if (focused) NenaColors.Brand2 else NenaColors.Ink3, modifier = Modifier.size(20.dp))
            }
            Box(Modifier.weight(1f), contentAlignment = Alignment.CenterStart) {
                if (value.isEmpty()) PlaceholderText(placeholder)
                BasicTextField(
                    value = value,
                    onValueChange = onValueChange,
                    singleLine = true,
                    interactionSource = interaction,
                    textStyle = fieldTextStyle(),
                    cursorBrush = SolidColor(NenaColors.Brand2),
                    modifier = Modifier.fillMaxWidth(),
                )
            }
        }
    }
}

@Composable
fun NenaPasswordField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    modifier: Modifier = Modifier,
    label: String? = null,
) {
    val interaction = remember { MutableInteractionSource() }
    val focused by interaction.collectIsFocusedAsState()
    var visible by remember { mutableStateOf(false) }
    Column(modifier) {
        if (label != null) FieldLabel(label)
        FieldBox(focused) {
            Icon(NenaIcons.Lock, contentDescription = null, tint = if (focused) NenaColors.Brand2 else NenaColors.Ink3, modifier = Modifier.size(20.dp))
            Box(Modifier.weight(1f), contentAlignment = Alignment.CenterStart) {
                if (value.isEmpty()) PlaceholderText(placeholder)
                BasicTextField(
                    value = value,
                    onValueChange = onValueChange,
                    singleLine = true,
                    interactionSource = interaction,
                    textStyle = fieldTextStyle(),
                    cursorBrush = SolidColor(NenaColors.Brand2),
                    visualTransformation = if (visible) VisualTransformation.None else PasswordVisualTransformation(),
                    modifier = Modifier.fillMaxWidth(),
                )
            }
            Icon(
                if (visible) NenaIcons.EyeOff else NenaIcons.Eye,
                contentDescription = "Mostrar senha",
                tint = NenaColors.Ink3,
                modifier = Modifier.size(20.dp).clickable { visible = !visible },
            )
        }
    }
}

@Composable
fun NenaTextArea(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    modifier: Modifier = Modifier,
    label: String? = null,
    hint: String? = null,
    minHeight: Int = 130,
) {
    val interaction = remember { MutableInteractionSource() }
    val focused by interaction.collectIsFocusedAsState()
    Column(modifier) {
        if (label != null) {
            Row {
                FieldLabel(label)
                if (hint != null) Text("  ·  $hint", color = NenaColors.Ink3, fontFamily = DisplayFamily, fontWeight = FontWeight.Medium, fontSize = 13.5.sp, modifier = Modifier.padding(bottom = 7.dp))
            }
        }
        FieldBox(focused, minHeight = minHeight, topAlign = true) {
            Box(Modifier.weight(1f)) {
                if (value.isEmpty()) PlaceholderText(placeholder)
                BasicTextField(
                    value = value,
                    onValueChange = onValueChange,
                    interactionSource = interaction,
                    textStyle = fieldTextStyle().copy(lineHeight = 22.sp),
                    cursorBrush = SolidColor(NenaColors.Brand2),
                    modifier = Modifier.fillMaxWidth().height((minHeight - 28).dp),
                )
            }
        }
    }
}

/** Campo de busca (sem label) usado na home e na aba Buscar. */
@Composable
fun NenaSearchField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    modifier: Modifier = Modifier,
) {
    val interaction = remember { MutableInteractionSource() }
    val focused by interaction.collectIsFocusedAsState()
    FieldBox(focused, modifier = modifier) {
        Icon(NenaIcons.Search, contentDescription = null, tint = NenaColors.Ink3, modifier = Modifier.size(20.dp))
        Box(Modifier.weight(1f), contentAlignment = Alignment.CenterStart) {
            if (value.isEmpty()) PlaceholderText(placeholder)
            BasicTextField(
                value = value,
                onValueChange = onValueChange,
                singleLine = true,
                interactionSource = interaction,
                textStyle = fieldTextStyle(),
                cursorBrush = SolidColor(NenaColors.Brand2),
                modifier = Modifier.fillMaxWidth(),
            )
        }
    }
}

/** Chip de categoria (.nchip). */
@Composable
fun NenaChip(text: String, selected: Boolean, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .clip(NenaShape.pill)
            .background(if (selected) NenaColors.Brand else NenaColors.Card)
            .border(1.6.dp, if (selected) NenaColors.Brand else NenaColors.Line2, NenaShape.pill)
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 9.dp),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = text,
            color = if (selected) NenaColors.OnBrand else NenaColors.Ink2,
            fontFamily = DisplayFamily,
            fontWeight = FontWeight.SemiBold,
            fontSize = 13.5.sp,
        )
    }
}

@Composable
private fun PlaceholderText(text: String) =
    Text(text, color = NenaColors.Ink3, style = fieldTextStyle())

@Composable
private fun fieldTextStyle(): TextStyle =
    LocalTextStyle.current.copy(color = NenaColors.Ink, fontSize = 16.sp, fontWeight = FontWeight.Medium)
