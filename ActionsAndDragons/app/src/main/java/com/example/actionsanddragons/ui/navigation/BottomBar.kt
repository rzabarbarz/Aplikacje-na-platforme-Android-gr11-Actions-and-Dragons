package com.example.actionsanddragons.ui.navigation

import androidx.annotation.DrawableRes
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.compose.ui.res.painterResource
import com.example.actionsanddragons.R

// trzy stany paska
sealed interface BottomBarMode {
    data object Hidden : BottomBarMode
    data object Main : BottomBarMode
    data class Character(val characterId: Int) : BottomBarMode
}

data class TabItem(
    val label: String,
    @DrawableRes val icon: Int,
    val route: Any
)

private val mainTabs = listOf(
    TabItem("Baza", R.drawable.ic_bottombar_database, DatabaseRoute),
    TabItem("Start", R.drawable.ic_bottombar_home, HomeRoute),
    TabItem("Postacie", R.drawable.ic_bottombar_characters, CharacterListRoute)
)

private fun characterTabs(id: Int) = listOf(
    TabItem("Info", R.drawable.ic_bottombar_basic_info, PlayerInfoRoute(id)),
    TabItem("Właściwości", R.drawable.ic_bottombar_features, PlayerFeaturesRoute(id)),
    TabItem("Zaklęcia", R.drawable.ic_bottombar_spells, PlayerSpellsRoute(id)),
    TabItem("Przedmioty", R.drawable.ic_bottombar_inventory, PlayerItemsRoute(id)),
    TabItem("Wydarzenia", R.drawable.ic_bottombar_events, PlayerActionsRoute(id))
)

private val characterRouteClasses = listOf(
    PlayerInfoRoute::class, PlayerFeaturesRoute::class, PlayerSpellsRoute::class,
    PlayerItemsRoute::class, PlayerActionsRoute::class
)

@Composable
fun currentBarMode(navController: NavHostController): BottomBarMode {
    val entry by navController.currentBackStackEntryAsState()
    val destination = entry?.destination
    return when {
        destination == null -> BottomBarMode.Hidden
        mainTabs.any { destination.hasRoute(it.route::class) } -> BottomBarMode.Main
        characterRouteClasses.any { destination.hasRoute(it) } ->
            BottomBarMode.Character(entry?.arguments?.getInt("characterId") ?: 0)
        else -> BottomBarMode.Hidden
    }
}

@Composable
fun AppBottomBar(navController: NavHostController, mode: BottomBarMode) {
    val tabs = when (mode) {
        BottomBarMode.Hidden -> return
        BottomBarMode.Main -> mainTabs
        is BottomBarMode.Character -> characterTabs(mode.characterId)
    }

    val entry by navController.currentBackStackEntryAsState()
    val destination = entry?.destination

    NavigationBar {
        tabs.forEach { tab ->
            NavigationBarItem(
                selected = destination?.hasRoute(tab.route::class) == true,
                onClick = {
                    navController.navigate(tab.route) {
                        if (mode is BottomBarMode.Character) {
                            popUpTo<PlayerInfoRoute>()
                        } else {
                            popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                            restoreState = true
                        }
                        launchSingleTop = true
                    }
                },
                icon = {
                    Icon(
                        painter = painterResource(id = tab.icon),
                        contentDescription = tab.label
                    )
                }
            )
        }
    }
}