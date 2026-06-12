package com.nena.recipes.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

/** Raios de canto do design (tokens.css). */
object NenaShape {
    val card = RoundedCornerShape(28.dp)
    val lg = RoundedCornerShape(24.dp)
    val md = RoundedCornerShape(18.dp)
    val sm = RoundedCornerShape(14.dp)
    val pill = RoundedCornerShape(999.dp)
}

// Esquema Material alimentado pela paleta Nena. O app é claro (warm) — sem dark mode
// no protótipo; mantemos só o tema claro para fidelidade ao design.
private val NenaColorScheme = lightColorScheme(
    primary = NenaColors.Brand,
    onPrimary = NenaColors.OnBrand,
    secondary = NenaColors.Honey,
    onSecondary = NenaColors.OnBrand,
    tertiary = NenaColors.Terra,
    background = NenaColors.Screen,
    onBackground = NenaColors.Ink,
    surface = NenaColors.Card,
    onSurface = NenaColors.Ink,
    surfaceVariant = NenaColors.Cream,
    onSurfaceVariant = NenaColors.Ink2,
    outline = NenaColors.Line2,
    error = NenaColors.Berry,
)

@Composable
fun AppTheme(
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = NenaColorScheme,
        typography = AppTypography,
        content = content,
    )
}
