package com.example.actionsanddragons.player

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.layout
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.actionsanddragons.R
import com.example.actionsanddragons.ui.theme.ActionsAndDragonsTheme
import com.example.actionsanddragons.ui.theme.extraColors

@Composable
fun SkillProficiency(
    score: Int,
    proficiency: Proficiency,
    modifier: Modifier = Modifier
) {
    val fixedFontSize = with(LocalDensity.current) { 16.dp.toSp() }
    // Pill shaped background
    Surface(
        modifier = modifier.height(32.dp),
        shape = RoundedCornerShape(50),
        color = MaterialTheme.extraColors.abilityTertiary
    ) {
        Row(
            modifier = Modifier.padding(start = 4.dp, top = 4.dp, end = 8.dp, bottom = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Circle shaped background for the Proficiency icon
            Surface(
                modifier = Modifier.size(24.dp),
                shape = CircleShape,
                color = MaterialTheme.extraColors.abilityPrimary
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        text = proficiency.symbol,
                        color = MaterialTheme.extraColors.abilityTertiary,
                        fontSize = fixedFontSize,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(Modifier.width(6.dp))

            // Score display
            Text(
                text = formatSigned(score),
                modifier = Modifier.width(32.dp),
                textAlign = TextAlign.Center,
                color = MaterialTheme.extraColors.abilityPrimary,
                fontSize = fixedFontSize,
                fontWeight = FontWeight.Bold
            )
        }

    }
}

@Preview
@Composable
private fun SkillProficiencyPreview() {
    ActionsAndDragonsTheme() {
        Column() {
            SkillProficiency(1, Proficiency.NONE)
            SkillProficiency(5, Proficiency.PROFICIENT)
            SkillProficiency(-1, Proficiency.EXPERT)
        }
    }
}

@Composable
fun SkillInfoButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    // Circle background
    Surface(
        onClick = onClick,
        modifier = modifier.size(32.dp),
        shape = CircleShape,
        color = MaterialTheme.extraColors.abilityTertiary
    ) {
        Box(contentAlignment = Alignment.Center) {
            // Contrast circle background
            Surface(
                modifier = Modifier.size(24.dp),
                shape = CircleShape,
                color = MaterialTheme.extraColors.abilityPrimary,
            ) {
                // TODO: make better description
                Box(contentAlignment = Alignment.Center) {
                    // Info icon
                    Icon(
                        painter = painterResource(R.drawable.ic_info),
                        contentDescription = "Informacje o umiejętności",
                        tint = MaterialTheme.extraColors.abilityTertiary,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun SkillLine(
    skillName: String,
    score: Int,
    proficiency: Proficiency,
    onInfoClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val fixedFontSize = with(LocalDensity.current) { 16.dp.toSp() }
    // Pill shaped background
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .height(40.dp),
        shape = RoundedCornerShape(50),
        color = MaterialTheme.extraColors.abilitySecondary
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Skill score shown first
            SkillProficiency(
                score = score,
                proficiency = proficiency
            )

            Spacer(Modifier.width(12.dp))

            // Name of the skill
            Text(
                text = skillName,
                modifier = Modifier.weight(1f),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.extraColors.abilityPrimary,
                fontSize = fixedFontSize,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.width(12.dp))

            // Info button is last
            SkillInfoButton(onClick = onInfoClick)
        }
    }
}

@Preview
@Composable
private fun SkillLinePreview() {
    ActionsAndDragonsTheme {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            SkillLine("Akrobatyka", 5, Proficiency.PROFICIENT, onInfoClick = {})
            SkillLine("Przetrwanie", -1, Proficiency.NONE, onInfoClick = {})
            SkillLine("Opieka nad Zwierzętami", 12, Proficiency.EXPERT, onInfoClick = {})
        }
    }
}

@Composable
fun SavingThrow(
    score: Int,
    modifier: Modifier = Modifier
) {
    val fixedFontSize = with(LocalDensity.current) { 16.dp.toSp() }
    // Pill shaped background
    Surface(
        modifier = modifier.height(32.dp),
        shape = RoundedCornerShape(50),
        color = MaterialTheme.extraColors.abilityTertiary
    ) {
        Row(
            modifier = Modifier.padding(start = 4.dp, top = 4.dp, end = 8.dp, bottom = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Circle shaped background for the Proficiency icon
            Surface(
                modifier = Modifier.size(24.dp),
                shape = CircleShape,
                color = MaterialTheme.extraColors.abilityPrimary
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        painter = painterResource(R.drawable.ic_shield),
                        contentDescription = "Rzut obronny",
                        tint = MaterialTheme.extraColors.abilityTertiary,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }

            Spacer(Modifier.width(6.dp))

            // Score display
            Text(
                text = formatSigned(score),
                modifier = Modifier.width(32.dp),
                textAlign = TextAlign.Center,
                color = MaterialTheme.extraColors.abilityPrimary,
                fontSize = fixedFontSize,
                fontWeight = FontWeight.Bold
            )
        }

    }
}

@Composable
fun ShowSkills(
    expanded: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onClick,
        modifier = modifier.size(32.dp),
        shape = CircleShape,
        color = MaterialTheme.extraColors.abilityTertiary
    ) {
        Box(contentAlignment = Alignment.Center) {
            Icon(
                painter = painterResource(
                    if (expanded) R.drawable.ic_arrow_up else R.drawable.ic_more_dots
                ),
                contentDescription = if (expanded) "Ukryj umiejętności" else "Pokaż umiejętności",
                tint = MaterialTheme.extraColors.abilityPrimary,
                modifier = Modifier.size(24.dp)
            )
        }
    }
}

@Composable
fun SkillList(
    skills: List<SkillUi>,
    onSkillInfoClick: (SkillUi) -> Unit,
    expanded: Boolean,
    modifier: Modifier = Modifier
){
    AnimatedVisibility(
        visible = expanded,
        modifier = Modifier.fillMaxWidth()
    ) {
        Surface(
            shape = RoundedCornerShape(20.dp),
            color = MaterialTheme.extraColors.abilitySecondary
        ) {
            Column(
                modifier = Modifier.padding(top = 40.dp)
            ) {
                skills.forEach { skill ->
                    SkillLine(
                        skillName = skill.name,
                        score = skill.score,
                        proficiency = skill.proficiency,
                        onInfoClick = { onSkillInfoClick(skill) }
                    )
                }
            }
        }
    }
}


@Composable
fun AbilityDisplay(
    abilityName: String,
    bonus: Int,
    savingThrow: Int,
    skills: List<SkillUi>,
    onSkillInfoClick: (SkillUi) -> Unit,
    modifier: Modifier = Modifier
) {
    var expanded by rememberSaveable { mutableStateOf(false) }
    val fixedFontSize = with(LocalDensity.current) { 16.dp.toSp() }
    Surface(
        shape = RoundedCornerShape(20.dp)
    ) {
        // List of skills (can be expanded or hidden)
        SkillList(
            skills = skills,
            onSkillInfoClick = onSkillInfoClick,
            expanded = expanded
        )

        // Header of an Ability
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .height(40.dp),
            shape = RoundedCornerShape(50),
            color = MaterialTheme.extraColors.abilityPrimary
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Circle with Ability Modifier Score
                Surface(
                    modifier = Modifier.size(32.dp),
                    shape = CircleShape,
                    color = MaterialTheme.extraColors.abilityTertiary
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = formatSigned(bonus),
                            color = MaterialTheme.extraColors.abilityPrimary,
                            style = MaterialTheme.typography.labelLarge,
                            fontSize = fixedFontSize,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Spacer(Modifier.width(12.dp))

                // Ability name
                Text(
                    text = abilityName,
                    modifier = Modifier.weight(1f),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.extraColors.abilityTertiary,
                    fontSize = fixedFontSize,
                    fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.width(8.dp))

                // Saving Throw Score
                SavingThrow(score = savingThrow)

                Spacer(Modifier.width(8.dp))

                ShowSkills(
                    expanded = expanded,
                    onClick = { expanded = !expanded }
                )
            }
        }
    }
}

@Preview
@Composable
private fun AbilityDisplayPreview() {
    ActionsAndDragonsTheme {
        Column(
            Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            AbilityDisplay(
                abilityName = "Zręczność",
                bonus = 2,
                savingThrow = 5,
                skills = listOf(
                    SkillUi("Akrobatyka", 5, Proficiency.PROFICIENT),
                    SkillUi("Zwinne palce", 2, Proficiency.NONE),
                    SkillUi("Ukrywanie się", 7, Proficiency.EXPERT)
                ),
                onSkillInfoClick = {}
            )

            AbilityDisplay(
                abilityName = "Zręczność",
                bonus = 2,
                savingThrow = 5,
                skills = listOf(
                    SkillUi("Akrobatyka", 5, Proficiency.PROFICIENT),
                    SkillUi("Zwinne palce", 2, Proficiency.NONE),
                    SkillUi("Ukrywanie się", 7, Proficiency.EXPERT)
                ),
                onSkillInfoClick = {}
            )
        }
    }
}

// TODO: move the functions below from the view based file into more suitable file
fun calculateSkillProficiency(
    abilityBonus: Int,
    proficiency: Proficiency,
    proficiencyBonus: Int
): Int {
    return (proficiencyBonus * proficiency.level) + abilityBonus
}

fun formatSigned(value: Int): String {
    return "%+d".format(value)
}

enum class Proficiency(val level: Int, val symbol: String) {
    NONE(0, "-"),
    PROFICIENT(1, "B"),
    EXPERT(2, "E");
}

data class SkillUi(
    val name: String,
    val score: Int,
    val proficiency: Proficiency
)