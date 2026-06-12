package com.nena.recipes.ui.theme

import androidx.compose.ui.graphics.Color

/**
 * Nena — paleta quente (creme + dourado mel). Valores espelham os design tokens
 * de tokens.css. Usada diretamente nas telas (cores fora do esquema Material).
 */
object NenaColors {
    // superfícies
    val Bg = Color(0xFFF3E4D3)        // creme quente atrás das telas
    val Bg2 = Color(0xFFEAD7C2)
    val Screen = Color(0xFFFFFBF5)    // fundo do app (branco quente)
    val Card = Color(0xFFFFFFFF)
    val Cream = Color(0xFFFBEFCB)     // mel — superfícies de acento
    val Peach = Color(0xFFF8E0A4)
    val PeachDeep = Color(0xFFEFCB78)

    // marca (dourado)
    val Brand = Color(0xFFF7C62F)     // PRIMÁRIA
    val Brand2 = Color(0xFFF0B81C)    // hover
    val BrandDeep = Color(0xFFE0A50C)
    val BrandTint = Color(0xFFFEF4D2) // wash de preenchimento
    val BrandHead2 = Color(0xFFFAD253)
    val OnBrand = Color(0xFFFFFFFF)
    val Honey = Color(0xFFB5821C)     // texto/ícone de destaque
    val HoneyStrong = Color(0xFF946913)

    // acentos
    val Terra = Color(0xFFC8714C)
    val Terra600 = Color(0xFFA8612F)
    val Orange = Color(0xFFEE9F5A)
    val OrangeSoft = Color(0xFFF8CD9E)
    val Sage = Color(0xFF8FA585)
    val Berry = Color(0xFFC45D6B)     // excluir / corações

    // tinta (texto)
    val Ink = Color(0xFF4A3324)       // primário (espresso)
    val Ink2 = Color(0xFF8A6E58)      // secundário
    val Ink3 = Color(0xFFB49C87)      // terciário / placeholder
    val Line = Color(0xFFF0E3D3)
    val Line2 = Color(0xFFE7D6C2)

    // tons de apoio do mascote / ilustração
    val Skin = Color(0xFFCB9460)
    val SkinDeep = Color(0xFFB07A48)
    val Hair = Color(0xFFF1EDE3)
    val HairShade = Color(0xFFE4DECF)
    val GlassFrame = Color(0xFF4A2E1A)
}
