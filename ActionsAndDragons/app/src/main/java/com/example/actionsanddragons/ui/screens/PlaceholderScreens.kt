package com.example.actionsanddragons.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun PlaceholderScreen(title: String) {
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { Text(title) }
}

@Composable
fun CharacterListPlaceholder(onOpenCharacter: (Int) -> Unit, onOpenSettings: () -> Unit) {
    Column(Modifier.padding(16.dp)) {
        Button(onClick = { onOpenCharacter(1) }) { Text("Otwórz postać 1") }
        Button(onClick = { onOpenSettings() }) { Text("Ustawienia (ukryty pasek)") }
    }
}