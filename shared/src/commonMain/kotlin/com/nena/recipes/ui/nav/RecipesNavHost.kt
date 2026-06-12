package com.nena.recipes.ui.nav

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.nena.recipes.ui.auth.LoginScreen
import com.nena.recipes.ui.auth.SignupScreen
import com.nena.recipes.ui.detail.RecipeDetailScreen
import com.nena.recipes.ui.edit.EditRecipeScreen
import com.nena.recipes.ui.main.MainScreen

@Composable
fun RecipesNavHost() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = RecipesDestinations.LOGIN,
    ) {
        composable(RecipesDestinations.LOGIN) {
            LoginScreen(
                onLoggedIn = {
                    navController.navigate(RecipesDestinations.MAIN) {
                        popUpTo(RecipesDestinations.LOGIN) { inclusive = true }
                    }
                },
                onSignup = { navController.navigate(RecipesDestinations.SIGNUP) },
            )
        }

        composable(RecipesDestinations.SIGNUP) {
            SignupScreen(
                onSignedUp = {
                    navController.navigate(RecipesDestinations.MAIN) {
                        popUpTo(RecipesDestinations.LOGIN) { inclusive = true }
                    }
                },
                onBack = { navController.popBackStack() },
            )
        }

        composable(RecipesDestinations.MAIN) {
            MainScreen(
                onOpenRecipe = { recipe -> navController.navigate(RecipesDestinations.recipe(recipe.id)) },
                onAddRecipe = { navController.navigate(RecipesDestinations.edit()) },
                onLogout = {
                    navController.navigate(RecipesDestinations.LOGIN) {
                        popUpTo(RecipesDestinations.MAIN) { inclusive = true }
                    }
                },
            )
        }

        composable(
            route = RecipesDestinations.RECIPE,
            arguments = listOf(navArgument(RecipesDestinations.ARG_RECIPE_ID) { type = NavType.StringType }),
        ) {
            RecipeDetailScreen(
                onBack = { navController.popBackStack() },
                onEdit = { id -> navController.navigate(RecipesDestinations.edit(id)) },
            )
        }

        composable(
            route = RecipesDestinations.EDIT,
            arguments = listOf(
                navArgument(RecipesDestinations.ARG_RECIPE_ID) {
                    type = NavType.StringType
                    nullable = true
                    defaultValue = null
                },
            ),
        ) {
            EditRecipeScreen(
                onCancel = { navController.popBackStack() },
                onSaved = { id ->
                    navController.navigate(RecipesDestinations.recipe(id)) {
                        popUpTo(RecipesDestinations.EDIT) { inclusive = true }
                    }
                },
            )
        }
    }
}
