package com.example.actionsanddragons.database

import androidx.room.*

//enum class Size {
//    TINY,
//    SMALL,
//    MEDIUM,
//    LARGE
//
//}
//
//enum class Species {
//    HUMAN,
//    ELF,
//    GNOME
//}
//
//enum class ActionType {
//    ACTION,
//    BONUS_ACTION,
//    FREE_ACTION,
//    REACTION
//}
//
//enum class MagicSchool {
//    ABJURATION,
//    CONJURATION,
//    DIVINATION,
//    ENCHANTMENT,
//    EVOCATION,
//    ILLUSION,
//    NECROMANCY,
//    TRANSMUTATION
//
//}

@Entity
data class Species(
    @PrimaryKey(autoGenerate = true) val speciesID: Int,
    val name: String
)


@Entity
data class Size(
    @PrimaryKey(autoGenerate = true) val sizeID: Int,
    val size: String
)


@Entity
data class CharacterClass(
    @PrimaryKey(autoGenerate = true) val characterClassID: Int,
    val name: String,
    val healthDie: String
)


@Entity(
    foreignKeys = [
        ForeignKey(
            entity = CharacterClass::class,
            parentColumns = ["characterClassID"],
            childColumns = ["characterClassID"],
            onDelete = ForeignKey.RESTRICT
        )
    ]
)
data class CharacterSubclass(
    @PrimaryKey(autoGenerate = true) val characterSubclassID: Int,
    val name: String,
    val characterClassID: Int
)

@Entity
data class StatusEffect(
    @PrimaryKey(autoGenerate = true) val statusEffectID: Int,
    val name: String,
    val description: String?
)


@Entity
data class ActionType(
    @PrimaryKey(autoGenerate = true) val actionTypeID: Int,
    val type: String
)

@Entity
data class MagicSchool(
    @PrimaryKey(autoGenerate = true) val magicSchoolID: Int,
    val name: String
)

@Entity(
    foreignKeys = [
        ForeignKey(
            entity = ActionType::class,
            parentColumns = ["actionTypeID"],
            childColumns = ["actionTypeID"],
            onDelete = ForeignKey.RESTRICT
        )
    ]
)
data class Feature(
    @PrimaryKey(autoGenerate = true) val featureID: Int,
    val name: String,
    val isPassive: Boolean,
    val isActive: Boolean,
    val actionTypeID: Int,
    val description: String?,
    val duration: Int?,
    val instructions: String?
)

@Entity
data class Item(
    @PrimaryKey(autoGenerate = true) val itemID: Int,
    val name: String,
    val weight: Double,
    val price: Double,
    val description: String?,
    val maxUseCount: Int?
)

@Entity(
    foreignKeys = [
        ForeignKey(
            entity = MagicSchool::class,
            parentColumns = ["magicSchoolID"],
            childColumns = ["magicSchoolID"],
            onDelete = ForeignKey.RESTRICT
        ),
        ForeignKey(
            entity = ActionType::class,
            parentColumns = ["actionTypeID"],
            childColumns = ["actionTypeID"],
            onDelete = ForeignKey.RESTRICT
        )
    ]
)
data class Spell(
    @PrimaryKey(autoGenerate = true) val spellID: Int,
    val name: String,
    val level: Int,
    val magicSchoolID: Int,
    val verbalComponent: Boolean,
    val somaticComponent: Boolean,
    val isRitual: Boolean,
    val range: String,
    val description: String?,
    val higherSlotUsageDescription: String?,
    val actionTypeID: Int?,
    val castTime: String?
)

@Entity(
    primaryKeys = ["spellID", "itemID"],
    foreignKeys = [
        ForeignKey(
            entity = Spell::class,
            parentColumns = ["spellID"],
            childColumns = ["spellID"],
            onDelete = ForeignKey.RESTRICT
        ),
        ForeignKey(
            entity = Item::class,
            parentColumns = ["itemID"],
            childColumns = ["itemID"],
            onDelete = ForeignKey.RESTRICT
        )
    ]
)
data class MaterialComponent(
    val spellID: Int,
    val itemID: Int,
    val amount: Int,
    val consumes: Boolean,
    val minPrice: Int?
)

@Entity(
    foreignKeys = [
        ForeignKey(
            entity = Species::class,
            parentColumns = ["speciesID"],
            childColumns = ["speciesID"],
            onDelete = ForeignKey.RESTRICT
        ),
        ForeignKey(
            entity = Size::class,
            parentColumns = ["sizeID"],
            childColumns = ["sizeID"],
            onDelete = ForeignKey.RESTRICT
        )
    ]
)
data class PlayerCharacter(
    @PrimaryKey(autoGenerate = true) val playerCharacterID: Int,
    val name: String,
    val portrait: String?,
    val armorClass: Int,
    val speciesID: Int,
    val sizeID: Int,
    val speed: Int,
    val action: Boolean,
    val bonusAction: Boolean,
    val reaction: Boolean,
    val maxHealth: Int,
    val currentHealth: Int,
    val tempHealth: Int,
    val abilityScoreStrength: Int,
    val abilityScoreDexterity: Int,
    val abilityScoreConstitution: Int,
    val abilityScoreIntelligence: Int,
    val abilityScoreWisdom: Int,
    val abilityScoreCharisma: Int,
    val skillAthletics: Int,
    val skillAcrobatics: Int,
    val skillSleightOfHand: Int,
    val skillStealth: Int,
    val skillArcana: Int,
    val skillHistory: Int,
    val skillInvestigation: Int,
    val skillNature: Int,
    val skillReligion: Int,
    val skillAnimalHandling: Int,
    val skillInsight: Int,
    val skillMedicine: Int,
    val skillPerception: Int,
    val skillSurvival: Int,
    val skillDeception: Int,
    val skillIntimidation: Int,
    val skillPerformance: Int,
    val skillPersuasion: Int,
    val savingThrowStrength: Boolean,
    val savingThrowDexterity: Boolean,
    val savingThrowConstitution: Boolean,
    val savingThrowIntelligence: Boolean,
    val savingThrowWisdom: Boolean,
    val savingThrowCharisma: Boolean,
    val maxSpellSlotOne: Int,
    val availableSpellSlotOne: Int,
    val maxSpellSlotTwo: Int,
    val availableSpellSlotTwo: Int,
    val maxSpellSlotThree: Int,
    val availableSpellSlotThree: Int,
    val maxSpellSlotFour: Int,
    val availableSpellSlotFour: Int,
    val maxSpellSlotFive: Int,
    val availableSpellSlotFive: Int,
    val maxSpellSlotSix: Int,
    val availableSpellSlotSix: Int,
    val maxSpellSlotSeven: Int,
    val availableSpellSlotSeven: Int,
    val maxSpellSlotEight: Int,
    val availableSpellSlotEight: Int,
    val maxSpellSlotNine: Int,
    val availableSpellSlotNine: Int
    )


@Entity(
    primaryKeys = ["playerCharacterID", "statusEffectID"],
    foreignKeys = [
        ForeignKey(
            entity = PlayerCharacter::class,
            parentColumns = ["playerCharacterID"],
            childColumns = ["playerCharacterID"],
            onDelete = ForeignKey.RESTRICT
        ),
        ForeignKey(
            entity = StatusEffect::class,
            parentColumns = ["statusEffectID"],
            childColumns = ["statusEffectID"],
            onDelete = ForeignKey.RESTRICT
        )
    ]
)
data class PlayerStatusEffects(
    val playerCharacterID: Int,
    val statusEffectID: Int,
    val turnsLeft: Int?
)

@Entity(
    primaryKeys = ["playerCharacterID", "characterClassID", "characterSubclassID"],
    foreignKeys = [
        ForeignKey(
            entity = PlayerCharacter::class,
            parentColumns = ["playerCharacterID"],
            childColumns = ["playerCharacterID"],
            onDelete = ForeignKey.RESTRICT
        ),
        ForeignKey(
            entity = CharacterClass::class,
            parentColumns = ["characterClassID"],
            childColumns = ["characterClassID"],
            onDelete = ForeignKey.RESTRICT
        ),
        ForeignKey(
            entity = CharacterSubclass::class,
            parentColumns = ["characterSubclassID"],
            childColumns = ["characterSubclassID"],
            onDelete = ForeignKey.RESTRICT
        ),

    ]
)
data class PlayerCharacterClass(
    val playerCharacterID: Int,
    val statusEffectID: Int,
    val characterSubclassID: Int?,
    val level: Int
)

@Entity(
    primaryKeys = ["playerCharacterID", "spellID"],
    foreignKeys = [
        ForeignKey(
            entity = PlayerCharacter::class,
            parentColumns = ["playerCharacterID"],
            childColumns = ["playerCharacterID"],
            onDelete = ForeignKey.RESTRICT
        ),
        ForeignKey(
            entity = Spell::class,
            parentColumns = ["spellID"],
            childColumns = ["spellID"],
            onDelete = ForeignKey.RESTRICT
        )
    ]
)
data class KnownSpells(
    val playerCharacterID: Int,
    val spellID: Int,
    val source: String?
)

@Entity(
    primaryKeys = ["playerCharacterID", "itemID"],
    foreignKeys = [
        ForeignKey(
            entity = PlayerCharacter::class,
            parentColumns = ["playerCharacterID"],
            childColumns = ["playerCharacterID"],
            onDelete = ForeignKey.RESTRICT
        ),
        ForeignKey(
            entity = Item::class,
            parentColumns = ["itemID"],
            childColumns = ["itemID"],
            onDelete = ForeignKey.RESTRICT
        )
    ]
)
data class PlayerInventory(
    val playerCharacterID: Int,
    val itemID: Int,
    val leftUseCount: Int?
)

@Entity(
    primaryKeys = ["playerCharacterID", "featureID"],
    foreignKeys = [
        ForeignKey(
            entity = PlayerCharacter::class,
            parentColumns = ["playerCharacterID"],
            childColumns = ["playerCharacterID"],
            onDelete = ForeignKey.RESTRICT
        ),
        ForeignKey(
            entity = Feature::class,
            parentColumns = ["featureID"],
            childColumns = ["featureID"],
            onDelete = ForeignKey.RESTRICT
        )
    ]
)
data class PlayerFeatures(
    val playerCharacterID: Int,
    val featureID: Int,
    val useLimit: Int,
    val usesLeft: Int,
    val source: String?
)

