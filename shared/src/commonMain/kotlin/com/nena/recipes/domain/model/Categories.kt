package com.nena.recipes.domain.model

/**
 * Categorias de receita do app (espelha CATEGORIES em data.js).
 *
 * [ALL] ("Todas") é apenas um filtro de UI — nunca é gravado em uma receita.
 * [selectable] são as categorias atribuíveis a uma receita.
 */
object Categories {
    const val ALL: String = "Todas"

    val all: List<String> = listOf(ALL, "Bolos", "Doces", "Massas", "Salgados", "Café da manhã")

    val selectable: List<String> = all.filter { it != ALL }

    val default: String = selectable.first()
}
