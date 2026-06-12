package com.nena.recipes.data.local

import app.cash.sqldelight.db.SqlDriver

/**
 * Cria o [SqlDriver] do SQLDelight de forma específica por plataforma
 * (Android usa Context; iOS usa o native driver). Fornecido via Koin.
 */
expect class DatabaseDriverFactory {
    fun create(): SqlDriver
}
