package com.example.actionsanddragons.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.actionsanddragons.database.daos.*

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
    version = 3   // 2 -> 3: monety i lastPlayedAt w PlayerCharacter
)
@TypeConverters(Converters::class)
abstract class ApplicationDatabase : RoomDatabase() {
    abstract fun playerCharacterDao(): PlayerCharacterDao
    abstract fun statusEffectDao(): StatusEffectDao
    abstract fun itemDao(): ItemDao
    abstract fun featureDao(): FeatureDao
    abstract fun spellDao(): SpellDao
    abstract fun resourceDao(): ResourceDao
    abstract fun playerFeatureDao(): PlayerFeatureDao
    abstract fun playerSpellDao(): PlayerSpellDao
    abstract fun playerInventoryDao(): PlayerInventoryDao
}
