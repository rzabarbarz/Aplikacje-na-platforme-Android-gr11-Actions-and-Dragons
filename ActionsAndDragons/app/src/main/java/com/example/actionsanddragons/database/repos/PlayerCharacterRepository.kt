package com.example.actionsanddragons.database.repos

import com.example.actionsanddragons.database.PlayerBasicInfoTuple
import com.example.actionsanddragons.database.PlayerCharacter
import com.example.actionsanddragons.database.PlayerClassesInfoTuple
import com.example.actionsanddragons.database.daos.PlayerCharacterDao
import kotlinx.coroutines.flow.Flow

class PlayerCharacterRepository(private val dao: PlayerCharacterDao) {
    suspend fun add(character: PlayerCharacter) = dao.insertPlayerCharacter(character)

    suspend fun update(character: PlayerCharacter) = dao.updatePlayerCharacter(character)

    suspend fun delete(character: PlayerCharacter) = dao.deletePlayerCharacter(character)

    fun observeLastPlayed(): Flow<PlayerBasicInfoTuple?> = dao.observeLastPlayed()

    fun observeClassesById(id: Int): Flow<List<PlayerClassesInfoTuple?>> = dao.observeClassByPlayerCharacterID(id)
}