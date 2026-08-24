package com.example.injusticearchive

import android.media.Image
import android.util.Log
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import java.time.LocalDateTime

// ------------------- HOME TAB ------------------- //

@Composable
fun HomeSectionImage(imageResource: Int, contentDescription: String, imageSize: Dp = 130.dp) {
    Box(modifier = Modifier.size(imageSize), contentAlignment = Alignment.Center)
    {
        Image(painter = painterResource(imageResource), contentDescription, modifier = Modifier.fillMaxSize(), contentScale = ContentScale.Fit)
    }
}

@Composable
fun HomeCharacterImage(character: CharacterCard) {
    Image(painter = painterResource(character.imageResource), contentDescription = character.displayName(),
        modifier = Modifier
            .width(110.dp)
            .height(148.dp),
        contentScale = ContentScale.Fit)
}

@Composable
fun HomeWideSectionImage(imageResource: Int, contentDescription: String) {
    Box(modifier = Modifier
        .width(300.dp)
        .height(280.dp),
        contentAlignment = Alignment.Center) {

        Image(painter = painterResource(imageResource), contentDescription = contentDescription,
            modifier = Modifier.fillMaxSize(), contentScale = ContentScale.Fit)
    }
}

@Composable
fun HomeScreen() {
    Column(modifier = Modifier.padding(horizontal = 16.dp)) {

        ChallengeCharacterSection()

        PhantomZoneSection()
        Spacer(modifier = Modifier.height(24.dp))

        BreakthroughSection()
        Spacer(modifier = Modifier.height(24.dp))

        OnlineSection()
        Spacer(modifier = Modifier.height(24.dp))

        SurvivorSection()
    }
}
@Composable
fun ChallengeCharacterSection() {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {

        val currentChallenge = getCurrentChallenge(LocalDateTime.now())

        Column {
            SectionHeader("Challenge Character")


            Text(currentChallenge.character.displayName())
            Text(challengeDateRange(challengeSchedule.indexOf(currentChallenge)))
        }
        Box(modifier = Modifier.width(220.dp), contentAlignment = Alignment.Center) {
            Row(horizontalArrangement = Arrangement.spacedBy(1.dp))
            {
                HomeCharacterImage(currentChallenge.character)
            }
        }
    }
}
@Composable
fun PhantomZoneSection() {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
        Column {
            SectionHeader("Phantom Zone")
            val currentPhantomZone = getCurrentPhantomZone(LocalDateTime.now())
            Spacer(modifier = Modifier.height(2.dp))

            Text(currentPhantomZone.status)
            Text(phantomZoneDateRangeFromOffset(0))
        }
        Box(modifier = Modifier.width(220.dp), contentAlignment = Alignment.Center) {
            HomeSectionImage(
                imageResource = R.drawable.phantom_zone,
                contentDescription = "Phantom Zone"
            )
        }
    }
}
@Composable
fun BreakthroughSection() {
    val todayTier = getTodayBreakthroughTier(LocalDateTime.now())
    val goldLabel = getBreakthroughGoldLabel(LocalDateTime.now())
    val displayGoldRotation = getDisplayGoldBreakthrough(LocalDateTime.now())

    val breakthroughCharacters = displayGoldRotation.characters.mapNotNull { characterName ->
        allCharacters.firstOrNull {
            it.name == characterName &&
            it.tier == Tier.Gold &&
            it.variant == null
    } ?: allCharacters.firstOrNull {
        it.name == characterName && it.tier == Tier.Gold
    }
    }

    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically)
    {
        Column {
            SectionHeader("Breakthrough")

            Spacer(modifier = Modifier.height(2.dp))
            Text(todayTier)

            Spacer(modifier = Modifier.height(6.dp))

            Text(goldLabel, fontStyle = FontStyle.Italic, fontWeight = FontWeight.SemiBold)
            Text(displayGoldRotation.characters.joinToString(" | "))

        }

        Box(modifier = Modifier.width(220.dp), contentAlignment = Alignment.Center) {
            Row(horizontalArrangement = Arrangement.spacedBy(1.dp))
            {
                breakthroughCharacters.forEach { character ->
                    Image(painter = painterResource(character.imageResource),
                        contentDescription = character.displayName(), modifier = Modifier
                            .width(55.dp)
                            .height(90.dp),
                        contentScale = ContentScale.Fit
                    )
                }
         }
        }
    }
}

@Composable
fun OnlineSection() {
    val currentOnlineBattle = getCurrentOnlineBattle(LocalDateTime.now())
    val currentOnlineBattleIndex = onlineBattleSchedule.indexOf(currentOnlineBattle)
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
        Column {
            SectionHeader("Online Battle")

            Spacer(modifier = Modifier.height(2.dp))
            Text(currentOnlineBattle.reward)
            Text(onlineBattleDateRange(currentOnlineBattleIndex))
        }
        Box(modifier = Modifier.width(220.dp), contentAlignment = Alignment.Center) {
            HomeSectionImage(
                imageResource = currentOnlineBattle.imageResource,
                contentDescription = currentOnlineBattle.reward,
                imageSize = 100.dp
            )
        }
    }
}
@Composable
fun SurvivorSection() {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
        val currentSurvivor = getCurrentSurvivor(LocalDateTime.now())
        val currentSurvivorIndex = survivorSchedule.indexOf(currentSurvivor)
        Column {
            SectionHeader("Survivor")

            Spacer(modifier = Modifier.height(2.dp))
            Text(currentSurvivor.gearSet)
            Text(survivorDateRange(currentSurvivorIndex))
        }
        Box(modifier = Modifier.width(220.dp), contentAlignment = Alignment.Center) {
            HomeWideSectionImage(
                imageResource = currentSurvivor.imageResource,
                contentDescription = currentSurvivor.gearSet
            )
        }
    }
}