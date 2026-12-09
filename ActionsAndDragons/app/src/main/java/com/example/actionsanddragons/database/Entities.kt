package com.example.actionsanddragons.database

import androidx.room.*

enum class Size(val id: Int) {
    TINY(0),
    SMALL(1),
    MEDIUM(2),
    LARGE(3)

}

enum class Species(val id: Int) {
    HUMAN(0),
    ELF(1),
    GNOME(2)
}

enum class ActionType(val id: Int) {
    ACTION(0),
    BONUS_ACTION(1),
    FREE_ACTION(2),
    REACTION(3)
}

enum class MagicSchool(val id: Int) {
    ABJURATION(0),
    CONJURATION(1),
    DIVINATION(2),
    ENCHANTMENT(3),
    EVOCATION(4),
    ILLUSION(5),
    NECROMANCY(6),
    TRANSMUTATION(7)
}

enum class SkillProficiency(val id: Int, val sign: String){
    NONE(0, "-"),
    PROFICIENT(1, "B"),
    EXPERTISE(2, "E")
}

//@Entity
//data class Species(
//    @PrimaryKey(autoGenerate = true) val speciesID: Int,
//    val name: String
//)


//@Entity
//data class Size(
//    @PrimaryKey(autoGenerate = true) val sizeID: Int,
//    val size: String
//)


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


//@Entity
//data class ActionType(
//    @PrimaryKey(autoGenerate = true) val actionTypeID: Int,
//    val type: String
//)

//@Entity
//data class MagicSchool(
//    @PrimaryKey(autoGenerate = true) val magicSchoolID: Int,
//    val name: String
//)

@Entity(
//    foreignKeys = [
//        ForeignKey(
//            entity = ActionType::class,
//            parentColumns = ["actionTypeID"],
//            childColumns = ["actionTypeID"],
//            onDelete = ForeignKey.RESTRICT
//        )
//    ]
)
data class Feature(
    @PrimaryKey(autoGenerate = true) val featureID: Int,
    val name: String,
    val isPassive: Boolean,
    val isActive: Boolean,
    val actionType: ActionType,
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
//    foreignKeys = [
//        ForeignKey(
//            entity = MagicSchool::class,
//            parentColumns = ["magicSchoolID"],
//            childColumns = ["magicSchoolID"],
//            onDelete = ForeignKey.RESTRICT
//        ),
//        ForeignKey(
//            entity = ActionType::class,
//            parentColumns = ["actionTypeID"],
//            childColumns = ["actionTypeID"],
//            onDelete = ForeignKey.RESTRICT
//        )
//    ]
)
data class Spell(
    @PrimaryKey(autoGenerate = true) val spellID: Int,
    val name: String,
    val level: Int,
    val magicSchool: MagicSchool,
    val verbalComponent: Boolean,
    val somaticComponent: Boolean,
    val isRitual: Boolean,
    val range: String,
    val description: String?,
    val higherSlotUsageDescription: String?,
    val actionType: ActionType?,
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
//    foreignKeys = [
//        ForeignKey(
//            entity = Species::class,
//            parentColumns = ["speciesID"],
//            childColumns = ["speciesID"],
//            onDelete = ForeignKey.RESTRICT
//        ),
//        ForeignKey(
//            entity = Size::class,
//            parentColumns = ["sizeID"],
//            childColumns = ["sizeID"],
//            onDelete = ForeignKey.RESTRICT
//        )
//    ]
)
data class PlayerCharacter(
    @PrimaryKey(autoGenerate = true) val playerCharacterID: Int,
    val name: String,
    val portrait: String?,
    val armorClass: Int,
    val species: Species,
    val size: Size,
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

    val skillAthletics: SkillProficiency,
    val skillAcrobatics: SkillProficiency,
    val skillSleightOfHand: SkillProficiency,
    val skillStealth: SkillProficiency,
    val skillArcana: SkillProficiency,
    val skillHistory: SkillProficiency,
    val skillInvestigation: SkillProficiency,
    val skillNature: SkillProficiency,
    val skillReligion: SkillProficiency,
    val skillAnimalHandling: SkillProficiency,
    val skillInsight: SkillProficiency,
    val skillMedicine: SkillProficiency,
    val skillPerception: SkillProficiency,
    val skillSurvival: SkillProficiency,
    val skillDeception: SkillProficiency,
    val skillIntimidation: SkillProficiency,
    val skillPerformance: SkillProficiency,
    val skillPersuasion: SkillProficiency,
    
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
            onDelete = ForeignKey.CASCADE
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
            onDelete = ForeignKey.CASCADE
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
            onDelete = ForeignKey.CASCADE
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
            onDelete = ForeignKey.CASCADE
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

