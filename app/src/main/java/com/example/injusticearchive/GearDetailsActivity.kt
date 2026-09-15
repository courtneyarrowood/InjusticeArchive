package com.example.injusticearchive

import androidx.compose.material.icons.filled.ArrowBack
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class GearDetailsActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val gearId = intent.getStringExtra(EXTRA_GEAR_ID)
        val item = gearId?.let { GearRepository.byId(it) }

        setContent {
            GearDetailsScreen(item = item, onBack = { finish() })
        }
    }
}

@Composable
fun GearDetailsScreen(
    item: GearItem?,
    onBack: () -> Unit
) {
    Scaffold(containerColor = ScreenBg) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(ScreenBg)
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            if (item == null) {
                Text(
                    text = "Gear not found.",
                    color = EmptyStateColor,
                    fontSize = 13.sp
                )
                return@Scaffold
            }

            val style = tierStyles.getValue(item.tier)
            val evolvesTo = GearRepository.evolvesTo(item)

            GearDetailsHeader(
                title = "${style.label} gear",
                titleColor = style.accent,
                onBack = onBack
            )

            Spacer(modifier = Modifier.padding(top = 14.dp))

            if (evolvesTo != null) {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    GearStatCard(
                        modifier = Modifier.weight(1f),
                        name = item.name,
                        stateLabel = "Base",
                        tier = item.tier,
                        stats = item.baseStats,
                        accent = TileBorderDefault,
                        highlighted = false,
                        imageRes = item.imageRes
                    )
                    GearStatCard(
                        modifier = Modifier.weight(1f),
                        name = evolvesTo.name,
                        stateLabel = "Maxed",
                        tier = evolvesTo.tier,
                        stats = evolvesTo.maxedStats,
                        accent = tierStyles.getValue(evolvesTo.tier).accent,
                        highlighted = true,
                        imageRes = evolvesTo.imageRes
                    )
                }
            } else if (item.evolvesToId != null) {
                // evolvesToId is set, but that successor GearItem hasn't been added to
                // GearRepository yet — show this item's own base vs. maxed instead of
                // silently dropping baseStats, until the real successor entry exists.
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    GearStatCard(
                        modifier = Modifier.weight(1f),
                        name = item.name,
                        stateLabel = "Base",
                        tier = item.tier,
                        stats = item.baseStats,
                        accent = TileBorderDefault,
                        highlighted = false,
                        imageRes = item.imageRes
                    )
                    GearStatCard(
                        modifier = Modifier.weight(1f),
                        name = item.name,
                        stateLabel = "Maxed (pending evolution)",
                        tier = item.tier,
                        stats = item.maxedStats,
                        accent = style.accent,
                        highlighted = true,
                        imageRes = item.imageRes
                    )
                }
            } else {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    GearStatCard(
                        modifier = Modifier.weight(1f),
                        name = item.name,
                        stateLabel = "Base",
                        tier = item.tier,
                        stats = item.baseStats,
                        accent = TileBorderDefault,
                        highlighted = false,
                        imageRes = item.imageRes
                    )
                    GearStatCard(
                        modifier = Modifier.weight(1f),
                        name = item.name,
                        stateLabel = "Maxed",
                        tier = item.tier,
                        stats = item.maxedStats,
                        accent = style.accent,
                        highlighted = true,
                        imageRes = item.imageRes
                    )
                }
            }
        }
    }
}

@Composable
private fun GearDetailsHeader(
    title: String,
    titleColor: Color,
    onBack: () -> Unit
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.clickable { onBack() }
    ) {
        Icon(
            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
            contentDescription = "Back",
            tint = TileTitleColor
        )
        Spacer(modifier = Modifier.padding(start = 6.dp))
        Text(
            text = title,
            color = titleColor,
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium
        )
    }
}

@Composable
private fun GearStatCard(
    modifier: Modifier = Modifier,
    name: String,
    stateLabel: String,
    tier: GearTier,
    stats: List<String>,
    accent: Color,
    highlighted: Boolean,
    imageRes: Int? = null
) {
    val borderWidth = if (highlighted) 1.dp else 1.dp
    val borderColor = accent

    Column(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .border(BorderStroke(borderWidth, borderColor), RoundedCornerShape(12.dp))
            .padding(12.dp)
    ) {
        if (imageRes != null) {
            Image(
                painter = painterResource(id = imageRes),
                contentDescription = name,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1f)
                    .clip(RoundedCornerShape(10.dp))
            )
        } else {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1f)
                    .clip(RoundedCornerShape(10.dp))
                    .background(TilePlaceholderBg)
            )
        }

        Spacer(modifier = Modifier.padding(top = 10.dp))

        Text(
            text = name,
            color = TileTitleColor,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium
        )

        Text(
            text = "$stateLabel \u00B7 ${tierStyles.getValue(tier).label} ${starString(tier.stars)}",
            color = accent,
            fontSize = 11.sp
        )

        Spacer(modifier = Modifier.padding(top = 8.dp))

        stats.forEach { line ->
            val isLocked = line.trim().startsWith("[EVOLVED]", ignoreCase = true)
            Text(
                text = line,
                color = if (isLocked) LockedStatTextColor else StatTextColor,
                fontSize = 13.sp,
                modifier = Modifier.padding(bottom = 4.dp)
            )
        }
    }
}