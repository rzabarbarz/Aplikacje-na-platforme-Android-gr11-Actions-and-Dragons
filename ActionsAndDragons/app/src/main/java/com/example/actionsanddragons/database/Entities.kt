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

enum class ActionType(val id: Int, val symbol: String) {
    ACTION(0, "A"),
    BONUS_ACTION(1, "B"),
    FREE_ACTION(2, "F"),
    REACTION(3, "R"),
    PASSIVE(4, "P")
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

enum class Stat(val id: Int) {
    ARMOR_CLASS(0),
    SPEED(1),
    MAX_HEALTH(2),
    STRENGTH(3),
    DEXTERITY(4),
    CONSTITUTION(5),
    INTELLIGENCE(6),
    WISDOM(7),
    CHARISMA(8),
    ATTACK_ROLLS(9),
    SAVING_THROWS(10),
    ABILITY_CHECKS(11)
}

enum class ModifierType(val id: Int) {
    FLAT(0),          // +/- a value (e.g. +2 AC)
    SET(1),           // sets the value (e.g. speed = 0)
    MULTIPLY(2),      // multiplier (e.g. speed x0.5)
    ADVANTAGE(3),
    DISADVANTAGE(4)
}

enum class FeatureLinkType(val id: Int) {
    ACTIVATES(0),  // using the trigger feature (or the event) switches the target on
    REQUIRES(1)    // the target can be used only while the trigger feature is on
}

enum class GameEvent(val id: Int) {
    INITIATIVE_ROLLED(0),
    TURN_START(1),
    TURN_END(2),
    COMBAT_END(3),
    SHORT_REST(4),
    LONG_REST(5),
    ATTACK_HIT(6),
    DAMAGE_TAKEN(7)
}

interface StatModifier {
    val stat: Stat
    val type: ModifierType
    val value: Double?   // null for ADVANTAGE / DISADVANTAGE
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
    ],
    indices = [Index("characterClassID")]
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

@Entity(
    foreignKeys = [
        ForeignKey(
            entity = StatusEffect::class,
            parentColumns = ["statusEffectID"],
            childColumns = ["statusEffectID"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("statusEffectID")]
)
data class StatusEffectModifier(
    @PrimaryKey(autoGenerate = true) val modifierID: Int = 0,
    val statusEffectID: Int,
    override val stat: Stat,
    override val type: ModifierType,
    override val value: Double? = null
) : StatModifier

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
    val actionType: ActionType,   // PASSIVE = can be switched on/off, anything else = used by the player
    val description: String?,
    val instructions: String?,
    val trigger: String? = null   // e.g. "When you are hit by an attack"
)

@Entity(
    foreignKeys = [
        ForeignKey(
            entity = Feature::class,
            parentColumns = ["featureID"],
            childColumns = ["featureID"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("featureID")]
)
data class FeatureModifier(
    @PrimaryKey(autoGenerate = true) val modifierID: Int = 0,
    val featureID: Int,
    override val stat: Stat,
    override val type: ModifierType,
    override val value: Double? = null
) : StatModifier

// Set exactly one of triggerFeatureID / triggerEvent.
@Entity(
    foreignKeys = [
        ForeignKey(
            entity = Feature::class,
            parentColumns = ["featureID"],
            childColumns = ["targetFeatureID"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = Feature::class,
            parentColumns = ["featureID"],
            childColumns = ["triggerFeatureID"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("targetFeatureID"), Index("triggerFeatureID")]
)
data class FeatureLink(
    @PrimaryKey(autoGenerate = true) val linkID: Int = 0,
    val type: FeatureLinkType,
    val targetFeatureID: Int,             // ACTIVATES: feature being switched on, REQUIRES: feature that has the requirement
    val triggerFeatureID: Int? = null,    // ...when this feature is used (REQUIRES: feature that must be on)
    val triggerEvent: GameEvent? = null,  // ...or when this event happens (ACTIVATES only)
    val durationTurns: Int? = null,       // ACTIVATES: turns the target stays on, null = no turn limit
    val expiresOn: GameEvent? = null      // ACTIVATES: when the target switches off (e.g. TURN_END)
)

@Entity
data class Resource(
    @PrimaryKey(autoGenerate = true) val resourceID: Int = 0,
    val name: String,
    val description: String?
)

@Entity(
    foreignKeys = [
        ForeignKey(
            entity = Resource::class,
            parentColumns = ["resourceID"],
            childColumns = ["resourceID"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("resourceID")]
)
data class ResourceRecharge(
    @PrimaryKey(autoGenerate = true) val rechargeID: Int = 0,
    val resourceID: Int,
    val event: GameEvent,       // e.g. SHORT_REST, LONG_REST
    val amount: Int? = null     // null = recharge to full, number = that many points
)

@Entity(
    primaryKeys = ["featureID", "resourceID"],
    foreignKeys = [
        ForeignKey(
            entity = Feature::class,
            parentColumns = ["featureID"],
            childColumns = ["featureID"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = Resource::class,
            parentColumns = ["resourceID"],
            childColumns = ["resourceID"],
            onDelete = ForeignKey.RESTRICT
        )
    ],
    indices = [Index("resourceID")]
)
data class FeatureCost(
    val featureID: Int,
    val resourceID: Int,
    val amount: Int = 1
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
    ],
    indices = [Index("itemID")]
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
    val availableSpellSlotNine: Int,

    val copperPieces: Int = 0,
    val silverPieces: Int = 0,
    val electrumPieces: Int = 0,
    val goldPieces: Int = 0,
    val platinumPieces: Int = 0,
    val lastPlayedAt: Long? = null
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
    ],
    indices = [Index("statusEffectID")]
)
data class PlayerStatusEffects(
    val playerCharacterID: Int,
    val statusEffectID: Int,
    val turnsLeft: Int?
)

@Entity(
    primaryKeys = ["playerCharacterID", "characterClassID"],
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

    ],
    indices = [Index("characterClassID"),
        Index("characterSubclassID")]
)
data class PlayerCharacterClass(
    val playerCharacterID: Int,
    val characterClassID: Int,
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
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = Spell::class,
            parentColumns = ["spellID"],
            childColumns = ["spellID"],
            onDelete = ForeignKey.RESTRICT
        )
    ],
    indices = [Index("spellID")]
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
    ],
    indices = [Index("itemID")]
)
data class PlayerInventory(
    val playerCharacterID: Int,
    val itemID: Int,
    val leftUseCount: Int?
)

@Entity(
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
    ],
    indices = [
        Index(value = ["playerCharacterID", "featureID"], unique = true),
        Index("featureID")
    ]
)
data class PlayerFeature(
    @PrimaryKey(autoGenerate = true) val playerFeatureID: Int = 0,
    val playerCharacterID: Int,
    val featureID: Int,
    val isOn: Boolean,                    // PASSIVE: switched by the player, states: set by ACTIVATES links
    val turnsLeft: Int? = null,           // counted down on TURN_END, null = no turn limit
    val expiresOn: GameEvent? = null,     // event that switches it off (copied from the link)
    val note: String? = null
)

@Entity(
    foreignKeys = [
        ForeignKey(
            entity = PlayerCharacter::class,
            parentColumns = ["playerCharacterID"],
            childColumns = ["playerCharacterID"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = Resource::class,
            parentColumns = ["resourceID"],
            childColumns = ["resourceID"],
            onDelete = ForeignKey.RESTRICT
        )
    ],
    indices = [
        Index(value = ["playerCharacterID", "resourceID"], unique = true),
        Index("resourceID")
    ]
)
data class PlayerResource(
    @PrimaryKey(autoGenerate = true) val playerResourceID: Int = 0,
    val playerCharacterID: Int,
    val resourceID: Int,
    val max: Int,
    val current: Int
)