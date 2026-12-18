package com.example.actionsanddragons.ui

import com.example.actionsanddragons.database.PlayerBasicInfoTuple
import com.example.actionsanddragons.database.PlayerClassesInfoTuple

data class PlayerUiState(
    val basicInfo: PlayerBasicInfoTuple? = null,
    val classes: List<PlayerClassesInfoTuple?> = emptyList()
)
