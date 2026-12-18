package com.example.actionsanddragons.ui.viewModels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.actionsanddragons.database.PlayerBasicInfoTuple
import com.example.actionsanddragons.database.repos.PlayerCharacterRepository
import com.example.actionsanddragons.ui.PlayerUiState
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

@OptIn(kotlinx.coroutines.ExperimentalCoroutinesApi::class)
class HomeScreenViewModel(
    private val repository: PlayerCharacterRepository
): ViewModel() {

    val basicInfoOfLastPlayed: StateFlow<PlayerBasicInfoTuple?> = repository.observeLastPlayed().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = null
    )

    val uiState: StateFlow<PlayerUiState> = basicInfoOfLastPlayed
        .flatMapLatest { info ->
            if (info == null) flowOf(PlayerUiState())
            else repository.observeClassesById(info.playerCharacterID)
                .map { classes -> PlayerUiState(info, classes) }
        }.stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5_000),
            PlayerUiState()
        )
}