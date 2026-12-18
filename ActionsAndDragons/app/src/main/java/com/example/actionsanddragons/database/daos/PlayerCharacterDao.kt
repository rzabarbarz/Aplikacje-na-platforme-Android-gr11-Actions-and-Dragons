package com.example.actionsanddragons.database.daos

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.actionsanddragons.database.PlayerBasicInfoTuple
import com.example.actionsanddragons.database.PlayerCharacter
import com.example.actionsanddragons.database.PlayerClassesInfoTuple
import kotlinx.coroutines.flow.Flow

@Dao
interface PlayerCharacterDao {
    @Insert
    suspend fun insertPlayerCharacter(vararg playerCharacter: PlayerCharacter)

    @Update
    suspend fun updatePlayerCharacter(vararg playerCharacter: PlayerCharacter)

    @Delete
    suspend fun deletePlayerCharacter(vararg playerCharacter: PlayerCharacter)

    @Query("SELECT playerCharacterID, name, portrait FROM PlayerCharacter " +
            "ORDER BY lastPlayedAt DESC LIMIT 1")
    fun observeLastPlayed(): Flow<PlayerBasicInfoTuple?>

    @Query("SELECT Class.name AS className, Subclass.name AS subclassName, Player.level AS level " +
            "FROM PlayerCharacterClass AS Player " +
            "LEFT JOIN CharacterClass AS Class " +
            "ON Player.characterClassID = Class.characterClassID " +
            "LEFT JOIN CharacterSubclass AS Subclass " +
            "ON Player.characterSubclassID = Subclass.characterSubclassID " +
            "WHERE Player.playerCharacterID = :id")
    fun observeClassByPlayerCharacterID(id: Int): Flow<List<PlayerClassesInfoTuple?>>
}