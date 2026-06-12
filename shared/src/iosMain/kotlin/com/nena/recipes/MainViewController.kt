package com.nena.recipes

import androidx.compose.ui.window.ComposeUIViewController
import com.nena.recipes.di.initKoin
import com.nena.recipes.ui.App
import platform.UIKit.UIViewController

private var koinStarted = false

/** Entrada consumida pelo iosApp (Swift): devolve o UIViewController com a UI compartilhada. */
fun MainViewController(): UIViewController {
    if (!koinStarted) {
        initKoin()
        koinStarted = true
    }
    return ComposeUIViewController { App() }
}
