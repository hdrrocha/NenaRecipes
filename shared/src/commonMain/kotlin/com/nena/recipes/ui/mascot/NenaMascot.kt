package com.nena.recipes.ui.mascot

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.scale
import androidx.compose.ui.graphics.vector.PathParser
import androidx.compose.ui.unit.Dp

/**
 * Mascote da Nena — uma vovó cozinheira construída com formas geométricas suaves.
 * Tradução fiel do SVG do protótipo (Mascot.jsx, viewBox 0 0 200 200) para Canvas.
 */
@Composable
fun NenaMascot(
    size: Dp,
    modifier: Modifier = Modifier,
    halo: Boolean = false,
    haloColor: Color = Color(0xFFFCE3CD),
) {
    Canvas(modifier = modifier.size(size)) {
        val s = this.size.minDimension / 200f
        scale(s, s, pivot = Offset.Zero) {
            drawMascot(halo, haloColor)
        }
    }
}

private fun DrawScope.drawMascot(halo: Boolean, haloColor: Color) {
    val terra = Color(0xFFC8714C)
    val apronWhite = Color(0xFFFFFBF5)
    val apronShade = Color(0xFFFBE2CB)
    val collar = Color(0xFFB45F3D)
    val skin = Color(0xFFCB9460)
    val hair = Color(0xFFF1EDE3)
    val hairShade = Color(0xFFE4DECF)
    val pearl = Color(0xFFFBF6EE)
    val cheek = Color(0xFFD98A5E)
    val glass = Color(0xFF4A2E1A)
    val eye = Color(0xFF3A2412)
    val nose = Color(0xFFA06A3E)
    val mouth = Color(0xFF6E4426)

    if (halo) circle(haloColor, 100f, 100f, 96f)

    // ombros / vestido + avental + colarinho
    fill(terra, "M40 200c0-32 27-52 60-52s60 20 60 52H40z")
    fill(apronWhite, "M74 158c0-6 5-10 11-10h30c6 0 11 4 11 10v42H74v-42z")
    fill(apronShade, "M74 158c0-6 5-10 11-10h30c6 0 11 4 11 10v6H74v-6z")
    roundRect(apronShade, 86f, 176f, 28f, 16f, 5f) // bolso do avental
    fill(collar, "M82 150l18 12 18-12-6 14h-24l-6-14z")

    // pescoço
    roundRect(skin, 90f, 130f, 20f, 22f, 9f)

    // afro grisalho (atrás do rosto) — duas camadas de círculos
    for ((cx, cy, r) in HAIR_BACK) circle(hair, cx, cy, r)
    for ((cx, cy, r) in HAIR_FRONT) circle(hairShade, cx, cy, r)

    // rosto
    circle(skin, 100f, 92f, 44f)

    // brincos de pérola
    circle(pearl, 60f, 116f, 3.6f)
    circle(pearl, 140f, 116f, 3.6f)

    // bochechas
    circle(cheek, 74f, 104f, 9f, alpha = 0.45f)
    circle(cheek, 126f, 104f, 9f, alpha = 0.45f)

    // óculos
    strokeRect(glass, 68f, 82f, 26f, 22f, 11f, width = 3f)
    strokeRect(glass, 106f, 82f, 26f, 22f, 11f, width = 3f)
    stroke(glass, "M94 92h12", width = 3f)

    // olhos felizes + nariz + sorriso
    stroke(eye, "M75 94c2.5 3 9 3 11.5 0", width = 3f)
    stroke(eye, "M113 94c2.5 3 9 3 11.5 0", width = 3f)
    stroke(nose, "M98 106c1.5 2 3 2 4.5 0", width = 2.5f)
    stroke(mouth, "M88 116c4 7 20 7 24 0", width = 3.4f)
}

// ----- helpers de desenho -----

private fun DrawScope.circle(color: Color, cx: Float, cy: Float, r: Float, alpha: Float = 1f) =
    drawCircle(color = color, radius = r, center = Offset(cx, cy), alpha = alpha)

private fun DrawScope.roundRect(color: Color, x: Float, y: Float, w: Float, h: Float, r: Float) =
    drawRoundRect(color, topLeft = Offset(x, y), size = Size(w, h), cornerRadius = CornerRadius(r, r))

private fun DrawScope.strokeRect(color: Color, x: Float, y: Float, w: Float, h: Float, r: Float, width: Float) =
    drawRoundRect(color, topLeft = Offset(x, y), size = Size(w, h), cornerRadius = CornerRadius(r, r), style = Stroke(width = width))

private fun svgPath(d: String): Path = PathParser().parsePathString(d).toPath()

private fun DrawScope.fill(color: Color, d: String) = drawPath(svgPath(d), color)

private fun DrawScope.stroke(color: Color, d: String, width: Float) =
    drawPath(svgPath(d), color, style = Stroke(width = width, cap = StrokeCap.Round, join = StrokeJoin.Round))

private val HAIR_BACK = listOf(
    Triple(100f, 58f, 58f), Triple(58f, 38f, 25f), Triple(100f, 24f, 29f), Triple(142f, 38f, 25f),
    Triple(40f, 64f, 22f), Triple(160f, 64f, 22f), Triple(44f, 96f, 18f), Triple(156f, 96f, 18f),
)
private val HAIR_FRONT = listOf(
    Triple(70f, 30f, 11f), Triple(130f, 30f, 11f), Triple(42f, 48f, 10f),
    Triple(158f, 48f, 10f), Triple(100f, 18f, 10f),
)
