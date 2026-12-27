package com.example.cheers.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.cheers.data.cocktails
import com.example.cheers.screens.AddScreen
import com.example.cheers.screens.CatalogScreen
import com.example.cheers.screens.DetailsScreen

@Composable
fun AppNav() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "catalog") {

        composable("catalog") {
            CatalogScreen(
                onOpenDetails = { id ->
                    navController.navigate("details/$id") { launchSingleTop = true }
                },
                onAdd = {
                    navController.navigate("add") { launchSingleTop = true }
                }
            )
        }

        composable("details/{id}") { entry ->
            val id = entry.arguments?.getString("id")?.toInt()
            val cocktail = cocktails.firstOrNull { it.id == id }
            if (cocktail != null) {
                DetailsScreen(
                    cocktail = cocktail,
                    onBack = { navController.popBackStack() },
                    onDelete = {
                        cocktails.remove(cocktail)
                        navController.popBackStack()
                    }
                )
            }
        }

        composable("add") {
            AddScreen(
                onSave = { newCocktail ->
                    cocktails.add(newCocktail)
                    navController.popBackStack()
                },
                onBack = { navController.popBackStack() }
            )
        }
    }
}