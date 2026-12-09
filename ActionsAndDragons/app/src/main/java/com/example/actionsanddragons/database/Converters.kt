package com.example.actionsanddragons.database

import androidx.room.TypeConverter

class Converters {
    @TypeConverter
    fun toBool(value: Int?): Boolean {
        return (value == 1)
    }

    @TypeConverter
    fun fromBool(value: Boolean?): Int? {
        if (value == null){
            return null
        }
        return if(value) {1} else {0}
    }


    @TypeConverter
    fun toSize(value: Int): Size? {
        return Size.entries.firstOrNull{it.id == value}
    }

    @TypeConverter
    fun fromSize(value: Size): Int {
        return value.id
    }

    @TypeConverter
    fun toSpecies(value: Int): Species? {
        return Species.entries.firstOrNull{it.id == value}
    }

    @TypeConverter
    fun fromSpecies(value: Species): Int {
        return value.id
    }

    @TypeConverter
    fun toActionType(value: Int): ActionType? {
        return ActionType.entries.firstOrNull{it.id == value}
    }

    @TypeConverter
    fun fromActionType(value: ActionType): Int {
        return value.id
    }

    @TypeConverter
    fun toMagicSchool(value: Int): MagicSchool? {
        return MagicSchool.entries.firstOrNull{it.id == value}
    }

    @TypeConverter
    fun fromMagicSchool(value: MagicSchool): Int {
        return value.id
    }

    @TypeConverter
    fun toSkillProficiency(value: Int): SkillProficiency? {
        return SkillProficiency.entries.firstOrNull{it.id == value}
    }

    @TypeConverter
    fun fromSkillProficiency(value: SkillProficiency): Int {
        return value.id
    }

}