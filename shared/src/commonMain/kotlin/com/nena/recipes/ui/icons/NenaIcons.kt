package com.nena.recipes.ui.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.PathParser
import androidx.compose.ui.unit.dp

/**
 * Nena — conjunto de ícones (linha 1.8, cantos arredondados).
 *
 * Kotlin Multiplatform: funciona em Android, iOS e Web (Wasm/JS) via
 * Compose Multiplatform, sem configuração de recursos.
 *
 * Uso (a cor vem do tint do Icon, igual aos ícones do Material):
 *
 *     Icon(
 *         imageVector = NenaIcons.Home,
 *         contentDescription = "Início",
 *         tint = NenaColors.Honey,        // #B5821C
 *     )
 *
 * Variantes preenchidas terminam em "Fill" (HomeFill, HeartFill, UserFill).
 * O logo do Google foi omitido de propósito — use o asset oficial de marca.
 */
object NenaIcons {

    val Home: ImageVector by lazy(LazyThreadSafetyMode.NONE) {
        nenaIcon("Home") {
            stroke("M3.5 11.5 12 4l8.5 7.5M6 10v9.5h12V10")
        }
    }

    val HomeFill: ImageVector by lazy(LazyThreadSafetyMode.NONE) {
        nenaIcon("HomeFill") {
            fill("M11.3 3.2a1 1 0 0 1 1.4 0l8 7.1a1 1 0 0 1-.7 1.7H19v7.5a1.5 1.5 0 0 1-1.5 1.5H14v-5a2 2 0 0 0-4 0v5H6.5A1.5 1.5 0 0 1 5 19.5V12H4a1 1 0 0 1-.7-1.7l8-7.1Z")
        }
    }

    val Search: ImageVector by lazy(LazyThreadSafetyMode.NONE) {
        nenaIcon("Search") {
            stroke("M4.5 11a6.5 6.5 0 1 0 13 0a6.5 6.5 0 1 0 -13 0M20 20l-3.6-3.6")
        }
    }

    val Heart: ImageVector by lazy(LazyThreadSafetyMode.NONE) {
        nenaIcon("Heart") {
            stroke("M12 20s-7-4.4-9.2-9C1.3 8 2.8 4.8 6 4.8c2 0 3.2 1.2 4 2.4.8-1.2 2-2.4 4-2.4 3.2 0 4.7 3.2 3.2 6.2C19 15.6 12 20 12 20Z")
        }
    }

    val HeartFill: ImageVector by lazy(LazyThreadSafetyMode.NONE) {
        nenaIcon("HeartFill") {
            fill("M12 20.5S2.5 15.4 2.5 8.9C2.5 5.6 5 3.6 7.6 3.6c1.9 0 3.4 1 4.4 2.4 1-1.4 2.5-2.4 4.4-2.4 2.6 0 5.1 2 5.1 5.3 0 6.5-9.5 11.6-9.5 11.6Z")
        }
    }

    val User: ImageVector by lazy(LazyThreadSafetyMode.NONE) {
        nenaIcon("User") {
            stroke("M8.3 8.5a3.7 3.7 0 1 0 7.4 0a3.7 3.7 0 1 0 -7.4 0M5.5 20c.7-3.6 3.4-5.5 6.5-5.5s5.8 1.9 6.5 5.5")
        }
    }

    val UserFill: ImageVector by lazy(LazyThreadSafetyMode.NONE) {
        nenaIcon("UserFill") {
            fill("M8 8a4 4 0 1 0 8 0a4 4 0 1 0 -8 0M4.6 19.8C5.6 16 8.5 14 12 14s6.4 2 7.4 5.8a1 1 0 0 1-1 1.2H5.6a1 1 0 0 1-1-1.2Z")
        }
    }

    val Plus: ImageVector by lazy(LazyThreadSafetyMode.NONE) {
        nenaIcon("Plus", strokeWidth = 2.2f) {
            stroke("M12 5v14M5 12h14")
        }
    }

    val Back: ImageVector by lazy(LazyThreadSafetyMode.NONE) {
        nenaIcon("Back", strokeWidth = 2f) {
            stroke("M15 5l-7 7 7 7")
        }
    }

    val More: ImageVector by lazy(LazyThreadSafetyMode.NONE) {
        nenaIcon("More") {
            fill("M10.3 5a1.7 1.7 0 1 0 3.4 0a1.7 1.7 0 1 0 -3.4 0M10.3 12a1.7 1.7 0 1 0 3.4 0a1.7 1.7 0 1 0 -3.4 0M10.3 19a1.7 1.7 0 1 0 3.4 0a1.7 1.7 0 1 0 -3.4 0")
        }
    }

    val Camera: ImageVector by lazy(LazyThreadSafetyMode.NONE) {
        nenaIcon("Camera") {
            stroke("M4 8.5h3l1.3-2h7.4L17 8.5h3a1 1 0 0 1 1 1V18a1 1 0 0 1-1 1H4a1 1 0 0 1-1-1V9.5a1 1 0 0 1 1-1ZM8.8 13a3.2 3.2 0 1 0 6.4 0a3.2 3.2 0 1 0 -6.4 0")
        }
    }

    val Clock: ImageVector by lazy(LazyThreadSafetyMode.NONE) {
        nenaIcon("Clock") {
            stroke("M4 12a8 8 0 1 0 16 0a8 8 0 1 0 -16 0M12 7.5V12l3 2")
        }
    }

    val Serving: ImageVector by lazy(LazyThreadSafetyMode.NONE) {
        nenaIcon("Serving") {
            stroke("M4 12.5h16a8 8 0 0 1-16 0ZM11 4.5c0 1.2-1.4 1.6-1.4 3 0 .8.6 1.3.6 1.3M14.4 4.5c0 1.2-1.4 1.6-1.4 3 0 .8.6 1.3.6 1.3M3 20.5h18")
        }
    }

    val Edit: ImageVector by lazy(LazyThreadSafetyMode.NONE) {
        nenaIcon("Edit") {
            stroke("M14.5 5.5l4 4M4 20l1-4L16 5a1.4 1.4 0 0 1 2 0l1 1a1.4 1.4 0 0 1 0 2L8 19l-4 1Z")
        }
    }

    val Trash: ImageVector by lazy(LazyThreadSafetyMode.NONE) {
        nenaIcon("Trash") {
            stroke("M4.5 7h15M9 7V5.2A1.2 1.2 0 0 1 10.2 4h3.6A1.2 1.2 0 0 1 15 5.2V7M6.5 7l.8 12a1.5 1.5 0 0 0 1.5 1.4h6.4a1.5 1.5 0 0 0 1.5-1.4L18.5 7")
        }
    }

    val Lock: ImageVector by lazy(LazyThreadSafetyMode.NONE) {
        nenaIcon("Lock") {
            stroke("M7.4 10.5h9.2a2.4 2.4 0 0 1 2.4 2.4v5.2a2.4 2.4 0 0 1-2.4 2.4H7.4a2.4 2.4 0 0 1-2.4-2.4v-5.2a2.4 2.4 0 0 1 2.4-2.4ZM8 10.5V8a4 4 0 0 1 8 0v2.5")
        }
    }

    val Mail: ImageVector by lazy(LazyThreadSafetyMode.NONE) {
        nenaIcon("Mail") {
            stroke("M5.9 5.5h12.2a2.4 2.4 0 0 1 2.4 2.4v8.2a2.4 2.4 0 0 1-2.4 2.4H5.9a2.4 2.4 0 0 1-2.4-2.4V7.9a2.4 2.4 0 0 1 2.4-2.4ZM4.5 7.5 12 13l7.5-5.5")
        }
    }

    val Eye: ImageVector by lazy(LazyThreadSafetyMode.NONE) {
        nenaIcon("Eye") {
            stroke("M2.5 12S6 5.5 12 5.5 21.5 12 21.5 12 18 18.5 12 18.5 2.5 12 2.5 12ZM9.2 12a2.8 2.8 0 1 0 5.6 0a2.8 2.8 0 1 0 -5.6 0")
        }
    }

    val EyeOff: ImageVector by lazy(LazyThreadSafetyMode.NONE) {
        nenaIcon("EyeOff") {
            stroke("M4 4l16 16M9.5 9.6A2.8 2.8 0 0 0 12 14.8a2.8 2.8 0 0 0 2.4-1.4M6.4 6.7C3.9 8.3 2.5 12 2.5 12s3.5 6.5 9.5 6.5c1.6 0 3-.4 4.2-1M10 5.7c.6-.1 1.3-.2 2-.2 6 0 9.5 6.5 9.5 6.5a16 16 0 0 1-2 2.7")
        }
    }

    val Chev: ImageVector by lazy(LazyThreadSafetyMode.NONE) {
        nenaIcon("Chev", strokeWidth = 2f) {
            stroke("M9 5l7 7-7 7")
        }
    }

    val Logout: ImageVector by lazy(LazyThreadSafetyMode.NONE) {
        nenaIcon("Logout") {
            stroke("M14 4.5H6.5A1.5 1.5 0 0 0 5 6v12a1.5 1.5 0 0 0 1.5 1.5H14M17 8.5l3.5 3.5L17 15.5M9.5 12h11")
        }
    }

    val X: ImageVector by lazy(LazyThreadSafetyMode.NONE) {
        nenaIcon("X", strokeWidth = 2f) {
            stroke("M6 6l12 12M18 6 6 18")
        }
    }

    val Check: ImageVector by lazy(LazyThreadSafetyMode.NONE) {
        nenaIcon("Check", strokeWidth = 2.2f) {
            stroke("M5 12.5l4.5 4.5L19 7")
        }
    }

    val Bell: ImageVector by lazy(LazyThreadSafetyMode.NONE) {
        nenaIcon("Bell") {
            stroke("M6 16.5V11a6 6 0 0 1 12 0v5.5l1.5 2H4.5L6 16.5ZM10 21a2 2 0 0 0 4 0")
        }
    }

    val Image: ImageVector by lazy(LazyThreadSafetyMode.NONE) {
        nenaIcon("Image") {
            stroke("M5.9 4.5h12.2a2.4 2.4 0 0 1 2.4 2.4v10.2a2.4 2.4 0 0 1-2.4 2.4H5.9a2.4 2.4 0 0 1-2.4-2.4V6.9a2.4 2.4 0 0 1 2.4-2.4ZM6.9 9.5a1.6 1.6 0 1 0 3.2 0a1.6 1.6 0 1 0 -3.2 0M4.5 17l4.5-4.5 3 3 3.5-3.5 4 4")
        }
    }

    val Sparkle: ImageVector by lazy(LazyThreadSafetyMode.NONE) {
        nenaIcon("Sparkle") {
            fill("M12 3l1.6 5L19 9.6l-5.4 1.6L12 16l-1.6-4.8L5 9.6 10.4 8 12 3Z")
        }
    }

    /** Todos os ícones por nome — útil para galerias / previews. */
    val all: Map<String, ImageVector> by lazy(LazyThreadSafetyMode.NONE) {
        linkedMapOf(
        "home" to Home,
        "homeFill" to HomeFill,
        "search" to Search,
        "heart" to Heart,
        "heartFill" to HeartFill,
        "user" to User,
        "userFill" to UserFill,
        "plus" to Plus,
        "back" to Back,
        "more" to More,
        "camera" to Camera,
        "clock" to Clock,
        "serving" to Serving,
        "edit" to Edit,
        "trash" to Trash,
        "lock" to Lock,
        "mail" to Mail,
        "eye" to Eye,
        "eyeOff" to EyeOff,
        "chev" to Chev,
        "logout" to Logout,
        "x" to X,
        "check" to Check,
        "bell" to Bell,
        "image" to Image,
        "sparkle" to Sparkle
        )
    }
}

// ---- builder interno ----

private class NenaIconScope {
    val ops = mutableListOf<Pair<String, Boolean>>() // pathData to filled
    fun stroke(d: String) { ops += d to false }
    fun fill(d: String) { ops += d to true }
}

private fun nenaIcon(
    name: String,
    strokeWidth: Float = 1.8f,
    block: NenaIconScope.() -> Unit,
): ImageVector {
    val scope = NenaIconScope().apply(block)
    val builder = ImageVector.Builder(
        name = name,
        defaultWidth = 24.dp,
        defaultHeight = 24.dp,
        viewportWidth = 24f,
        viewportHeight = 24f,
    )
    for ((data, filled) in scope.ops) {
        val nodes = PathParser().parsePathString(data).toNodes()
        if (filled) {
            builder.addPath(pathData = nodes, fill = SolidColor(Color.Black))
        } else {
            builder.addPath(
                pathData = nodes,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = strokeWidth,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            )
        }
    }
    return builder.build()
}
