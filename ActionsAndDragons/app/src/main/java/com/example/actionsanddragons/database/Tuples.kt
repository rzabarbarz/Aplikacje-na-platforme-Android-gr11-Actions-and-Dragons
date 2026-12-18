package com.example.actionsanddragons.database

import androidx.room.ColumnInfo

data class PlayerBasicInfoTuple(
    @ColumnInfo(name = "playerCharacterID") val playerCharacterID: Int,
    @ColumnInfo(name = "name") val name: String,
    @ColumnInfo(name = "portrait") val portrait: String
)

data class PlayerClassesInfoTuple(
    @ColumnInfo(name = "className") val className: String,
    @ColumnInfo(name = "subclassName") val subclassName: String,
    @ColumnInfo(name = "level") val level: Int
)