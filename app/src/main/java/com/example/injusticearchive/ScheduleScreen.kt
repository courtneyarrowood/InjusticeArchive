package com.example.injusticearchive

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
import androidx.compose.material3.TextButton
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
import java.time.LocalDateTime
import java.time.format.TextStyle
import java.time.temporal.ChronoUnit
import java.util.Locale

// ------------------- SCHEDULE TAB (dark, tappable accent cards) ------------------- //

private val ScheduleBackground = Color(0xFF0A0A12)
private val ScheduleCardBackground = Color(0xFF15151F)

private val ChallengeAccent = Color(0xFFB388FF)
private val PhantomZoneAccent = Color(0xFF64B5F6)
private val BreakthroughAccent = Color(0xFFFFD54F)
private val OnlineBattleAccent = Color(0xFF4DD0E1)
private val SurvivorAccent = Color(0xFFEF5350)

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
fun ScheduleScreen(onChallengeClick: () -> Unit, onBreakthroughClick: () -> Unit, onPhantomZoneClick: () -> Unit, onOnlineBattleClick: () -> Unit, onSurvivorClick: () -> Unit) {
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



// ------------- CHALLENGE SCREEN & HELPER FUNCTIONS ------------- //

@Composable
fun ChallengeScheduleScreen(onBack: () -> Unit) {
    val uniqueChallengeCharacters = remember { challengeSchedule.map { it.character }.distinct() }
    var selectedCharacter by remember { mutableStateOf<CharacterCard?>(null) }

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

            val pastOffset = remember(character) { previousChallengeOffsetFor(character, LocalDateTime.now()) }
            val nextOffset = remember(character) { nextChallengeOffsetFor(character, LocalDateTime.now()) }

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
                    text = challengeDateRangeFromOffset(pastOffset),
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
                    text = challengeDateRangeFromOffset(nextOffset),
                    color = ScheduleTitleColor,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp
                )
            }
        }
    }
}

// ------------- BREAKTHROUGH SCREEN & HELPER FUNCTIONS ------------- //
@Composable
fun BreakthroughScheduleScreen(onBack: () -> Unit) {
    val uniqueGoldRotations = remember { goldBreakthroughRotation.distinct() }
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
            listOf(
                Triple("Bronze", "Mon, Wed", ScheduleSubtitleColor),
                Triple("Silver", "Tue, Thu", ScheduleSubtitleColor),
                Triple("Gold", "Fri-Sun", BreakthroughAccent)
            ).forEach { (tier, days, color) ->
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
    val rotationCharacters = rotation.characters.mapNotNull { characterName ->
        allCharacters.firstOrNull {
            it.name == characterName && it.tier == Tier.Gold && it.variant == null
        } ?: allCharacters.firstOrNull {
            it.name == characterName && it.tier == Tier.Gold
        }
    }
    val pastOffset = remember(rotation) { previousGoldRotationOffsetFor(rotation, LocalDateTime.now()) }
    val nextOffset = remember(rotation) { nextGoldRotationOffsetFor(rotation, LocalDateTime.now()) }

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
                    text = goldRotationDateRangeFromOffset(pastOffset),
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
    val uniquePhantomZoneStates = remember { phantomZoneSchedule.distinct() }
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
    val pastOffset = remember(rotation) { previousPhantomZoneOffsetFor(rotation, LocalDateTime.now()) }
    val nextOffset = remember(rotation) { nextPhantomZoneOffsetFor(rotation, LocalDateTime.now()) }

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
                    text = phantomZoneDateRangeFromOffset(pastOffset),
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
                    text = phantomZoneDateRangeFromOffset(nextOffset),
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
    val uniqueOnlineBattles = remember { onlineBattleSchedule.distinct() }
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
    val pastOffset = remember(rotation) { previousOnlineBattleOffsetFor(rotation, LocalDateTime.now()) }
    val nextOffset = remember(rotation) { nextOnlineBattleOffsetFor(rotation, LocalDateTime.now()) }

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
                    text = onlineBattleDateRangeFromOffset(pastOffset),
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
                    text = onlineBattleDateRangeFromOffset(nextOffset),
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
    val uniqueSurvivorSets = remember { survivorSchedule.distinct() }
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
    val pastOffset = remember(rotation) { previousSurvivorOffsetFor(rotation, LocalDateTime.now()) }
    val nextOffset = remember(rotation) { nextSurvivorOffsetFor(rotation, LocalDateTime.now()) }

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
                    text = survivorDateRangeFromOffset(pastOffset),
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
                    text = survivorDateRangeFromOffset(nextOffset),
                    color = ScheduleTitleColor,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp
                )
            }
        }
    }
}

fun survivorDateRangeFromOffset(offset: Int): String {
    val anchorStart = LocalDateTime.of(2026,6,24,8,0)
    val now = LocalDateTime.now()
    val hoursSinceAnchor = ChronoUnit.HOURS.between(anchorStart, now)
    val blocksSinceAnchor = hoursSinceAnchor / 336

    val start = anchorStart.plusDays((blocksSinceAnchor + offset) * 14)
    val end = start.plusDays(14).minusMinutes(1)
    val startMonth = start.month.getDisplayName(TextStyle.FULL, Locale.US)
    val endMonth = end.month.getDisplayName(TextStyle.FULL, Locale.US)

    if (start.year == end.year) {
        return "${startMonth} ${start.dayOfMonth} - ${endMonth} ${end.dayOfMonth}, ${end.year}"
    } else {
        return "${startMonth} ${start.dayOfMonth} ${start.year} - ${endMonth} ${end.dayOfMonth}, ${end.year}"
    }
}