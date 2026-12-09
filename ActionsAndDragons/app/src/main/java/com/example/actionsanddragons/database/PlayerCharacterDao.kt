package com.example.actionsanddragons.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Update

@Dao
interface PlayerCharacterDao {
    @Insert
    suspend fun insertPlayerCharacter(vararg playerCharacter: PlayerCharacter)

    @Update
    suspend fun updatePlayerCharacter(vararg playerCharacter: PlayerCharacter)

    @Delete
    suspend fun deletePlayerCharacter(vararg playerCharacter: PlayerCharacter)
}