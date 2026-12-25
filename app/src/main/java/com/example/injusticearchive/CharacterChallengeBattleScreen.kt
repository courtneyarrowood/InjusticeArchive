package com.example.injusticearchive

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Same hex values ScheduleScreen.kt uses (those vals are private to that file).
private val PageBackground = Color(0xFF0A0A12)
private val PageSubtitle = Color(0xFFC7C7D1)
private val PanelBackground = Color(0xFF1E2128)
private val PanelDivider = Color(0xFF2A2D36)
private val PillInactiveText = Color(0xFFA9A7A0)
private val PillInactiveBorder = Color(0xFF3A3A4A)

// The in-game battle info screen (rewards panel + five challenge tiles), laid out for
// portrait: one column, tiles stacked. Difficulty pills only appear when more than one
// difficulty has been entered for this character.
@Composable
fun CharacterChallengeBattleScreen(character: CharacterCard, onBack: () -> Unit) {
    BackHandler(onBack = onBack)
    val available = remember(character) { characterChallengeDetailsFor(character) }

    if (available.isEmpty()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(PageBackground)
                .padding(16.dp)
        ) {
            BattleBackRow(onBack)
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "No battle info entered yet.",
                color = PageSubtitle,
                fontSize = 13.sp
            )
        }
        return
    }

    var selected by remember(character) { mutableStateOf(available.first().first) }
    val details = available.first { it.first == selected }.second

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PageBackground)
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        BattleBackRow(onBack)

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = character.displayName().uppercase(),
            color = Color.White,
            fontWeight = FontWeight.ExtraBold,
            fontSize = 17.sp,
            letterSpacing = 0.5.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(10.dp))

        if (available.size > 1) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally)
            ) {
                available.forEach { (difficulty, _) ->
                    val isActive = difficulty == selected
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(999.dp))
                            .background(if (isActive) difficulty.tileTop.copy(alpha = 0.45f) else Color.Transparent)
                            .border(
                                1.dp,
                                if (isActive) difficulty.tileBorder else PillInactiveBorder,
                                RoundedCornerShape(999.dp)
                            )
                            .clickable { selected = difficulty }
                            .padding(horizontal = 14.dp, vertical = 6.dp)
                    ) {
                        Text(
                            text = difficulty.label,
                            color = if (isActive) difficulty.tileText else PillInactiveText,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 12.sp
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
        }

        if (details.rewards.isNotEmpty()) {
            RewardsPanel(details.rewards, selected, character)
            Spacer(modifier = Modifier.height(8.dp))
        }

        details.requirements.forEachIndexed { index, requirement ->
            ChallengeTile(
                number = index + 1,
                requirement = requirement,
                difficulty = selected
            )
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

@Composable
private fun BattleBackRow(onBack: () -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
            contentDescription = "Back",
            tint = PageSubtitle,
            modifier = Modifier
                .clickable(onClick = onBack)
                .padding(4.dp)
        )
        Text(
            text = "Battle Details",
            color = Color.White,
            fontWeight = FontWeight.ExtraBold,
            fontSize = 17.sp
        )
    }
}

@Composable
private fun RewardsPanel(
    rewards: List<CharacterChallengeReward>,
    difficulty: CharacterChallengeDifficulty,
    character: CharacterCard
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(6.dp))
            .background(PanelBackground)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(2.dp)
                .background(difficulty.tileBorder)
        )
        Text(
            text = "REWARDS",
            color = Color.White,
            fontWeight = FontWeight.Bold,
            fontSize = 11.sp,
            letterSpacing = 0.5.sp,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
        )
        rewards.forEach { reward ->
            val detailText = if (reward.gearFromSchedule) {
                scheduledGearFor(character)
            } else {
                reward.detail
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(1.dp)
                    .background(PanelDivider)
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 9.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // The in-game diamond marker: a small rotated square.
                Box(
                    modifier = Modifier
                        .padding(start = 2.dp)
                        .size(11.dp)
                        .rotate(45f)
                        .background(Color(0xFF14161C))
                        .border(1.5.dp, Color(0xFF8A90B0))
                )
                Spacer(modifier = Modifier.width(14.dp))
                Text(
                    text = "${reward.milestone}",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    modifier = Modifier.width(22.dp)
                )
                Column {
                    Text(
                        text = reward.reward,
                        color = Color(0xFFC9CDD3),
                        fontSize = 13.sp
                    )
                    if (detailText != null) {
                        Text(
                            text = detailText,
                            color = Color(0xFF8A90A0),
                            fontSize = 10.sp
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ChallengeTile(number: Int, requirement: String, difficulty: CharacterChallengeDifficulty) {
    val shape = RoundedCornerShape(4.dp)
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(shape)
            .background(Brush.verticalGradient(listOf(difficulty.tileTop, difficulty.tileBottom)))
            .border(1.dp, difficulty.tileBorder, shape)
            .padding(12.dp)
    ) {
        Text(
            text = "Challenge $number",
            color = Color.White,
            fontWeight = FontWeight.Bold,
            fontSize = 15.sp
        )
        Text(
            text = requirement,
            color = difficulty.tileText,
            fontSize = 12.sp
        )
    }
}

// The gear listed for this character in challengeSchedule (ChallengeData.kt), e.g.
// ".357 Revolver" for Suicide Squad Harley Quinn. Null if they aren't in the schedule.
private fun scheduledGearFor(character: CharacterCard): String? =
    challengeSchedule.firstOrNull { it.character == character }?.gear