package com.example.injusticearchive

import android.content.Context
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.util.Locale
import androidx.compose.runtime.DisposableEffect

// Formats an XP number with comma separators, e.g. 20226 -> "20,226".
private fun formatXP(value: Int): String = String.format(Locale.US, "%,d", value)

@Composable
fun CharacterDetailsScreen(character: CharacterCard, onBack: () -> Unit) {
    val context = LocalContext.current
    val preferences = remember {
        context.getSharedPreferences("character_progress", Context.MODE_PRIVATE)
    }
    val characterKey = "${character.variant ?: "Prime"}_${character.name}"

    var isOwned by remember(characterKey) {
        mutableStateOf(preferences.getBoolean("${characterKey}_owned", false))
    }

    var selectedElite by remember(characterKey) {
        mutableStateOf(preferences.getString("${characterKey}_elite", "Normal") ?: "Normal")
    }

    val eliteOptions = listOf(
        "Normal",
        "Elite I",
        "Elite II",
        "Elite III",
        "Elite IV",
        "Elite V",
        "Elite VI",
        "Elite VII",
        "Elite VIII",
        "Elite IX",
        "Elite X",
    )

    var selectedLevel by remember(characterKey) {
        mutableStateOf(preferences.getInt("${characterKey}_level", 1))
    }

    var breakthroughCount by remember(characterKey) {
        mutableStateOf(
            preferences.getInt(
                "${characterKey}_breakthroughs",
                0
            )
        )
    }

    var cloudLoaded by remember(characterKey) {
        mutableStateOf(false)
    }

    var cloudStatus by remember(characterKey) {
        mutableStateOf("Loading character progression...")
    }

    val canEditProgress = false

    var isSavingOwned by remember(characterKey) {
        mutableStateOf(false)
    }

    var isSavingLevel by remember(characterKey) {
        mutableStateOf(false)
    }

    var isSavingElite by remember(characterKey) {
        mutableStateOf(false)
    }

    val canEditElite = cloudLoaded && isOwned &&
            !isSavingOwned && !isSavingLevel && !isSavingElite

    fun saveElite(requestedElite: String? = null) {

        if (!canEditElite) return

        isSavingElite = true

        val task = if (requestedElite == null) {
            CharacterCollectionCloudRepository
                .promoteCharacter(character)
        } else {
            CharacterCollectionCloudRepository
                .updateElite(character, requestedElite)
        }

        task.addOnSuccessListener {

            android.util.Log.d(
                "CharacterCollection",
                "SUCCESS: Elite rank saved to Firebase"
            )

            isSavingElite = false

        }.addOnFailureListener { error ->

            isSavingElite = false

            android.widget.Toast.makeText(
                context,
                error.message ?: "Unable to save elite rank.",
                android.widget.Toast.LENGTH_SHORT
            ).show()
        }
    }

    DisposableEffect(characterKey) {

        val listener = CharacterCollectionCloudRepository
            .observeProgress(
                character = character,

                onProgress = { progress ->

                    isOwned = progress.owned
                    selectedLevel = progress.level
                    selectedElite = progress.elite
                    breakthroughCount = progress.breakthroughs

                    cloudLoaded = true
                    isSavingOwned = false

                    android.util.Log.d(
                        "CharacterCollection",
                        "SUCCESS: ${character.displayName()} synchronized"
                    )
                },

                onError = { error ->
                    cloudLoaded = false
                    cloudStatus = error

                    android.util.Log.e(
                        "CharacterCollection",
                        error
                    )
                }
            )

        onDispose {
            listener?.remove()
        }
    }

    var breakthroughMenuExpanded by remember {
        mutableStateOf(false)
    }

    var eliteMenuExpanded by remember {
        mutableStateOf(false)
    }

    val breakthroughOptions = (0..3).toList()

    // Elite VIII-X (and Levels 51-60) unlock only once BOTH level 50 and
    // breakthrough 3/3 are reached. Below that, Normal-Elite VII are always
    // selectable. Metal characters have no breakthrough gate at all.
    val eliteAdvancedUnlocked = selectedLevel >= 50 && breakthroughCount >= 3

    val availableEliteOptions = if (character.tier == Tier.Metal) {
        eliteOptions
    } else if (eliteAdvancedUnlocked) {
        eliteOptions
    } else {
        eliteOptions.take(8) // Normal through Elite VII
    }

    val maxLevel = if (character.tier == Tier.Metal || eliteAdvancedUnlocked) 60 else 50

    val currentEliteIndex = availableEliteOptions.indexOf(selectedElite).let { if (it == -1) 0 else it }
    val nextElite = if (currentEliteIndex + 1 < availableEliteOptions.size) {
        availableEliteOptions[currentEliteIndex + 1]
    } else null

    var selectedAbilityDialog by remember { mutableStateOf<Pair<String, String>?>(null) }

    var levelEditDialogOpen by remember { mutableStateOf(false) }
    var levelInputText by remember { mutableStateOf("") }

    // XP is manually entered and tracked independently of Level -- it mirrors
    // whatever the real game shows and is never auto-calculated or reset.
    var currentXP by remember(characterKey) {
        mutableStateOf(preferences.getInt("${characterKey}_currentXP", 0))
    }
    // Level 60 is the true cap and has no "next level" entry in the table --
    // treat it as maxed (500,000 / 500,000) per the known cap value.
    val xpToNextLevel = if (selectedLevel >= 60) 500_000 else (levelXPTable[selectedLevel] ?: 500_000)

    var xpEditDialogOpen by remember { mutableStateOf(false) }
    var xpInputText by remember { mutableStateOf("") }

    // ---- Theme constants ----
    val screenBackground = Color(0xFF121214)
    val panelBackground = Color(0xFF2A2A30)
    val panelBackgroundLight = Color(0xFF38383F)
    val labelColor = Color(0xFFAFAFBA)
    val nextTierColor = Color(0xFFC7A6FF)
    val progressTrackColor = Color(0xFF1B1B1F)
    val accentGradient = Brush.horizontalGradient(
        listOf(Color(0xFFFFA726), Color(0xFFFF7043))
    )
    val cornerRadius = 12.dp

    if (!cloudLoaded) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(screenBackground),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = cloudStatus,
                color = Color.White
            )

            Button(onClick = onBack) {
                Text("Back")
            }
        }

        return
    }


    Scaffold(containerColor = screenBackground) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(screenBackground)
                .padding(innerPadding)
                .padding(10.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Image(
                    painter = painterResource(character.imageResource),
                    contentDescription = character.displayName(),
                    modifier = Modifier
                        .width(160.dp)
                        .fillMaxHeight(),
                    contentScale = ContentScale.Fit
                )

                // ---- Center info panel (fixed, no scrolling) ----
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .clip(RoundedCornerShape(cornerRadius))
                        .background(panelBackground)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(5.dp)
                            .background(accentGradient)
                    )

                    Column(
                        modifier = Modifier
                            .fillMaxHeight()
                            .padding(horizontal = 10.dp, vertical = 6.dp),
                        verticalArrangement = Arrangement.SpaceEvenly
                    ) {
                        // Variant (small) + name (bold), one compact block
                        Column(verticalArrangement = Arrangement.spacedBy(1.dp)) {
                            if (character.variant != null) {
                                Text(
                                    text = character.variant,
                                    color = labelColor,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                            Text(
                                text = character.name,
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp,
                                color = Color.White
                            )
                        }

                        // ---- XP (left, tap to edit) + Level (right, tap to edit) ----
                        Column(modifier = Modifier.fillMaxWidth()) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.Bottom
                            ) {
                                Column(
                                    modifier = Modifier.clickable(
                                        enabled = canEditProgress && isOwned && selectedLevel < 60
                                    ) {
                                        xpInputText = currentXP.toString()
                                        xpEditDialogOpen = true
                                    }
                                ) {
                                    Text(
                                        text = "XP",
                                        color = labelColor,
                                        fontSize = 9.sp,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                    Text(
                                        text = if (selectedLevel >= 60) {
                                            "500,000 / 500,000"
                                        } else {
                                            "${formatXP(currentXP)} / ${formatXP(xpToNextLevel)}"
                                        },
                                        color = if (isOwned) Color.White else Color.LightGray,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 12.sp
                                    )
                                }

                                Column(
                                    horizontalAlignment = Alignment.End,
                                    modifier = Modifier.clickable(
                                        enabled = cloudLoaded && isOwned &&
                                                !isSavingLevel && !isSavingOwned && !isSavingElite
                                    ) {
                                        levelInputText = selectedLevel.toString()
                                        levelEditDialogOpen = true
                                    }
                                ) {
                                    Text(
                                        text = "LEVEL",
                                        color = labelColor,
                                        fontSize = 9.sp,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                    Text(
                                        text = if (isSavingLevel) "Saving..." else "$selectedLevel",
                                        color = if (isOwned) Color.White else Color.LightGray,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 15.sp
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(3.dp))
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(6.dp)
                                    .clip(RoundedCornerShape(3.dp))
                                    .background(progressTrackColor)
                            ) {
                                val progress = if (selectedLevel >= 60) {
                                    1f
                                } else {
                                    (currentXP.toFloat() / xpToNextLevel.toFloat()).coerceIn(0f, 1f)
                                }
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth(progress)
                                        .height(6.dp)
                                        .clip(RoundedCornerShape(3.dp))
                                        .background(accentGradient)
                                )
                            }
                        }

                        // ---- Rank + Promote ----
                        Column {
                            Text(
                                text = "RANK",
                                color = labelColor,
                                fontSize = 9.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box {
                                    Column(
                                        modifier = Modifier.clickable(
                                            enabled = canEditElite
                                        ) {
                                            eliteMenuExpanded = true
                                        }
                                    ) {
                                        Text(
                                            text = if (isSavingElite) {
                                                "Saving..."
                                            } else {
                                                selectedElite.uppercase()
                                            },
                                            color = if (isOwned) Color.White else Color.LightGray,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 13.sp
                                        )
                                    }

                                    DropdownMenu(
                                        expanded = eliteMenuExpanded,
                                        onDismissRequest = {
                                            eliteMenuExpanded = false
                                        }
                                    ) {
                                        availableEliteOptions.forEach { elite ->
                                            DropdownMenuItem(
                                                text = { Text(elite) },
                                                enabled = canEditElite,
                                                onClick = {
                                                    eliteMenuExpanded = false

                                                    if (elite != selectedElite) {
                                                        saveElite(elite)
                                                    }
                                                }
                                            )
                                        }
                                    }
                                }

                                Button(
                                    onClick = {
                                        saveElite()
                                    },
                                    enabled = canEditElite && nextElite != null,
                                    shape = RoundedCornerShape(6.dp),
                                    contentPadding = PaddingValues(
                                        horizontal = 10.dp,
                                        vertical = 4.dp
                                    ),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = Color(0xFFD8D3C5),
                                        contentColor = Color.Black
                                    )
                                ) {
                                    Text(
                                        text = if (nextElite != null) {
                                            "PROMOTE"
                                        } else {
                                            "MAX"
                                        },
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }

                        // ---- Breakthrough | Owned ----
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            // Breakthrough (was Damage)
                            Column(modifier = Modifier.weight(1f)) {
                                Box(modifier = Modifier.fillMaxWidth()) {
                                    Column(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clickable(enabled = canEditProgress && isOwned && character.tier != Tier.Metal) {
                                                breakthroughMenuExpanded = true
                                            }
                                    ) {
                                        Text(
                                            text = "BREAKTHROUGH",
                                            color = labelColor,
                                            fontSize = 8.sp,
                                            fontWeight = FontWeight.SemiBold
                                        )
                                        Text(
                                            text = if (character.tier == Tier.Metal) "N/A" else "$breakthroughCount / 3",
                                            color = if (isOwned) Color.White else Color.LightGray,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 12.sp
                                        )
                                    }

                                    DropdownMenu(
                                        expanded = breakthroughMenuExpanded,
                                        onDismissRequest = { breakthroughMenuExpanded = false }
                                    ) {
                                        breakthroughOptions.forEach { count ->
                                            DropdownMenuItem(
                                                text = { Text("$count / 3") },
                                                onClick = {
                                                    breakthroughCount = count

                                                    val nowUnlocked = character.tier == Tier.Metal ||
                                                            (selectedLevel >= 50 && count >= 3)

                                                    val selectedEliteIndex = eliteOptions.indexOf(selectedElite)

                                                    if (!nowUnlocked && selectedEliteIndex > 7) {
                                                        val correctedElite = eliteOptions[7]
                                                        selectedElite = correctedElite
                                                        preferences.edit()
                                                            .putString("${characterKey}_elite", correctedElite)
                                                            .apply()
                                                    }

                                                    preferences.edit()
                                                        .putInt("${characterKey}_breakthroughs", count)
                                                        .apply()

                                                    breakthroughMenuExpanded = false
                                                }
                                            )
                                        }
                                    }
                                }
                            }

                            // Owned (was Health)
                            Column(modifier = Modifier.weight(1f)) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable(
                                            enabled = cloudLoaded && !isSavingOwned &&
                                                    !isSavingLevel && !isSavingElite
                                        ) {

                                            isSavingOwned = true

                                            CharacterCollectionCloudRepository
                                                .updateOwned(character, !isOwned)
                                                .addOnSuccessListener {

                                                    android.util.Log.d(
                                                        "CharacterCollection",
                                                        "SUCCESS: Ownership saved to Firebase"
                                                    )
                                                }
                                                .addOnFailureListener { error ->

                                                    isSavingOwned = false

                                                    android.widget.Toast.makeText(
                                                        context,
                                                        error.message ?: "Unable to save ownership.",
                                                        android.widget.Toast.LENGTH_SHORT
                                                    ).show()
                                                }
                                        }
                                ) {
                                    Text(
                                        text = "OWNED",
                                        color = labelColor,
                                        fontSize = 8.sp,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                    Text(
                                        text = when {
                                            isSavingOwned -> "Saving..."
                                            isOwned -> "Yes"
                                            else -> "No"
                                        },
                                        color = Color.White,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 12.sp
                                    )
                                }
                            }
                        }
                    }
                }

                // ---- Right side: Support Enhancements + Gear Slots (both as visual slot boxes) ----
                Column(
                    modifier = Modifier
                        .width(190.dp)
                        .fillMaxHeight()
                        .clip(RoundedCornerShape(cornerRadius))
                        .background(panelBackgroundLight)
                        .padding(10.dp),
                    verticalArrangement = Arrangement.SpaceEvenly
                ) {
                    Column {
                        Text(
                            text = "SUPPORT ENHANCEMENTS",
                            fontWeight = FontWeight.Bold,
                            fontSize = 10.sp,
                            color = Color.White
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        val supportEnhancements = getSupportEnhancements(character)
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            if (supportEnhancements != null) {
                                listOf(
                                    supportEnhancements.healthRes,
                                    supportEnhancements.damageRes,
                                    supportEnhancements.energyRes
                                ).forEach { resId ->
                                    Image(
                                        painter = painterResource(resId),
                                        contentDescription = null,
                                        modifier = Modifier
                                            .weight(1f)
                                            .aspectRatio(0.65f)
                                            .clip(RoundedCornerShape(6.dp)),
                                        contentScale = ContentScale.Crop
                                    )
                                }
                            } else {
                                repeat(3) {
                                    Box(
                                        modifier = Modifier
                                            .weight(1f)
                                            .aspectRatio(0.65f)
                                            .clip(RoundedCornerShape(6.dp))
                                            .border(1.dp, labelColor, RoundedCornerShape(6.dp))
                                    )
                                }
                            }
                        }
                    }

                    Column {
                        Text(
                            text = "GEAR SLOTS",
                            fontWeight = FontWeight.Bold,
                            fontSize = 10.sp,
                            color = Color.White
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .aspectRatio(0.65f)
                                    .clip(RoundedCornerShape(6.dp))
                                    .border(1.dp, Color(0xFFFFB74D), RoundedCornerShape(6.dp)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(text = "OPEN", color = Color(0xFFFFB74D), fontSize = 9.sp, fontWeight = FontWeight.Bold)
                            }
                            repeat(2) {
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .aspectRatio(0.65f)
                                        .clip(RoundedCornerShape(6.dp))
                                        .border(1.dp, labelColor, RoundedCornerShape(6.dp)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(text = "LOCKED", color = labelColor, fontSize = 8.sp, fontWeight = FontWeight.SemiBold)
                                }
                            }
                        }
                    }
                }
            }

            // ---- Ability tiles ----
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(70.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                val abilityTiles = listOf(
                    "Passive Ability" to (character.passiveName to character.passiveDescription),
                    "Special 1" to (character.special1Name to character.special1Description),
                    "Special 2" to (character.special2Name to character.special2Description),
                    "Supermove" to (character.supermoveName to character.supermoveDescription)
                )
                abilityTiles.forEach { (abilityType, nameAndDescription) ->
                    val (abilityName, abilityDescription) = nameAndDescription
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .clip(RoundedCornerShape(cornerRadius))
                            .background(panelBackground)
                            .clickable {
                                val displayDescription = abilityDescription.ifBlank { "Description coming soon." }
                                selectedAbilityDialog = "$abilityType: $abilityName" to displayDescription
                            }
                            .padding(8.dp)
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = abilityType.uppercase(),
                                color = labelColor,
                                modifier = Modifier.fillMaxWidth(),
                                fontSize = 9.sp,
                                fontWeight = FontWeight.SemiBold,
                                textAlign = TextAlign.Center
                            )
                            Text(
                                text = abilityName,
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                fontSize = 12.sp,
                                modifier = Modifier.fillMaxWidth(),
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            }

            // ---- Small in-game-style back button, bottom-left ----
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color(0xFFD8D3C5))
                    .clickable(onClick = onBack),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back",
                    tint = Color.Black,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
    }

    // ---- Ability description dialog ----
    selectedAbilityDialog?.let { (title, description) ->
        AlertDialog(
            onDismissRequest = { selectedAbilityDialog = null },
            title = { Text(title) },
            text = { Text(description) },
            confirmButton = {
                TextButton(onClick = { selectedAbilityDialog = null }) {
                    Text("Close")
                }
            }
        )
    }

    // ---- Level edit dialog ----
    // ---- Level edit dialog ----
    if (levelEditDialogOpen) {
        AlertDialog(
            onDismissRequest = {
                levelEditDialogOpen = false
            },
            title = { Text("Set Level") },
            text = {
                Column {
                    Text("Enter a level between 1 and $maxLevel")
                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = levelInputText,
                        onValueChange = { newValue ->
                            if (newValue.all { it.isDigit() }) {
                                levelInputText = newValue
                            }
                        },
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Number
                        ),
                        singleLine = true
                    )
                }
            },
            confirmButton = {
                TextButton(
                    enabled = cloudLoaded && isOwned &&
                            !isSavingLevel && !isSavingOwned && !isSavingElite,
                    onClick = {

                        val parsed = levelInputText.toIntOrNull()

                        if (parsed != null) {

                            val newLevel = parsed.coerceIn(1, maxLevel)

                            levelEditDialogOpen = false

                            if (newLevel != selectedLevel) {

                                isSavingLevel = true

                                CharacterCollectionCloudRepository
                                    .updateLevel(character, newLevel)
                                    .addOnSuccessListener {

                                        android.util.Log.d(
                                            "CharacterCollection",
                                            "SUCCESS: Level saved to Firebase"
                                        )

                                        isSavingLevel = false
                                    }
                                    .addOnFailureListener { error ->

                                        isSavingLevel = false

                                        android.widget.Toast.makeText(
                                            context,
                                            error.message
                                                ?: "Unable to save level.",
                                            android.widget.Toast.LENGTH_SHORT
                                        ).show()
                                    }
                            }
                        }
                    }
                ) {
                    Text("Save")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        levelEditDialogOpen = false
                    }
                ) {
                    Text("Cancel")
                }
            }
        )
    }

    // ---- XP edit dialog ----
    if (xpEditDialogOpen) {
        val xpUpperBound = (xpToNextLevel - 1).coerceAtLeast(0)
        AlertDialog(
            onDismissRequest = { xpEditDialogOpen = false },
            title = { Text("Set XP") },
            text = {
                Column {
                    Text("Enter XP between 0 and ${formatXP(xpUpperBound)}")
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = xpInputText,
                        onValueChange = { newValue ->
                            if (newValue.all { it.isDigit() }) {
                                xpInputText = newValue
                            }
                        },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        singleLine = true
                    )
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    val parsed = xpInputText.toIntOrNull()
                    if (parsed != null) {
                        val clamped = parsed.coerceIn(0, xpUpperBound)
                        currentXP = clamped
                        preferences.edit()
                            .putInt("${characterKey}_currentXP", clamped)
                            .apply()
                    }
                    xpEditDialogOpen = false
                }) {
                    Text("Save")
                }
            },
            dismissButton = {
                TextButton(onClick = { xpEditDialogOpen = false }) {
                    Text("Cancel")
                }
            }
        )
    }
}