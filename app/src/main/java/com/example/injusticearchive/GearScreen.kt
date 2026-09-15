package com.example.injusticearchive

import android.content.Intent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Background / surface colors match the reviewed mockup, not the app's light-mode default.
// Shared with GearDetailsActivity — kept internal rather than private for that reason.
internal val ScreenBg = Color(0xFF0B0B0D)
internal val TileBorderDefault = Color(0xFF3A3A3E)
internal val TilePlaceholderBg = Color(0xFF1A1A1D)
internal val TileTitleColor = Color(0xFFF2F0E9)
internal val TabInactiveTextColor = Color(0xFFA9A7A0)
internal val EmptyStateColor = Color(0xFF5F5E5A)
internal val StatTextColor = Color(0xFFE8E6DF)
internal val LockedStatTextColor = Color(0xFF5F5E5A)

data class TierStyle(
    val label: String,
    val accent: Color,
    val chipBackground: Color
)

internal val tierStyles: Map<GearTier, TierStyle> = mapOf(
    GearTier.COMMON to TierStyle("Common", Color(0xFF888780), Color(0xFF2C2C2A)),
    GearTier.UNCOMMON to TierStyle("Uncommon", Color(0xFF97C459), Color(0xFF173404)),
    GearTier.RARE to TierStyle("Rare", Color(0xFF85B7EB), Color(0xFF042C53)),
    GearTier.EPIC to TierStyle("Epic", Color(0xFFAFA9EC), Color(0xFF26215C)),
    GearTier.LEGENDARY to TierStyle("Legendary", Color(0xFFFAC775), Color(0xFF412402))
)

internal fun starString(count: Int): String = "\u2605".repeat(count)

const val EXTRA_GEAR_ID = "extra_gear_id"

@Composable
fun GearScreen() {
    var selectedTier by remember { mutableStateOf(GearTier.RARE) }
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(ScreenBg)
            .padding(16.dp)
    ) {
        GearTierTabs(
            selectedTier = selectedTier,
            onTierSelected = { selectedTier = it }
        )

        androidx.compose.foundation.layout.Spacer(modifier = Modifier.padding(top = 14.dp))

        val gearForTier = GearRepository.byTier(selectedTier)

        if (gearForTier.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 48.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "No gear added yet.",
                    color = EmptyStateColor,
                    fontSize = 13.sp
                )
            }
        } else {
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(gearForTier) { item ->
                    GearTile(
                        item = item,
                        onClick = {
                            val intent = Intent(context, GearDetailsActivity::class.java)
                            intent.putExtra(EXTRA_GEAR_ID, item.id)
                            context.startActivity(intent)
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun GearTierTabs(
    selectedTier: GearTier,
    onTierSelected: (GearTier) -> Unit
) {
    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
        items(GearTier.values().toList()) { tier ->
            val style = tierStyles.getValue(tier)
            val isActive = tier == selectedTier

            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(999.dp))
                    .background(if (isActive) style.chipBackground else Color.Transparent)
                    .then(
                        Modifier.padding(1.dp)
                    )
                    .clickable { onTierSelected(tier) }
                    .padding(horizontal = 12.dp, vertical = 6.dp)
            ) {
                Text(
                    text = style.label,
                    color = if (isActive) style.accent else TabInactiveTextColor,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}

@Composable
private fun GearTile(
    item: GearItem,
    onClick: () -> Unit
) {
    val style = tierStyles.getValue(item.tier)

    Column(
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .border(BorderStroke(1.dp, TileBorderDefault), RoundedCornerShape(12.dp))
            .clickable { onClick() }
            .padding(10.dp)
    ) {
        if (item.imageRes != null) {
            Image(
                painter = painterResource(id = item.imageRes),
                contentDescription = item.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1f)
                    .clip(RoundedCornerShape(8.dp))
            )
        } else {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1f)
                    .clip(RoundedCornerShape(8.dp))
                    .background(TilePlaceholderBg)
            )
        }

        androidx.compose.foundation.layout.Spacer(modifier = Modifier.padding(top = 8.dp))

        Text(
            text = item.name,
            color = TileTitleColor,
            fontSize = 13.sp,
            fontWeight = FontWeight.Medium
        )

        Text(
            text = starString(item.tier.stars),
            color = style.accent,
            fontSize = 11.sp,
            letterSpacing = 1.sp
        )
    }
}