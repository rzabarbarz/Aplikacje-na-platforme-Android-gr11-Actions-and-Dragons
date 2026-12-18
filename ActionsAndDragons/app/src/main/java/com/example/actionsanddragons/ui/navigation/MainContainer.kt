package com.example.actionsanddragons.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.actionsanddragons.ui.screens.CharacterListPlaceholder
import com.example.actionsanddragons.ui.screens.PlaceholderScreen
import com.example.actionsanddragons.ui.screens.home.HomeScreen

@Composable
fun MainContainer(navController: NavHostController = rememberNavController()) {
    val mode = currentBarMode(navController)

    Scaffold(bottomBar = { AppBottomBar(navController, mode) }) { padding ->
        NavHost(
            navController = navController,
            startDestination = HomeRoute,
            modifier = Modifier.padding(padding)
        ) {
            composable<DatabaseRoute> { PlaceholderScreen("Zarządzanie bazą") }

            composable<HomeRoute> { HomeScreen() }

            composable<CharacterListRoute> {
                CharacterListPlaceholder(
                    onOpenCharacter = { id -> navController.navigate(PlayerInfoRoute(id)) },
                    onOpenSettings = { navController.navigate(SettingsRoute) }
                )
            }

            composable<PlayerInfoRoute> { entry ->
                val route: PlayerInfoRoute = entry.toRoute()
                PlaceholderScreen("Info postaci ${route.characterId}")
            }
            composable<PlayerFeaturesRoute> { PlaceholderScreen("Właściwości") }
            composable<PlayerSpellsRoute> { PlaceholderScreen("Zaklęcia") }
            composable<PlayerItemsRoute> { PlaceholderScreen("Przedmioty") }
            composable<PlayerActionsRoute> { PlaceholderScreen("Akcje") }

            composable<SettingsRoute> { PlaceholderScreen("Ustawienia (pasek ukryty)") }
        }
    }
}