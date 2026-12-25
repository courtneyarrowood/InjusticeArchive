package com.example.injusticearchive

import android.content.Context
import android.content.Intent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val SlotBackground = Color(0xFF2A2A30)
private val SlotLockedBorder = Color(0xFFAFAFBA)
private val SlotEmptyBorder = Color(0xFF4A4A52)
private val SlotGearBorder = Color(0xFFFFB74D)

// Slot 1 has no unlock cost (open by default in-game); slots 2 and 3 are fixed at
// 20,000 / 40,000 Power Credits for every character.
private val slotUnlockCosts: List<String?> = listOf(null, "20,000", "40,000")

// A character's gear "families" are the heads of their signature chains: gear whose
// signature mentions this character (or their family, via supportEnhancementFamily) and
// that nothing else evolves into. Steel Claws is a head; Diamond Tipped Claws isn't, since
// Steel Claws evolves into it. Same idea as isEvolvedForm() in GearScreen.kt.
private fun signatureChainHeads(character: CharacterCard): List<GearItem> {
    val family = supportEnhancementFamily(character)
    return GearRepository.gear.filter { item ->
        val signature = item.signature ?: return@filter false
        val belongsToCharacter =
            signature.contains(character.name, ignoreCase = true) ||
                    signature.contains(family, ignoreCase = true)
        belongsToCharacter && GearRepository.gear.none { it.evolvesToId == item.id }
    }
}

@Composable
fun CharacterGearSlots(character: CharacterCard) {
    val context = LocalContext.current
    val preferences = remember {
        context.getSharedPreferences("character_progress", Context.MODE_PRIVATE)
    }
    val characterKey = "${character.variant ?: "Prime"}_${character.name}"

    val gearBySlot = remember(character) { signatureChainHeads(character) }

    // LOCKED -> OPEN is one-directional (slots don't re-lock in-game) and persisted per
    // character, same as Owned/Level/Rank.
    val slotOpen = remember(characterKey) {
        mutableStateListOf(
            preferences.getBoolean("${characterKey}_gearSlot1_open", true),
            preferences.getBoolean("${characterKey}_gearSlot2_open", false),
            preferences.getBoolean("${characterKey}_gearSlot3_open", false)
        )
    }

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        slotUnlockCosts.forEachIndexed { index, cost ->
            GearSlotBox(
                modifier = Modifier.weight(1f),
                isOpen = slotOpen[index],
                gear = gearBySlot.getOrNull(index),
                unlockCost = cost,
                onUnlock = {
                    slotOpen[index] = true
                    preferences.edit()
                        .putBoolean("${characterKey}_gearSlot${index + 1}_open", true)
                        .apply()
                },
                onGearTap = { gear ->
                    val intent = Intent(context, GearDetailsActivity::class.java)
                    intent.putExtra(EXTRA_GEAR_ID, gear.id)
                    context.startActivity(intent)
                }
            )
        }
    }
}

@Composable
private fun GearSlotBox(
    modifier: Modifier,
    isOpen: Boolean,
    gear: GearItem?,
    unlockCost: String?,
    onUnlock: () -> Unit,
    onGearTap: (GearItem) -> Unit
) {
    val shape = RoundedCornerShape(6.dp)
    val borderColor = when {
        !isOpen -> SlotLockedBorder
        gear != null -> SlotGearBorder
        else -> SlotEmptyBorder
    }

    Box(
        modifier = modifier
            .aspectRatio(0.65f)
            .clip(shape)
            .background(SlotBackground)
            .border(1.dp, borderColor, shape)
            .clickable(enabled = !isOpen || gear != null) {
                if (!isOpen) onUnlock() else gear?.let(onGearTap)
            },
        contentAlignment = Alignment.Center
    ) {
        when {
            !isOpen -> LockedSlotContent(unlockCost)
            gear != null -> GearSlotContent(gear)
            else -> Unit // open but nothing to show: blank box, like the in-game empty slot
        }
    }
}

@Composable
private fun LockedSlotContent(unlockCost: String?) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(3.dp),
        modifier = Modifier.padding(4.dp)
    ) {
        Icon(
            imageVector = Icons.Filled.Lock,
            contentDescription = "Locked",
            tint = SlotLockedBorder,
            modifier = Modifier.size(16.dp)
        )
        if (unlockCost != null) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                Image(
                    painter = painterResource(R.drawable.power_credit_icon),
                    contentDescription = "Power Credits",
                    modifier = Modifier.size(10.dp)
                )
                Text(
                    text = unlockCost,
                    color = Color.White,
                    fontSize = 9.sp,
                    fontWeight = FontWeight.Bold
                )
            }
            Text(
                text = "TO UNLOCK",
                color = SlotLockedBorder,
                fontSize = 7.sp,
                fontWeight = FontWeight.SemiBold,
                textAlign = TextAlign.Center
            )
        } else {
            Text(
                text = "LOCKED",
                color = SlotLockedBorder,
                fontSize = 8.sp,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

@Composable
private fun GearSlotContent(gear: GearItem) {
    if (gear.imageRes != null) {
        // The gear art already has its name baked in, so no text overlay on top.
        Image(
            painter = painterResource(gear.imageRes),
            contentDescription = gear.name,
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .fillMaxSize()
                .padding(2.dp)
        )
    } else {
        Text(
            text = gear.name,
            color = SlotGearBorder,
            fontSize = 8.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            maxLines = 3,
            modifier = Modifier.padding(3.dp)
        )
    }
}