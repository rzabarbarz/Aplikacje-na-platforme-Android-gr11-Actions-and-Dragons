package com.example.actionsanddragons.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.actionsanddragons.database.daos.PlayerCharacterDao


@Database(
    entities = [
        CharacterClass::class,
        CharacterSubclass::class,
        StatusEffect::class,
        StatusEffectModifier::class,
        Feature::class,
        FeatureModifier::class,
        FeatureLink::class,
        Resource::class,
        ResourceRecharge::class,
        FeatureCost::class,
        Item::class,
        Spell::class,
        MaterialComponent::class,
        PlayerCharacter::class,
        PlayerStatusEffects::class,
        PlayerCharacterClass::class,
        KnownSpells::class,
        PlayerInventory::class,
        PlayerFeature::class,
        PlayerResource::class
    ],
    version = 3
)
@TypeConverters(Converters::class)
abstract class ApplicationDatabase : RoomDatabase() {
    abstract fun playerCharacterDao(): PlayerCharacterDao
}
