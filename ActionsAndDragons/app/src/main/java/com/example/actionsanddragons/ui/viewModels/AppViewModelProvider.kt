package com.example.actionsanddragons.ui.viewModels

import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import com.example.actionsanddragons.ActionsAndDragonsApp
import com.example.actionsanddragons.AppContainer

object AppViewModelProvider {
    val Factory = viewModelFactory {

        initializer {
            HomeScreenViewModel(container().characters)
        }
    }
}

private fun CreationExtras.container(): AppContainer =
    (this[APPLICATION_KEY] as ActionsAndDragonsApp).container