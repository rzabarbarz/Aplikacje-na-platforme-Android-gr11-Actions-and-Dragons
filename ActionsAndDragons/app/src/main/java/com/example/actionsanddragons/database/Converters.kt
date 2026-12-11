package com.example.actionsanddragons.database

import androidx.room.TypeConverter

class Converters {

    @TypeConverter
    fun toBool(value: Int?): Boolean {
        return value == 1
    }

    @TypeConverter
    fun fromBool(value: Boolean?): Int? {
        return when (value) {
            null -> null
            true -> 1
            false -> 0
        }
    }

    @TypeConverter
    fun toSize(value: Int): Size? {
        return Size.entries.firstOrNull { it.id == value }
    }

    @TypeConverter
    fun fromSize(value: Size): Int {
        return value.id
    }

    @TypeConverter
    fun toSpecies(value: Int): Species? {
        return Species.entries.firstOrNull { it.id == value }
    }

    @TypeConverter
    fun fromSpecies(value: Species): Int {
        return value.id
    }

    @TypeConverter
    fun toActionType(value: Int): ActionType? {
        return ActionType.entries.firstOrNull { it.id == value }
    }

    @TypeConverter
    fun fromActionType(value: ActionType): Int {
        return value.id
    }

    @TypeConverter
    fun toMagicSchool(value: Int): MagicSchool? {
        return MagicSchool.entries.firstOrNull { it.id == value }
    }

    @TypeConverter
    fun fromMagicSchool(value: MagicSchool): Int {
        return value.id
    }

    @TypeConverter
    fun toSkillProficiency(value: Int): SkillProficiency? {
        return SkillProficiency.entries.firstOrNull { it.id == value }
    }

    @TypeConverter
    fun fromSkillProficiency(value: SkillProficiency): Int {
        return value.id
    }

    @TypeConverter
    fun toStat(value: Int): Stat? {
        return Stat.entries.firstOrNull { it.id == value }
    }

    @TypeConverter
    fun fromStat(value: Stat): Int {
        return value.id
    }

    @TypeConverter
    fun toModifierType(value: Int): ModifierType? {
        return ModifierType.entries.firstOrNull { it.id == value }
    }

    @TypeConverter
    fun fromModifierType(value: ModifierType): Int {
        return value.id
    }

    @TypeConverter
    fun toFeatureLinkType(value: Int): FeatureLinkType? {
        return FeatureLinkType.entries.firstOrNull { it.id == value }
    }

    @TypeConverter
    fun fromFeatureLinkType(value: FeatureLinkType): Int {
        return value.id
    }

    @TypeConverter
    fun toGameEvent(value: Int): GameEvent? {
        return GameEvent.entries.firstOrNull { it.id == value }
    }

    @TypeConverter
    fun fromGameEvent(value: GameEvent): Int {
        return value.id
    }
}