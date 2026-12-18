package com.example.actionsanddragons.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

@Immutable
data class ExtraColors(
    val abilityPrimary: Color,
    val abilitySecondary: Color,
    val abilityTertiary: Color,

    val spellPrimary: Color, // ourple
    val spellSecondary: Color, // white
    val spellTertiary: Color // pink
)

val LightExtraColors = ExtraColors(
    abilityPrimary = Color.DarkGray,
    abilitySecondary = Color.LightGray,
    abilityTertiary = Color.White,

    spellPrimary = Color(182, 39, 229),
    spellSecondary = Color.White,
    spellTertiary = Color(235, 174, 255)
)

val DarkExtraColors = ExtraColors(
    abilityPrimary = Color.DarkGray,
    abilitySecondary = Color.LightGray,
    abilityTertiary = Color.White,

    spellPrimary = Color(182, 39, 229),
    spellSecondary = Color.White,
    spellTertiary = Color(235, 174, 255)
)

val LocalExtraColors = staticCompositionLocalOf<ExtraColors> {
    error("No ExtraColors used.")
}

// For easy access for the extra colors
val MaterialTheme.extraColors: ExtraColors
    @Composable
    @ReadOnlyComposable
    get() = LocalExtraColors.current