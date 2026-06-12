package com.nena.recipes

import android.app.Application
import com.nena.recipes.di.initKoin
import org.koin.android.ext.koin.androidContext

/** Ponto de entrada do app Android: inicializa o Koin com o Context da aplicação. */
class NenaRecipesApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        initKoin {
            androidContext(this@NenaRecipesApplication)
        }
    }
}
