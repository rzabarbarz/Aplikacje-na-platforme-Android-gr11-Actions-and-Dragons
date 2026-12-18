package com.example.actionsanddragons.ui.navigation

import kotlinx.serialization.Serializable

// Home screen bar
@Serializable
data object DatabaseRoute
@Serializable
data object HomeRoute
@Serializable
data object CharacterListRoute

// Character screen bar
@Serializable
data class PlayerInfoRoute(val characterId: Int)
@Serializable
data class PlayerFeaturesRoute(val characterId: Int)
@Serializable
data class PlayerSpellsRoute(val characterId: Int)
@Serializable
data class PlayerItemsRoute(val characterId: Int)
@Serializable
data class PlayerActionsRoute(val characterId: Int)

// No bar
@Serializable
data object SettingsRoute