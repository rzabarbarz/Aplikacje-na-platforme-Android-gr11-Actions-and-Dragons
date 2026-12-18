package com.example.actionsanddragons

import android.app.Application
import android.content.Context
import androidx.room.Room
import com.example.actionsanddragons.database.ApplicationDatabase
import com.example.actionsanddragons.database.repos.PlayerCharacterRepository

class ActionsAndDragonsApp : Application() {
    val container: AppContainer by lazy { AppContainer(this) }
}

class AppContainer(context: Context) {
    private val db: ApplicationDatabase = Room
        .databaseBuilder(context.applicationContext, ApplicationDatabase::class.java, "actions_and_dragons.db")
        .build()

    val characters = PlayerCharacterRepository(db.playerCharacterDao())
    // Next repos go here
}