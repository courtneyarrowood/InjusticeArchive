package com.example.injusticearchive

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.time.LocalDateTime

// ------------------- HOME TAB (dark, image-overlay style) ------------------- //

private val ScreenBackground = Color(0xFF0A0A12)
private val CardBackground = Color(0xFF15151F)
private val CardBorder = Color(0xFF2A2A38)

private val ChallengeAccent = Color(0xFFB388FF)
private val PhantomZoneAccent = Color(0xFF64B5F6)
private val BreakthroughAccent = Color(0xFFFFD54F)
private val OnlineBattleAccent = Color(0xFF4DD0E1)
private val SurvivorAccent = Color(0xFFEF5350)

private val TitleColor = Color.White
private val SubtitleColor = Color(0xFFC7C7D1)

private val ScrimBrush = Brush.verticalGradient(
    colorStops = arrayOf(
        0.0f to Color.Transparent,
        0.45f to Color.Transparent,
        1.0f to Color.Black.copy(alpha = 0.82f)
    )
)

@Composable
fun SectionLabel(text: String, color: Color) {
    Text(
        text = text.uppercase(),
        color = color,
        fontWeight = FontWeight.Bold,
        fontSize = 11.sp,
        letterSpacing = 0.5.sp
    )
}

// ---- Full-bleed banner card: image fills the card, text overlays the bottom ----
@Composable
fun BannerCard(
    imageResource: Int,
    contentDescription: String?,
    height: Dp,
    labelColor: Color,
    label: String,
    title: String,
    subtitle: String,
    imageAlignment: Alignment = Alignment.Center
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(height)
            .clip(RoundedCornerShape(16.dp))
            .background(CardBackground)
            .border(1.dp, labelColor.copy(alpha = 0.35f), RoundedCornerShape(16.dp))
    ) {
        Image(
            painter = painterResource(imageResource),
            contentDescription = contentDescription,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Fit,
            alignment = imageAlignment
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(ScrimBrush)
        )
        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(horizontal = 18.dp, vertical = 16.dp)
        ) {
            SectionLabel(label, labelColor)
            Text(
                text = title,
                color = TitleColor,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 21.sp
            )
            Text(
                text = subtitle,
                color = SubtitleColor,
                fontSize = 12.5.sp
            )
        }
    }
}

@Composable
fun HomeScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(ScreenBackground)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        Text(
            text = "\u2192 INJUSTICE ARCHIVE \u2190",
            color = Color(0xFFB388FF),
            fontWeight = FontWeight.SemiBold,
            fontSize = 13.sp,
            letterSpacing = 2.sp,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            textAlign = TextAlign.Center
        )

        ChallengeCharacterSection()
        Spacer(modifier = Modifier.height(10.dp))

        PhantomZoneSection()
        Spacer(modifier = Modifier.height(10.dp))

        BreakthroughSection()
        Spacer(modifier = Modifier.height(10.dp))

        OnlineSection()
        Spacer(modifier = Modifier.height(10.dp))

        SurvivorSection()
    }
}

@Composable
fun ChallengeCharacterSection() {
    val currentChallenge = getCurrentChallenge(LocalDateTime.now())
    BannerCard(
        imageResource = currentChallenge.character.imageResource,
        contentDescription = currentChallenge.character.displayName(),
        height = 220.dp,
        labelColor = ChallengeAccent,
        label = "Challenge Character",
        title = currentChallenge.character.displayName(),
        subtitle = challengeDateRange(challengeSchedule.indexOf(currentChallenge)),
        imageAlignment = Alignment.TopCenter
    )
}

@Composable
fun PhantomZoneSection() {
    val currentPhantomZone = getCurrentPhantomZone(LocalDateTime.now())
    BannerCard(
        imageResource = R.drawable.phantom_zone,
        contentDescription = "Phantom Zone",
        height = 170.dp,
        labelColor = PhantomZoneAccent,
        label = "Phantom Zone",
        title = currentPhantomZone.status,
        subtitle = phantomZoneDateRangeFromOffset(0)
    )
}

@Composable
fun BreakthroughSection() {
    val todayTier = getTodayBreakthroughTier(LocalDateTime.now())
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

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(CardBackground)
            .border(1.dp, BreakthroughAccent.copy(alpha = 0.35f), RoundedCornerShape(16.dp))
            .padding(18.dp)
    ) {
        Column {
            SectionLabel("Breakthrough", BreakthroughAccent)
            Text(
                text = todayTier,
                color = TitleColor,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 21.sp,
                modifier = Modifier.padding(top = 3.dp, bottom = 10.dp)
            )
            SectionLabel(getBreakthroughGoldLabel(LocalDateTime.now()), SubtitleColor)
            Spacer(modifier = Modifier.height(10.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp, Alignment.CenterHorizontally)
            ) {
                breakthroughCharacters.forEach { character ->
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Box(
                            modifier = Modifier
                                .width(72.dp)
                                .height(96.dp)
                                .clip(RoundedCornerShape(8.dp))
                        ) {
                            Image(
                                painter = painterResource(character.imageResource),
                                contentDescription = character.displayName(),
                                modifier = Modifier.fillMaxSize(),
                                contentScale = ContentScale.Fit
                            )
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = character.name,
                            color = TitleColor,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 11.sp,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun OnlineSection() {
    val currentOnlineBattle = getCurrentOnlineBattle(LocalDateTime.now())
    BannerCard(
        imageResource = currentOnlineBattle.imageResource,
        contentDescription = currentOnlineBattle.reward,
        height = 170.dp,
        labelColor = OnlineBattleAccent,
        label = "Online Battle",
        title = currentOnlineBattle.reward,
        subtitle = onlineBattleDateRangeFromOffset(0),
        imageAlignment = Alignment.TopCenter
    )
}

@Composable
fun SurvivorSection() {
    val currentSurvivor = getCurrentSurvivor(LocalDateTime.now())
    BannerCard(
        imageResource = currentSurvivor.imageResource,
        contentDescription = currentSurvivor.gearSet,
        height = 150.dp,
        labelColor = SurvivorAccent,
        label = "Survivor Mode",
        title = currentSurvivor.gearSet,
        subtitle = survivorDateRangeFromOffset(0)
    )
}