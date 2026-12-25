package com.example.injusticearchive

import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalContentColor
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp

// One drawable per tab, in res/drawable:
//   nav_home, nav_characters, nav_schedule, nav_search, nav_obtain  (vector icons made
//   with Vector Asset Studio) and nav_gear (the gear PNG, transparent background).
// All six are tinted with the nav bar's own icon color, which is what turns the gear's
// gold art into a flat silhouette like the Material icons and handles selected/unselected.
@Composable
fun NavIcon(tab: String, selected: Boolean) {
    val iconRes = when (tab) {
        "Home" -> R.drawable.nav_home
        "Characters" -> R.drawable.nav_characters
        "Schedule" -> R.drawable.nav_schedule
        "Gear" -> R.drawable.nav_gear
        "Search" -> R.drawable.nav_search
        "Obtain" -> R.drawable.nav_obtain
        else -> return
    }

    Icon(
        painter = painterResource(iconRes),
        contentDescription = tab,
        tint = LocalContentColor.current,
        modifier = Modifier.size(24.dp)
    )
}