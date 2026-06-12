package com.nena.recipes.ui.nav

/** Rotas de navegação do app. */
object RecipesDestinations {
    const val LOGIN = "login"
    const val SIGNUP = "signup"
    const val MAIN = "main"

    const val ARG_RECIPE_ID = "recipeId"

    const val RECIPE = "recipe/{$ARG_RECIPE_ID}"
    fun recipe(recipeId: String): String = "recipe/$recipeId"

    /** Edição recebe o id como query opcional; ausente = nova receita. */
    const val EDIT = "edit?$ARG_RECIPE_ID={$ARG_RECIPE_ID}"
    fun edit(recipeId: String? = null): String =
        if (recipeId == null) "edit" else "edit?$ARG_RECIPE_ID=$recipeId"
}
