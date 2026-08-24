package com.example.injusticearchive

import android.content.Context
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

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

    var eliteMenuExpanded by remember {
        mutableStateOf(false)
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

    var levelMenuExpanded by remember {
        mutableStateOf(false)
    }

    var breakthroughCount by remember(characterKey) {
        mutableStateOf(
            preferences.getInt(
                "${characterKey}_breakthroughs",
                0
            )
        )
    }

    var breakthroughMenuExpanded by remember {
        mutableStateOf(false)
    }

    val breakthroughOptions = (0..3).toList()

    val levelOptions = if (selectedElite == "Elite X") {
        (1..60).toList()
    } else {
        (1..50).toList()
    }

    val availableEliteOptions = if (character.tier == Tier.Metal) {
        eliteOptions
    } else {
        when (breakthroughCount) {
            0 -> eliteOptions.take(8)
            1 -> eliteOptions.take(9)
            2 -> eliteOptions.take(10)
            else -> eliteOptions
        }
    }



    Scaffold(topBar = {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, 10.dp), verticalAlignment = Alignment.CenterVertically
        ) {
        }
    }) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Image(
                    painter = painterResource(character.imageResource),
                    contentDescription = character.displayName(),
                    modifier = Modifier
                        .width(180.dp)
                        .fillMaxHeight(),
                    contentScale = ContentScale.Fit
                )
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .background(Color.DarkGray)
                        .padding(10.dp)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(1.dp)
                )
                {
                    Text(
                        text = character.displayName(),
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    TextButton(onClick = {
                        val newOwnedValue = !isOwned
                        isOwned = newOwnedValue


                        preferences.edit()
                            .putBoolean(
                                "${characterKey}_owned",
                                newOwnedValue
                            ).apply()
                    }
                    ) {
                        Text(
                            text = if (isOwned)
                                "Owned: Yes"
                            else "Owned: No", color = Color.White
                        )
                    }

                    Box {
                        TextButton(
                            onClick = {
                                eliteMenuExpanded = true
                            },
                            enabled = isOwned,
                            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 0.dp)
                        ) {
                            Text(
                                text = "Elite: $selectedElite",
                                color = if (isOwned) Color.White else Color.LightGray
                            )
                        }


                        DropdownMenu(
                            expanded = eliteMenuExpanded,
                            onDismissRequest = { eliteMenuExpanded = false }
                        ) {
                            availableEliteOptions.forEach { elite ->
                                DropdownMenuItem(
                                    text = { Text(elite) },
                                    onClick = {
                                        selectedElite = elite
                                        preferences.edit()
                                            .putString("${characterKey}_elite", elite).apply()
                                        eliteMenuExpanded = false

                                        if (elite != "Elite X" && selectedLevel > 50) {
                                            selectedLevel = 50
                                            preferences.edit()
                                                .putInt("${characterKey}_level", 50).apply()
                                        }
                                    }
                                )
                            }
                        }
                    }

                    Box {
                        TextButton(
                            onClick = {
                                levelMenuExpanded = true
                            },
                            enabled = isOwned,
                            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 0.dp)
                        ) {
                            Text(
                                text = "Current Level: $selectedLevel",
                                color = if (isOwned) Color.White else Color.LightGray
                            )
                        }

                        DropdownMenu(
                            expanded = levelMenuExpanded,
                            onDismissRequest = {
                                levelMenuExpanded = false
                            }
                        ) {
                            levelOptions.forEach { level ->
                                DropdownMenuItem(
                                    text = { Text("Level $level") },
                                    onClick = {
                                        selectedLevel = level

                                        preferences.edit()
                                            .putInt("${characterKey}_level", level).apply()
                                        levelMenuExpanded = false
                                    }
                                )
                            }
                        }
                    }

                    if (character.tier != Tier.Metal) {
                        Box {
                            TextButton(
                                onClick = {
                                    breakthroughMenuExpanded = true
                                },
                                enabled = isOwned,
                                contentPadding = PaddingValues(
                                    horizontal = 8.dp,
                                    vertical = 0.dp
                                )
                            ) {
                                Text(
                                    text = "Breakthrough Completed: $breakthroughCount / 3",
                                    color = if (isOwned) Color.White else Color.LightGray
                                )
                            }

                            DropdownMenu(
                                expanded = breakthroughMenuExpanded,
                                onDismissRequest = {
                                    breakthroughMenuExpanded = false
                                }
                            ) {
                                breakthroughOptions.forEach { count ->
                                    DropdownMenuItem(
                                        text = {
                                            Text("$count / 3")
                                        },
                                        onClick = {
                                            breakthroughCount = count

                                            val maxEliteIndex = when (count) {
                                                0 -> 7
                                                1 -> 8
                                                2 -> 9
                                                else -> 10
                                            }

                                            val selectedEliteIndex =
                                                eliteOptions.indexOf(selectedElite)

                                            if (selectedEliteIndex > maxEliteIndex) {
                                                val correctedElite =
                                                    eliteOptions[maxEliteIndex]

                                                selectedElite = correctedElite

                                                preferences.edit()
                                                    .putString(
                                                        "${characterKey}_elite",
                                                        correctedElite
                                                    )
                                                    .apply()
                                            }

                                            preferences.edit()
                                                .putInt(
                                                    "${characterKey}_breakthroughs",
                                                    count
                                                )
                                                .apply()

                                            breakthroughMenuExpanded = false
                                        }
                                    )
                                }
                            }
                        }
                    }

                    Text(
                        text = "Obtain Method: ${
                            character.obtainMethod.joinToString(separator = " | ")
                        }",
                        color = Color.White
                    )
                }


                Column(
                    modifier = Modifier
                        .width(220.dp)
                        .fillMaxHeight()
                        .background(Color.Gray)
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                )
                {
                    Text(text = "Gear Slots", fontWeight = FontWeight.Bold, color = Color.White)

                    Text("Gear Slot 1: Unlocked", color = Color.White)
                    Text("Gear Slot 2: Locked", color = Color.White)
                    Text("Gear Slot 3: Locked", color = Color.White)
                }
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(95.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            )
            {
                val abilityTiles = listOf(
                    "Passive Ability" to character.passiveName,
                    "Special 1" to character.speacial1Name,
                    "Special 2" to character.special2Name,
                    "Supermove" to character.supermoveName
                )
                abilityTiles.forEach { (abilityType, abilityName) ->
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .background(Color.DarkGray)
                            .padding(12.dp)
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = abilityType,
                                color = Color.White,
                                modifier = Modifier.fillMaxWidth(),
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center
                            )
                            Text(text = abilityName, color = Color.White,
                                modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Center)
                        }
                    }
                }
            }
            Button(onClick = onBack, modifier = Modifier
                .fillMaxWidth()
                .height(56.dp), colors = ButtonDefaults.buttonColors(containerColor = Color.LightGray, contentColor = Color.Black)) {
                Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")

                Spacer(modifier = Modifier.width(5.dp))
                Text("Back")
            }
        }
    }
}