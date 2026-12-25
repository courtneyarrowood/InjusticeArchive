package com.example.injusticearchive

import android.content.Intent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private data class ResultChipStyle(
    val label: String,
    val accent: Color,
    val chipBackground: Color
)

private val characterTierStyles: Map<Tier, ResultChipStyle> = mapOf(
    Tier.Bronze to ResultChipStyle("Bronze", Color(0xFFC17A4B), Color(0xFF3A2415)),
    Tier.Silver to ResultChipStyle("Silver", Color(0xFFC9CDD3), Color(0xFF2C2E30)),
    Tier.Gold to ResultChipStyle("Gold", Color(0xFFF4C542), Color(0xFF4A3A05)),
    Tier.Metal to ResultChipStyle("Metal", Color(0xFF7E93A6), Color(0xFF1F2A33))
)

// The eight filter chips. Character is a pure TYPE filter (hide/show character results).
// Gear is a TYPE filter too, but also doubles as a MATCH-source toggle: with Gear selected,
// a query that doesn't match any gear name also gets checked against baseStats/maxedStats
// text, so "Power Generation" can surface gear by what it does, not just by name. Variant
// NARROWS character name matching to just the variant field. Passive/Special 1/Special 2/
// Supermove/Obtain Method are primarily DISPLAY toggles (show that field's text inline for
// characters already matched by name) but also serve as a fallback MATCH source when the
// query doesn't hit any name at all — see matchCharacter() below for the exact rule.
private enum class SearchFilterChip(val label: String) {
    CHARACTER("Character"),
    GEAR("Gear"),
    VARIANT("Variant"),
    PASSIVE("Passive"),
    SPECIAL_1("Special 1"),
    SPECIAL_2("Special 2"),
    SUPERMOVE("Supermove"),
    OBTAIN("Obtain Method")
}

private val abilityChipOrder = listOf(
    SearchFilterChip.PASSIVE,
    SearchFilterChip.SPECIAL_1,
    SearchFilterChip.SPECIAL_2,
    SearchFilterChip.SUPERMOVE,
    SearchFilterChip.OBTAIN
)

private sealed class SearchResult {
    abstract val name: String
    abstract val subtitle: String
    abstract val imageRes: Int?
    abstract val chipStyle: ResultChipStyle
    open val abilityBlocks: List<Pair<String, String>> = emptyList()

    data class GearResult(
        val item: GearItem,
        val matchedStatLines: List<String> = emptyList()
    ) : SearchResult() {
        override val name = item.name
        override val subtitle = "${tierStyles.getValue(item.tier).label} ${starString(item.tier.stars)}"
        override val imageRes = item.imageRes
        override val chipStyle = tierStyles.getValue(item.tier).let {
            ResultChipStyle("Gear", it.accent, it.chipBackground)
        }
        override val abilityBlocks = matchedStatLines.map { "Matched stat" to it }
    }

    data class CharacterResult(
        val character: CharacterCard,
        override val abilityBlocks: List<Pair<String, String>>
    ) : SearchResult() {
        override val name = character.variant?.let { "$it ${character.name}" } ?: character.name
        override val subtitle = characterTierStyles.getValue(character.tier).label
        override val imageRes = character.imageResource
        override val chipStyle = characterTierStyles.getValue(character.tier)
    }
}

// A word-boundary split — lowercased, alphanumeric runs only — used for whole-word matching
// in both the query and the searchable text, so "Garb" matches "Kahndaq Garb" but "kahn" does not.
private fun words(text: String): List<String> =
    Regex("[A-Za-z0-9]+").findAll(text.lowercase()).map { it.value }.toList()

private fun matchesWholeWord(query: String, vararg fields: String): Boolean {
    val queryWords = words(query)
    if (queryWords.isEmpty()) return false
    val fieldWords = fields.flatMap { words(it) }.toSet()
    return queryWords.all { it in fieldWords }
}

// Matches "day 40", "Day 40", "day40" etc. inside an obtainMethod entry, so results can be
// sorted chronologically by sign-in-bonus day number instead of by name — a plain
// name-sorted list can't show a gap in the sequence the way a day-ordered one can.
private val dayNumberRegex = Regex("day\\s*(\\d+)", RegexOption.IGNORE_CASE)

private fun extractDayNumber(character: CharacterCard): Int? =
    dayNumberRegex.find(character.obtainMethod.joinToString(" | "))?.groupValues?.get(1)?.toIntOrNull()

// Returns (label, searchableText, displayText) for one ability-style chip. Obtain Method is
// list-shaped (no separate name/description), so it's handled distinctly from the other
// three, which are each a single name+description pair.
private fun abilityFieldFor(chip: SearchFilterChip, character: CharacterCard): Triple<String, String, String> =
    when (chip) {
        SearchFilterChip.PASSIVE -> Triple(
            "Passive", "${character.passiveName} ${character.passiveDescription}",
            "${character.passiveName}: ${character.passiveDescription}"
        )
        SearchFilterChip.SPECIAL_1 -> Triple(
            "Special 1", "${character.special1Name} ${character.special1Description}",
            "${character.special1Name}: ${character.special1Description}"
        )
        SearchFilterChip.SPECIAL_2 -> Triple(
            "Special 2", "${character.special2Name} ${character.special2Description}",
            "${character.special2Name}: ${character.special2Description}"
        )
        SearchFilterChip.SUPERMOVE -> Triple(
            "Supermove", "${character.supermoveName} ${character.supermoveDescription}",
            "${character.supermoveName}: ${character.supermoveDescription}"
        )
        SearchFilterChip.OBTAIN -> Triple(
            "Obtain Method",
            character.obtainMethod.joinToString(" "),
            character.obtainMethod.joinToString("\n").ifBlank { "Not entered yet." }
        )
        else -> error("not an ability chip")
    }

private data class CharacterMatch(
    val character: CharacterCard,
    val abilityBlocks: List<Pair<String, String>>
)

// Decides whether a character is included at all, and which field text (if any) shows
// in its result row. Two independent paths:
//  - Name/variant matches -> always included; every ACTIVE ability/Obtain chip's text is
//    shown (browsing mode: "show me all of this character's selected fields to read").
//  - Name/variant does NOT match -> only included if the query hits one of the SELECTED
//    chips' searchable text; only the field(s) that actually matched are shown
//    (fallback mode: "I don't know the name, but I remember what the field says").
private fun matchCharacter(
    query: String,
    character: CharacterCard,
    activeChips: Set<SearchFilterChip>
): CharacterMatch? {
    val variantOnly = SearchFilterChip.VARIANT in activeChips

    val nameMatches = if (variantOnly) {
        matchesWholeWord(query, character.variant ?: "")
    } else {
        matchesWholeWord(query, character.name, character.variant ?: "", supportEnhancementFamily(character))
    }

    val abilityFields = abilityChipOrder.filter { it in activeChips }.map { abilityFieldFor(it, character) }

    return if (nameMatches) {
        val blocks = abilityFields.map { (label, _, displayText) -> label to displayText }
        CharacterMatch(character, blocks)
    } else {
        val matchedBlocks = abilityFields
            .filter { (_, searchableText, _) -> matchesWholeWord(query, searchableText) }
            .map { (label, _, displayText) -> label to displayText }
        if (matchedBlocks.isNotEmpty()) CharacterMatch(character, matchedBlocks) else null
    }
}

@Composable
fun SearchScreen() {
    var query by remember { mutableStateOf("") }
    var activeChips by remember { mutableStateOf(setOf<SearchFilterChip>()) }
    val context = LocalContext.current

    val results: List<SearchResult> = remember(query, activeChips) {
        if (words(query).isEmpty()) {
            emptyList()
        } else {
            val characterChipOn = SearchFilterChip.CHARACTER in activeChips
            val gearChipOn = SearchFilterChip.GEAR in activeChips
            val showCharacterResults = !gearChipOn || characterChipOn
            val showGearResults = !characterChipOn || gearChipOn

            val gearResults = if (showGearResults) {
                GearRepository.gear.mapNotNull { item ->
                    if (matchesWholeWord(query, item.name)) {
                        SearchResult.GearResult(item)
                    } else if (gearChipOn) {
                        val matchedLines = (item.baseStats + item.maxedStats)
                            .distinct()
                            .filter { matchesWholeWord(query, it) }
                        if (matchedLines.isNotEmpty()) SearchResult.GearResult(item, matchedLines) else null
                    } else {
                        null
                    }
                }
            } else {
                emptyList()
            }

            val characterResults = if (showCharacterResults) {
                val matches = allCharacters.mapNotNull { character ->
                    matchCharacter(query, character, activeChips)
                }
                val ordered = if (SearchFilterChip.OBTAIN in activeChips) {
                    matches.sortedWith(compareBy(nullsLast()) { extractDayNumber(it.character) })
                } else {
                    matches
                }
                ordered.map { SearchResult.CharacterResult(it.character, it.abilityBlocks) }
            } else {
                emptyList()
            }

            gearResults + characterResults
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(ScreenBg)
            .padding(16.dp)
    ) {
        OutlinedTextField(
            value = query,
            onValueChange = { query = it },
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("Search gear or characters", color = TabInactiveTextColor) },
            singleLine = true,
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = TileTitleColor,
                unfocusedTextColor = TileTitleColor,
                focusedBorderColor = TileBorderDefault,
                unfocusedBorderColor = TileBorderDefault,
                cursorColor = TileTitleColor
            )
        )

        Spacer(modifier = Modifier.padding(top = 10.dp))

        FilterChipRow(
            activeChips = activeChips,
            onToggle = { chip ->
                activeChips = if (chip in activeChips) activeChips - chip else activeChips + chip
            }
        )

        Spacer(modifier = Modifier.padding(top = 10.dp))

        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(results) { result ->
                SearchResultRow(
                    result = result,
                    onClick = {
                        when (result) {
                            is SearchResult.GearResult -> {
                                val intent = Intent(context, GearDetailsActivity::class.java)
                                intent.putExtra(EXTRA_GEAR_ID, result.item.id)
                                context.startActivity(intent)
                            }
                            is SearchResult.CharacterResult -> {
                                val intent = Intent(context, CharacterDetailsActivity::class.java)
                                intent.putExtra("characterName", result.character.name)
                                intent.putExtra("characterVariant", result.character.variant)
                                context.startActivity(intent)
                            }
                        }
                    }
                )
            }
        }
    }
}

@Composable
private fun FilterChipRow(
    activeChips: Set<SearchFilterChip>,
    onToggle: (SearchFilterChip) -> Unit
) {
    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
        items(SearchFilterChip.values().toList()) { chip ->
            val isActive = chip in activeChips
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(999.dp))
                    .background(if (isActive) Color(0xFF26215C) else Color.Transparent)
                    .clickable { onToggle(chip) }
                    .padding(horizontal = 12.dp, vertical = 6.dp)
            ) {
                Text(
                    text = chip.label,
                    color = if (isActive) Color(0xFFCECBF6) else TabInactiveTextColor,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}

@Composable
private fun SearchResultRow(
    result: SearchResult,
    onClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(10.dp))
            .background(Color(0xFF161618))
            .clickable { onClick() }
            .padding(10.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            if (result.imageRes != null) {
                val imageScale = when (result) {
                    is SearchResult.GearResult -> ContentScale.Crop
                    is SearchResult.CharacterResult -> ContentScale.Fit
                }
                Image(
                    painter = painterResource(id = result.imageRes!!),
                    contentDescription = result.name,
                    contentScale = imageScale,
                    modifier = Modifier
                        .size(40.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(TilePlaceholderBg)
                )
            } else {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(TilePlaceholderBg)
                )
            }

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = result.name,
                    color = TileTitleColor,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Medium,
                    maxLines = 1
                )
                Text(
                    text = result.subtitle,
                    color = result.chipStyle.accent,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier
                        .clip(RoundedCornerShape(999.dp))
                        .background(result.chipStyle.chipBackground)
                        .padding(horizontal = 8.dp, vertical = 2.dp)
                )
            }
        }

        if (result.abilityBlocks.isNotEmpty()) {
            Column(modifier = Modifier.padding(top = 8.dp)) {
                result.abilityBlocks.forEach { (label, text) ->
                    Text(
                        text = label,
                        color = Color(0xFFCECBF6),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier.padding(top = 6.dp, bottom = 2.dp)
                    )
                    Text(
                        text = text,
                        color = StatTextColor,
                        fontSize = 12.sp
                    )
                }
            }
        }
    }
}