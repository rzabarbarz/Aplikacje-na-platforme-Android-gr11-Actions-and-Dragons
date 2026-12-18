package com.example.actionsanddragons.ui.screens.playerSpellList

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.actionsanddragons.R
import com.example.actionsanddragons.database.ActionType
import com.example.actionsanddragons.database.MagicSchool
import com.example.actionsanddragons.ui.theme.ActionsAndDragonsTheme

import com.example.actionsanddragons.ui.theme.extraColors


// TODO: put this into a separate package
@Composable
fun SpellInfoButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    // Circle background
    Surface(
        onClick = onClick,
        modifier = modifier.size(32.dp),
        shape = CircleShape,
        color = MaterialTheme.extraColors.spellPrimary
    ) {
        Box(contentAlignment = Alignment.Center) {
            // Contrast circle background
            Surface(
                modifier = Modifier.size(24.dp),
                shape = CircleShape,
                color = MaterialTheme.extraColors.spellSecondary,
            ) {
                // TODO: make better description
                Box(contentAlignment = Alignment.Center) {
                    // Info icon
                    Icon(
                        painter = painterResource(R.drawable.ic_info),
                        contentDescription = "Informacje o zaklęciu",
                        tint = MaterialTheme.extraColors.spellPrimary,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
        }
    }
}




// TODO: put this into a separate package
@Composable
fun ActionTypeIcon (
    type: ActionType,
    primaryColor: Color,
    secondaryColor: Color,
    modifier: Modifier = Modifier
) {
    val fixedFontSize = with(LocalDensity.current) { 16.dp.toSp() }
    Surface(
        modifier = Modifier.size(32.dp),
        shape = CircleShape,
        color = primaryColor
    ) {
        Box(contentAlignment = Alignment.Center) {
            Surface(
                modifier = Modifier.size(24.dp),
                shape = CircleShape,
                color = secondaryColor
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        text = type.symbol,
                        color = primaryColor,
                        fontSize = fixedFontSize,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Preview
@Composable
fun ActionTypeIconPreview(){
    ActionsAndDragonsTheme() {
        Column() {
            ActionTypeIcon(ActionType.ACTION, MaterialTheme.extraColors.spellPrimary, MaterialTheme.extraColors.spellSecondary)
            ActionTypeIcon(ActionType.BONUS_ACTION, MaterialTheme.extraColors.spellPrimary, MaterialTheme.extraColors.spellSecondary)
            ActionTypeIcon(ActionType.FREE_ACTION, MaterialTheme.extraColors.spellPrimary, MaterialTheme.extraColors.spellSecondary)
            ActionTypeIcon(ActionType.REACTION, MaterialTheme.extraColors.spellPrimary, MaterialTheme.extraColors.spellSecondary)
            ActionTypeIcon(ActionType.PASSIVE, MaterialTheme.extraColors.spellPrimary, MaterialTheme.extraColors.spellSecondary)
        }
    }
}




@Composable
fun SpellLine (
    spellName: String,
    actionType: ActionType,
    school: MagicSchool,
    onInfoClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val fixedFontSize = with(LocalDensity.current) { 16.dp.toSp() }
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .height(40.dp),
        shape = RoundedCornerShape(50),
        color = MaterialTheme.extraColors.spellSecondary
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {



            Spacer(Modifier.width(12.dp))

            // Name of the skill
            Text(
                text = spellName,
                modifier = Modifier.weight(1f),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.extraColors.spellPrimary,
                fontSize = fixedFontSize,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.width(12.dp))

            ActionTypeIcon(actionType, MaterialTheme.extraColors.spellPrimary, MaterialTheme.extraColors.spellSecondary)
            Spacer(Modifier.width(12.dp))
            // Info button is last
            SpellInfoButton(onClick = onInfoClick)
        }
    }
}

@Preview
@Composable
private fun SpellLinePreview() {
    ActionsAndDragonsTheme() {
        Column() {
            SpellLine("Magic bolt", ActionType.ACTION, MagicSchool.CONJURATION, onInfoClick = {})
        }
    }
}