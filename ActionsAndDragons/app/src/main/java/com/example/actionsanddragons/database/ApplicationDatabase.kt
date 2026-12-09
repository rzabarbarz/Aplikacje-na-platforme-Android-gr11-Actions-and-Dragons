package com.example.actionsanddragons.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters


@Database(
    entities = [
        CharacterClass::class,
        CharacterSubclass::class,
        Item::class,
        Spell::class,
        Feature::class,
        StatusEffect::class,
        MaterialComponent::class,

        PlayerCharacter::class,
        PlayerCharacterClass::class,
        KnownSpells::class,
        PlayerFeatures::class,
        PlayerInventory::class,
        PlayerStatusEffects::class,

    ], version=1
)
@TypeConverters(Converters::class)
abstract class ApplicationDatabase : RoomDatabase() {
    abstract fun playerCharacterDao() : PlayerCharacterDao
}