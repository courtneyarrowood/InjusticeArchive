package com.example.injusticearchive

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.HorizontalDivider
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.time.DayOfWeek
import java.time.LocalDateTime
import java.time.format.TextStyle
import java.util.Locale

// ------------------- SCHEDULE TAB (dark, tappable accent cards) ------------------- //

private val ScheduleBackground = Color(0xFF0A0A12)
private val ScheduleCardBackground = Color(0xFF15151F)

private val ChallengeAccent = Color(0xFFB388FF)
private val PhantomZoneAccent = Color(0xFF64B5F6)
private val BreakthroughAccent = Color(0xFFFFD54F)
private val OnlineBattleAccent = Color(0xFF4DD0E1)
private val SurvivorAccent = Color(0xFFEF5350)
private val SignInBonusAccent = Color(0xFFFFA726)

private val ScheduleTitleColor = Color.White
private val ScheduleSubtitleColor = Color(0xFFC7C7D1)

@Composable
fun ScheduleSectionLabel(text: String, color: Color) {
    Text(
        text = text.uppercase(),
        color = color,
        fontWeight = FontWeight.Bold,
        fontSize = 11.sp,
        letterSpacing = 0.5.sp
    )
}

// ---- Whole card is tappable; a trailing chevron is the only tap affordance ----
@Composable
fun ScheduleTappableCard(
    accentColor: Color,
    onClick: () -> Unit,
    content: @Composable () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(ScheduleCardBackground)
            .border(1.dp, accentColor.copy(alpha = 0.35f), RoundedCornerShape(16.dp))
            .clickable(onClick = onClick)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            content()
        }
        Icon(
            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
            contentDescription = null,
            tint = ScheduleSubtitleColor
        )
    }
}

@Composable
fun ScheduleScreen(
    onChallengeClick: () -> Unit,
    onBreakthroughClick: () -> Unit,
    onPhantomZoneClick: () -> Unit,
    onOnlineBattleClick: () -> Unit,
    onSurvivorClick: () -> Unit,
    onSignInBonusClick: () -> Unit
) {
    Column(modifier = Modifier
        .fillMaxSize()
        .background(ScheduleBackground)
        .verticalScroll(rememberScrollState())
        .padding(horizontal = 16.dp, vertical = 20.dp)) {

        ScheduleChallengeSection(onChallengeClick = onChallengeClick)
        Spacer(modifier = Modifier.height(12.dp))

        ScheduleBreakthroughSection(onBreakthroughClick = onBreakthroughClick)
        Spacer(modifier = Modifier.height(12.dp))

        SchedulePhantomZoneSection(onPhantomZoneClick = onPhantomZoneClick)
        Spacer(modifier = Modifier.height(12.dp))

        ScheduleOnlineBattleSection(onOnlineBattleClick = onOnlineBattleClick)
        Spacer(modifier = Modifier.height(12.dp))

        ScheduleSurvivorSection(onSurvivorClick = onSurvivorClick)
        Spacer(modifier = Modifier.height(12.dp))

        ScheduleSignInBonusSection(onSignInBonusClick = onSignInBonusClick)
    }
}

@Composable
fun ScheduleChallengeSection(onChallengeClick: () -> Unit) {
    ScheduleTappableCard(accentColor = ChallengeAccent, onClick = onChallengeClick) {
        Text(
            text = "Challenge Character",
            color = ScheduleTitleColor,
            fontWeight = FontWeight.ExtraBold,
            fontSize = 16.sp
        )
    }
}

@Composable
fun ScheduleBreakthroughSection(onBreakthroughClick: () -> Unit) {
    ScheduleTappableCard(accentColor = BreakthroughAccent, onClick = onBreakthroughClick) {
        Text(
            text = "Breakthrough",
            color = ScheduleTitleColor,
            fontWeight = FontWeight.ExtraBold,
            fontSize = 16.sp
        )
    }
}

@Composable
fun SchedulePhantomZoneSection(onPhantomZoneClick: () -> Unit) {
    ScheduleTappableCard(accentColor = PhantomZoneAccent, onClick = onPhantomZoneClick) {
        Text(
            text = "Phantom Zone",
            color = ScheduleTitleColor,
            fontWeight = FontWeight.ExtraBold,
            fontSize = 16.sp
        )
    }
}

@Composable
fun ScheduleOnlineBattleSection(onOnlineBattleClick: () -> Unit) {
    ScheduleTappableCard(accentColor = OnlineBattleAccent, onClick = onOnlineBattleClick) {
        Text(
            text = "Online Battle",
            color = ScheduleTitleColor,
            fontWeight = FontWeight.ExtraBold,
            fontSize = 16.sp
        )
    }
}

@Composable
fun ScheduleSurvivorSection(onSurvivorClick: () -> Unit) {
    ScheduleTappableCard(accentColor = SurvivorAccent, onClick = onSurvivorClick) {
        Text(
            text = "Survivor Mode",
            color = ScheduleTitleColor,
            fontWeight = FontWeight.ExtraBold,
            fontSize = 16.sp
        )
    }
}

@Composable
fun ScheduleSignInBonusSection(onSignInBonusClick: () -> Unit) {
    ScheduleTappableCard(accentColor = SignInBonusAccent, onClick = onSignInBonusClick) {
        Text(
            text = "Sign-In Bonus",
            color = ScheduleTitleColor,
            fontWeight = FontWeight.ExtraBold,
            fontSize = 16.sp
        )
    }
}



// ------------- CHALLENGE SCREEN & HELPER FUNCTIONS ------------- //

@Composable
fun ChallengeScheduleScreen(onBack: () -> Unit) {
    BackHandler(onBack = onBack)
    val uniqueChallengeCharacters = ChallengeConfigStore.current.rotation
        .map { it.character }
        .distinct()
    var selectedCharacter by remember { mutableStateOf<CharacterCard?>(null) }
    // Created BEFORE the early return below so it outlives the list leaving the screen --
    // that's what lets the list reopen at the same spot after backing out of a character.
    val listScrollState = rememberScrollState()

    val currentSelection = selectedCharacter
    if (currentSelection != null) {
        ChallengeCharacterDetailScreen(
            character = currentSelection,
            onBack = { selectedCharacter = null }
        )
        return
    }

    Column(modifier = Modifier
        .fillMaxSize()
        .background(ScheduleBackground)
        .padding(16.dp)
        .verticalScroll(listScrollState)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                contentDescription = "Back",
                tint = ScheduleSubtitleColor,
                modifier = Modifier
                    .clickable(onClick = onBack)
                    .padding(4.dp)
            )
            Text(
                text = "Challenge Character",
                color = ScheduleTitleColor,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 17.sp
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        uniqueChallengeCharacters.forEach { character ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(ScheduleCardBackground)
                    .border(1.dp, ChallengeAccent.copy(alpha = 0.25f), RoundedCornerShape(12.dp))
                    .clickable { selectedCharacter = character }
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(character.imageResource),
                    contentDescription = character.displayName(),
                    modifier = Modifier
                        .width(48.dp)
                        .height(64.dp)
                        .clip(RoundedCornerShape(6.dp)),
                    contentScale = ContentScale.Fit
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = character.displayName(),
                    color = ScheduleTitleColor,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 14.sp,
                    modifier = Modifier.weight(1f)
                )
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                    contentDescription = null,
                    tint = ScheduleSubtitleColor
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

@Composable
fun ChallengeCharacterDetailScreen(character: CharacterCard, onBack: () -> Unit) {

    var showBattleDetails by remember { mutableStateOf(false) }
    BackHandler(onBack = onBack)
    if (showBattleDetails) {
        CharacterChallengeBattleScreen(
            character = character,
            onBack = { showBattleDetails = false })
        return
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(ScheduleBackground)
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                contentDescription = "Back",
                tint = ScheduleSubtitleColor,
                modifier = Modifier
                    .clickable(onClick = onBack)
                    .padding(4.dp)
            )
            Text(
                text = "Challenge Character",
                color = ScheduleTitleColor,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 17.sp
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .background(ScheduleCardBackground)
                .border(1.dp, ChallengeAccent.copy(alpha = 0.35f), RoundedCornerShape(16.dp))
                .padding(18.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(character.imageResource),
                contentDescription = character.displayName(),
                modifier = Modifier
                    .width(120.dp)
                    .height(150.dp)
                    .clip(RoundedCornerShape(10.dp)),
                contentScale = ContentScale.Fit
            )
            Spacer(modifier = Modifier.height(14.dp))
            Text(
                text = character.displayName(),
                color = ScheduleTitleColor,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 18.sp
            )
            Text(
                text = "Challenge Character",
                color = ScheduleSubtitleColor,
                fontSize = 12.sp
            )
            Spacer(modifier = Modifier.height(16.dp))

            val now = LocalDateTime.now()

            val pastOffset = previousChallengeOffsetFor(character, now)

            val nextOffset = nextChallengeOffsetFor(character, now)

            Text(
                text = "PAST APPEARANCE",
                color = ScheduleSubtitleColor,
                fontWeight = FontWeight.Bold,
                fontSize = 11.sp,
                letterSpacing = 0.5.sp,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(10.dp))
                    .background(ScheduleSubtitleColor.copy(alpha = 0.12f))
                    .padding(12.dp)
            ) {
                Text(
                    text = challengeDateRangeFromOffset(pastOffset, now = now),
                    color = ScheduleTitleColor,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "NEXT APPEARANCE",
                color = ChallengeAccent,
                fontWeight = FontWeight.Bold,
                fontSize = 11.sp,
                letterSpacing = 0.5.sp,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(10.dp))
                    .background(ChallengeAccent.copy(alpha = 0.12f))
                    .padding(12.dp)
            ) {
                Text(
                    text = if (nextOffset == 0) "This week" else "Upcoming",
                    color = ScheduleSubtitleColor,
                    fontSize = 11.sp
                )
                Text(
                    text = challengeDateRangeFromOffset(nextOffset, now = now),
                    color = ScheduleTitleColor,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp
                )
            }
            CharacterChallengeBattleInfo(character, onOpen = { showBattleDetails = true })
        }
    }
}


// ------------- BREAKTHROUGH SCREEN & HELPER FUNCTIONS ------------- //
@Composable
fun BreakthroughScheduleScreen(onBack: () -> Unit) {
    BackHandler(onBack = onBack)
    val config = BreakthroughConfigStore.current

    val uniqueGoldRotations = config.rotation.distinct()
    var selectedRotation by remember { mutableStateOf<GoldBreakthroughRotation?>(null) }

    val currentSelection = selectedRotation
    if (currentSelection != null) {
        GoldRotationDetailScreen(
            rotation = currentSelection,
            onBack = { selectedRotation = null }
        )
        return
    }

    Column(modifier = Modifier
        .fillMaxSize()
        .background(ScheduleBackground)
        .padding(16.dp)
        .verticalScroll(rememberScrollState())) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                contentDescription = "Back",
                tint = ScheduleSubtitleColor,
                modifier = Modifier
                    .clickable(onClick = onBack)
                    .padding(4.dp)
            )
            Text(
                text = "Breakthrough",
                color = ScheduleTitleColor,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 17.sp
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            listOf("Bronze", "Silver", "Gold").map { tier ->

                val assignedDays = DayOfWeek.values().filter { day ->
                    config.dailyTiers[day] == tier
                }

                val days = when {
                    assignedDays.isEmpty() -> "None"

                    assignedDays == listOf(
                        DayOfWeek.FRIDAY,
                        DayOfWeek.SATURDAY,
                        DayOfWeek.SUNDAY
                    ) -> "Fri-Sun"

                    else -> assignedDays.joinToString(", ") {
                        it.getDisplayName(TextStyle.SHORT, Locale.US)
                    }
                }

                val color = if (tier == "Gold") {
                    BreakthroughAccent
                } else {
                    ScheduleSubtitleColor
                }

                Triple(tier, days, color)

            }.forEach { (tier, days, color) ->
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(10.dp))
                        .background(ScheduleCardBackground)
                        .padding(10.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(text = tier, color = color, fontSize = 10.sp)
                    Text(
                        text = days,
                        color = ScheduleTitleColor,
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        ScheduleSectionLabel("Gold Rotations", BreakthroughAccent)
        Spacer(modifier = Modifier.height(10.dp))

        uniqueGoldRotations.forEach { rotation ->
            val rotationCharacters = rotation.characters.mapNotNull { characterName ->
                allCharacters.firstOrNull {
                    it.name == characterName && it.tier == Tier.Gold && it.variant == null
                } ?: allCharacters.firstOrNull {
                    it.name == characterName && it.tier == Tier.Gold
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(ScheduleCardBackground)
                    .border(1.dp, BreakthroughAccent.copy(alpha = 0.25f), RoundedCornerShape(12.dp))
                    .clickable { selectedRotation = rotation }
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    rotationCharacters.forEach { character ->
                        Image(
                            painter = painterResource(character.imageResource),
                            contentDescription = character.displayName(),
                            modifier = Modifier
                                .width(34.dp)
                                .height(46.dp)
                                .clip(RoundedCornerShape(5.dp)),
                            contentScale = ContentScale.Fit
                        )
                    }
                }
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = rotation.characters.joinToString(", "),
                    color = ScheduleTitleColor,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 12.5.sp,
                    modifier = Modifier.weight(1f)
                )
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                    contentDescription = null,
                    tint = ScheduleSubtitleColor
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

@Composable
fun GoldRotationDetailScreen(rotation: GoldBreakthroughRotation, onBack: () -> Unit) {
    BackHandler(onBack = onBack)
    val rotationCharacters = rotation.characters.mapNotNull { characterName ->
        allCharacters.firstOrNull {
            it.name == characterName && it.tier == Tier.Gold && it.variant == null
        } ?: allCharacters.firstOrNull {
            it.name == characterName && it.tier == Tier.Gold
        }
    }
    val now = LocalDateTime.now()

    val pastOffset = previousGoldRotationOffsetFor(rotation, now)

    val nextOffset = nextGoldRotationOffsetFor(rotation, now)

    Column(modifier = Modifier
        .fillMaxSize()
        .background(ScheduleBackground)
        .padding(16.dp)
        .verticalScroll(rememberScrollState())) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                contentDescription = "Back",
                tint = ScheduleSubtitleColor,
                modifier = Modifier
                    .clickable(onClick = onBack)
                    .padding(4.dp)
            )
            Text(
                text = "Gold Rotation",
                color = ScheduleTitleColor,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 17.sp
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .background(ScheduleCardBackground)
                .border(1.dp, BreakthroughAccent.copy(alpha = 0.35f), RoundedCornerShape(16.dp))
                .padding(18.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                rotationCharacters.forEach { character ->
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Image(
                            painter = painterResource(character.imageResource),
                            contentDescription = character.displayName(),
                            modifier = Modifier
                                .width(64.dp)
                                .height(84.dp)
                                .clip(RoundedCornerShape(8.dp)),
                            contentScale = ContentScale.Fit
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = character.name,
                            color = ScheduleTitleColor,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 11.sp,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "Gold breakthrough rotation",
                color = ScheduleSubtitleColor,
                fontSize = 12.sp
            )
            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "PAST ROTATION",
                color = ScheduleSubtitleColor,
                fontWeight = FontWeight.Bold,
                fontSize = 11.sp,
                letterSpacing = 0.5.sp,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(10.dp))
                    .background(ScheduleSubtitleColor.copy(alpha = 0.12f))
                    .padding(12.dp)
            ) {
                Text(
                    text = goldRotationDateRangeFromOffset(pastOffset, now = now),
                    color = ScheduleTitleColor,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "NEXT ROTATION",
                color = BreakthroughAccent,
                fontWeight = FontWeight.Bold,
                fontSize = 11.sp,
                letterSpacing = 0.5.sp,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(10.dp))
                    .background(BreakthroughAccent.copy(alpha = 0.12f))
                    .padding(12.dp)
            ) {
                Text(
                    text = if (nextOffset == 0) "This weekend" else "Upcoming",
                    color = ScheduleSubtitleColor,
                    fontSize = 11.sp
                )
                Text(
                    text = goldRotationDateRangeFromOffset(nextOffset),
                    color = ScheduleTitleColor,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp
                )
            }
        }
    }
}

// ------------- PHANTOM ZONE SCREEN & HELPER FUNCTIONS ------------- //

@Composable
fun PhantomZoneScheduleScreen(onBack: () -> Unit) {
    BackHandler(onBack = onBack)
    val uniquePhantomZoneStates = phantomZoneSchedule.distinct()
    var selectedState by remember { mutableStateOf<PhantomZoneRotation?>(null) }

    val currentSelection = selectedState
    if (currentSelection != null) {
        PhantomZoneDetailScreen(
            rotation = currentSelection,
            onBack = { selectedState = null }
        )
        return
    }

    Column(modifier = Modifier
        .fillMaxSize()
        .background(ScheduleBackground)
        .padding(16.dp)
        .verticalScroll(rememberScrollState())) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                contentDescription = "Back",
                tint = ScheduleSubtitleColor,
                modifier = Modifier
                    .clickable(onClick = onBack)
                    .padding(4.dp)
            )
            Text(
                text = "Phantom Zone",
                color = ScheduleTitleColor,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 17.sp
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        uniquePhantomZoneStates.forEach { state ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(ScheduleCardBackground)
                    .border(1.dp, PhantomZoneAccent.copy(alpha = 0.25f), RoundedCornerShape(12.dp))
                    .clickable { selectedState = state }
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(R.drawable.phantom_zone),
                    contentDescription = "Phantom Zone",
                    modifier = Modifier
                        .width(48.dp)
                        .height(48.dp)
                        .clip(RoundedCornerShape(8.dp)),
                    contentScale = ContentScale.Fit
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = state.status,
                    color = ScheduleTitleColor,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 14.sp,
                    modifier = Modifier.weight(1f)
                )
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                    contentDescription = null,
                    tint = ScheduleSubtitleColor
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

@Composable
fun PhantomZoneDetailScreen(rotation: PhantomZoneRotation, onBack: () -> Unit) {
    BackHandler(onBack = onBack)
    val now = LocalDateTime.now()

    val pastOffset = previousPhantomZoneOffsetFor(rotation, now)

    val nextOffset = nextPhantomZoneOffsetFor(rotation, now)

    Column(modifier = Modifier
        .fillMaxSize()
        .background(ScheduleBackground)
        .padding(16.dp)
        .verticalScroll(rememberScrollState())) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                contentDescription = "Back",
                tint = ScheduleSubtitleColor,
                modifier = Modifier
                    .clickable(onClick = onBack)
                    .padding(4.dp)
            )
            Text(
                text = "Phantom Zone",
                color = ScheduleTitleColor,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 17.sp
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .background(ScheduleCardBackground)
                .border(1.dp, PhantomZoneAccent.copy(alpha = 0.35f), RoundedCornerShape(16.dp))
                .padding(18.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(R.drawable.phantom_zone),
                contentDescription = "Phantom Zone",
                modifier = Modifier
                    .width(120.dp)
                    .height(120.dp)
                    .clip(RoundedCornerShape(10.dp)),
                contentScale = ContentScale.Fit
            )
            Spacer(modifier = Modifier.height(14.dp))
            Text(
                text = rotation.status,
                color = ScheduleTitleColor,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 18.sp
            )
            Text(
                text = "Phantom Zone",
                color = ScheduleSubtitleColor,
                fontSize = 12.sp
            )
            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "PAST",
                color = ScheduleSubtitleColor,
                fontWeight = FontWeight.Bold,
                fontSize = 11.sp,
                letterSpacing = 0.5.sp,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(10.dp))
                    .background(ScheduleSubtitleColor.copy(alpha = 0.12f))
                    .padding(12.dp)
            ) {
                Text(
                    text = phantomZoneDateRangeFromOffset(pastOffset, now = now),
                    color = ScheduleTitleColor,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "NEXT",
                color = PhantomZoneAccent,
                fontWeight = FontWeight.Bold,
                fontSize = 11.sp,
                letterSpacing = 0.5.sp,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(10.dp))
                    .background(PhantomZoneAccent.copy(alpha = 0.12f))
                    .padding(12.dp)
            ) {
                Text(
                    text = if (nextOffset == 0) "Current" else "Upcoming",
                    color = ScheduleSubtitleColor,
                    fontSize = 11.sp
                )
                Text(
                    text = phantomZoneDateRangeFromOffset(nextOffset, now = now),
                    color = ScheduleTitleColor,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp
                )
            }
        }
    }
}


// ------------- ONLINE BATTLE SCREEN & HELPER FUNCTIONS ------------- //

@Composable
fun OnlineBattleScheduleScreen(onBack: () -> Unit) {
    BackHandler(onBack = onBack)
    val uniqueOnlineBattles = OnlineBattleConfigStore.current.rotation
        .distinct()
    var selectedBattle by remember { mutableStateOf<OnlineBattleRotation?>(null) }

    val currentSelection = selectedBattle
    if (currentSelection != null) {
        OnlineBattleDetailScreen(
            rotation = currentSelection,
            onBack = { selectedBattle = null }
        )
        return
    }

    Column(modifier = Modifier
        .fillMaxSize()
        .background(ScheduleBackground)
        .padding(16.dp)
        .verticalScroll(rememberScrollState())) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                contentDescription = "Back",
                tint = ScheduleSubtitleColor,
                modifier = Modifier
                    .clickable(onClick = onBack)
                    .padding(4.dp)
            )
            Text(
                text = "Online Battle",
                color = ScheduleTitleColor,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 17.sp
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        uniqueOnlineBattles.forEach { battle ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(ScheduleCardBackground)
                    .border(1.dp, OnlineBattleAccent.copy(alpha = 0.25f), RoundedCornerShape(12.dp))
                    .clickable { selectedBattle = battle }
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(battle.imageResource),
                    contentDescription = battle.reward,
                    modifier = Modifier
                        .width(48.dp)
                        .height(48.dp)
                        .clip(RoundedCornerShape(8.dp)),
                    contentScale = ContentScale.Fit
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = battle.reward,
                    color = ScheduleTitleColor,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 14.sp,
                    modifier = Modifier.weight(1f)
                )
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                    contentDescription = null,
                    tint = ScheduleSubtitleColor
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

@Composable
fun OnlineBattleDetailScreen(rotation: OnlineBattleRotation, onBack: () -> Unit) {
    BackHandler(onBack = onBack)
    val now = LocalDateTime.now()

    val pastOffset = previousOnlineBattleOffsetFor(rotation, now)

    val nextOffset = nextOnlineBattleOffsetFor(rotation, now)

    Column(modifier = Modifier
        .fillMaxSize()
        .background(ScheduleBackground)
        .padding(16.dp)
        .verticalScroll(rememberScrollState())) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                contentDescription = "Back",
                tint = ScheduleSubtitleColor,
                modifier = Modifier
                    .clickable(onClick = onBack)
                    .padding(4.dp)
            )
            Text(
                text = "Online Battle",
                color = ScheduleTitleColor,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 17.sp
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .background(ScheduleCardBackground)
                .border(1.dp, OnlineBattleAccent.copy(alpha = 0.35f), RoundedCornerShape(16.dp))
                .padding(18.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(rotation.imageResource),
                contentDescription = rotation.reward,
                modifier = Modifier
                    .width(120.dp)
                    .height(120.dp)
                    .clip(RoundedCornerShape(10.dp)),
                contentScale = ContentScale.Fit
            )
            Spacer(modifier = Modifier.height(14.dp))
            Text(
                text = rotation.reward,
                color = ScheduleTitleColor,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 18.sp
            )
            Text(
                text = "Online Battle",
                color = ScheduleSubtitleColor,
                fontSize = 12.sp
            )
            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "PAST APPEARANCE",
                color = ScheduleSubtitleColor,
                fontWeight = FontWeight.Bold,
                fontSize = 11.sp,
                letterSpacing = 0.5.sp,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(10.dp))
                    .background(ScheduleSubtitleColor.copy(alpha = 0.12f))
                    .padding(12.dp)
            ) {
                Text(
                    text = onlineBattleDateRangeFromOffset(pastOffset, now = now),
                    color = ScheduleTitleColor,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "NEXT APPEARANCE",
                color = OnlineBattleAccent,
                fontWeight = FontWeight.Bold,
                fontSize = 11.sp,
                letterSpacing = 0.5.sp,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(10.dp))
                    .background(OnlineBattleAccent.copy(alpha = 0.12f))
                    .padding(12.dp)
            ) {
                Text(
                    text = if (nextOffset == 0) "This week" else "Upcoming",
                    color = ScheduleSubtitleColor,
                    fontSize = 11.sp
                )
                Text(
                    text = onlineBattleDateRangeFromOffset(nextOffset, now = now),
                    color = ScheduleTitleColor,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp
                )
            }
        }
    }
}

// ------------- SURVIVOR SCREEN & HELPER FUNCTIONS ------------- //

@Composable
fun SurvivorScheduleScreen(onBack: () -> Unit) {
    BackHandler(onBack = onBack)
    val uniqueSurvivorSets = SurvivorConfigStore.current.rotation
        .distinct()
    var selectedSet by remember { mutableStateOf<SurvivorRotation?>(null) }

    val currentSelection = selectedSet
    if (currentSelection != null) {
        SurvivorDetailScreen(
            rotation = currentSelection,
            onBack = { selectedSet = null }
        )
        return
    }

    Column(modifier = Modifier
        .fillMaxSize()
        .background(ScheduleBackground)
        .padding(16.dp)
        .verticalScroll(rememberScrollState())) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                contentDescription = "Back",
                tint = ScheduleSubtitleColor,
                modifier = Modifier
                    .clickable(onClick = onBack)
                    .padding(4.dp)
            )
            Text(
                text = "Survivor Mode",
                color = ScheduleTitleColor,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 17.sp
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        uniqueSurvivorSets.forEach { survivorSet ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(ScheduleCardBackground)
                    .border(1.dp, SurvivorAccent.copy(alpha = 0.25f), RoundedCornerShape(12.dp))
                    .clickable { selectedSet = survivorSet }
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(survivorSet.imageResource),
                    contentDescription = survivorSet.gearSet,
                    modifier = Modifier
                        .width(56.dp)
                        .height(42.dp)
                        .clip(RoundedCornerShape(8.dp)),
                    contentScale = ContentScale.Fit
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = survivorSet.gearSet,
                    color = ScheduleTitleColor,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 14.sp,
                    modifier = Modifier.weight(1f)
                )
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                    contentDescription = null,
                    tint = ScheduleSubtitleColor
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

@Composable
fun SurvivorDetailScreen(rotation: SurvivorRotation, onBack: () -> Unit) {
    BackHandler(onBack = onBack)
    val now = LocalDateTime.now()

    val pastOffset = previousSurvivorOffsetFor(rotation, now)

    val nextOffset = nextSurvivorOffsetFor(rotation, now)

    Column(modifier = Modifier
        .fillMaxSize()
        .background(ScheduleBackground)
        .padding(16.dp)
        .verticalScroll(rememberScrollState())) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                contentDescription = "Back",
                tint = ScheduleSubtitleColor,
                modifier = Modifier
                    .clickable(onClick = onBack)
                    .padding(4.dp)
            )
            Text(
                text = "Survivor Mode",
                color = ScheduleTitleColor,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 17.sp
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .background(ScheduleCardBackground)
                .border(1.dp, SurvivorAccent.copy(alpha = 0.35f), RoundedCornerShape(16.dp))
                .padding(18.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(rotation.imageResource),
                contentDescription = rotation.gearSet,
                modifier = Modifier
                    .width(160.dp)
                    .height(110.dp)
                    .clip(RoundedCornerShape(10.dp)),
                contentScale = ContentScale.Fit
            )
            Spacer(modifier = Modifier.height(14.dp))
            Text(
                text = rotation.gearSet,
                color = ScheduleTitleColor,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 18.sp
            )
            Text(
                text = "Survivor Mode",
                color = ScheduleSubtitleColor,
                fontSize = 12.sp
            )
            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "PAST APPEARANCE",
                color = ScheduleSubtitleColor,
                fontWeight = FontWeight.Bold,
                fontSize = 11.sp,
                letterSpacing = 0.5.sp,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(10.dp))
                    .background(ScheduleSubtitleColor.copy(alpha = 0.12f))
                    .padding(12.dp)
            ) {
                Text(
                    text = survivorDateRangeFromOffset(pastOffset, now = now),
                    color = ScheduleTitleColor,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "NEXT APPEARANCE",
                color = SurvivorAccent,
                fontWeight = FontWeight.Bold,
                fontSize = 11.sp,
                letterSpacing = 0.5.sp,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(10.dp))
                    .background(SurvivorAccent.copy(alpha = 0.12f))
                    .padding(12.dp)
            ) {
                Text(
                    text = if (nextOffset == 0) "This block" else "Upcoming",
                    color = ScheduleSubtitleColor,
                    fontSize = 11.sp
                )
                Text(
                    text = survivorDateRangeFromOffset(nextOffset, now = now),
                    color = ScheduleTitleColor,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp
                )
            }
        }
    }
}

// ------------- SIGN-IN BONUS SCREEN ------------- //
// Not a rotation like the sections above -- a fixed 80-day sequence, so there's no
// past/next-offset date math here, just a plain scrollable list of every day.

@Composable
fun SignInBonusScheduleScreen(onBack: () -> Unit) {
    BackHandler(onBack = onBack)
    Column(modifier = Modifier
        .fillMaxSize()
        .background(ScheduleBackground)
        .padding(16.dp)
        .verticalScroll(rememberScrollState())) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                contentDescription = "Back",
                tint = ScheduleSubtitleColor,
                modifier = Modifier
                    .clickable(onClick = onBack)
                    .padding(4.dp)
            )
            Text(
                text = "Sign-In Bonus",
                color = ScheduleTitleColor,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 17.sp
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        signInBonusSchedule.forEach { bonusDay ->
            if (bonusDay.day != 1 && (bonusDay.day - 1) % 10 == 0) {
                HorizontalDivider(
                    color = ScheduleSubtitleColor.copy(alpha = 0.15f),
                    modifier = Modifier.padding(vertical = 6.dp)
                )
            }

            if (bonusDay.currency == null) {
                val character = signInBonusCharacterFor(bonusDay.day)

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(10.dp))
                        .background(ScheduleCardBackground)
                        .border(1.dp, SignInBonusAccent.copy(alpha = 0.4f), RoundedCornerShape(10.dp))
                        .padding(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "DAY ${bonusDay.day}",
                        color = SignInBonusAccent,
                        fontWeight = FontWeight.Bold,
                        fontSize = 11.sp,
                        modifier = Modifier.width(60.dp)
                    )
                    if (character != null) {
                        Image(
                            painter = painterResource(character.imageResource),
                            contentDescription = character.displayName(),
                            modifier = Modifier
                                .width(32.dp)
                                .height(42.dp)
                                .clip(RoundedCornerShape(6.dp)),
                            contentScale = ContentScale.Fit
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = character.displayName(),
                            color = ScheduleTitleColor,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 13.sp
                        )
                    } else {
                        Text(
                            text = "Not entered yet",
                            color = ScheduleSubtitleColor,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 13.sp
                        )
                    }
                }
            } else {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(10.dp))
                        .background(ScheduleCardBackground)
                        .padding(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "DAY ${bonusDay.day}",
                        color = ScheduleSubtitleColor,
                        fontWeight = FontWeight.Bold,
                        fontSize = 11.sp,
                        modifier = Modifier.width(60.dp)
                    )
                    val currency = bonusDay.currency
                    if (currency?.iconRes != null) {
                        Image(
                            painter = painterResource(currency.iconRes),
                            contentDescription = currency.label,
                            modifier = Modifier.width(20.dp).height(20.dp),
                            contentScale = ContentScale.Fit
                        )
                    } else {
                        Column(
                            modifier = Modifier
                                .width(20.dp)
                                .height(20.dp)
                                .clip(RoundedCornerShape(4.dp))
                                .background(ScheduleSubtitleColor.copy(alpha = 0.15f))
                        ) {}
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = bonusDay.amountText ?: "",
                        color = ScheduleTitleColor,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 13.sp
                    )
                }
            }
            Spacer(modifier = Modifier.height(6.dp))
        }
    }
}