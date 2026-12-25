package com.example.injusticearchive

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Same hex values ScheduleScreen.kt uses (those vals are private to that file).
private val BattleAccent = Color(0xFFB388FF)
private val BattleSubtitle = Color(0xFFC7C7D1)

// One tappable row for the challenge character detail card, placed right after the
// NEXT APPEARANCE box. Draws nothing at all for a character with no battle info entered,
// so the card looks exactly as it always has until you add some.
@Composable
fun CharacterChallengeBattleInfo(character: CharacterCard, onOpen: () -> Unit) {
    if (characterChallengeDetailsFor(character).isEmpty()) return

    Column(modifier = Modifier.fillMaxWidth()) {
        Spacer(modifier = Modifier.height(12.dp))
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(10.dp))
                .background(BattleAccent.copy(alpha = 0.12f))
                .border(1.dp, BattleAccent.copy(alpha = 0.35f), RoundedCornerShape(10.dp))
                .clickable(onClick = onOpen)
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Battle Details",
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
                modifier = Modifier.weight(1f)
            )
            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = null,
                tint = BattleSubtitle
            )
        }
    }
}