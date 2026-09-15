package com.example.injusticearchive

import android.content.Intent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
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
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Tier colors for CharacterFilter (Bronze/Silver/Gold/Metal + All), shared between
// ObtainMethodScreen and CharacterScreen now that both use the same pill-style filter row.
internal data class CharacterFilterStyle(val accent: Color, val chipBackground: Color)

internal val characterFilterStyles: Map<CharacterFilter, CharacterFilterStyle> = mapOf(
    CharacterFilter.All to CharacterFilterStyle(Color(0xFFE8E6DF), Color(0xFF2A2A2E)),
    CharacterFilter.Bronze to CharacterFilterStyle(Color(0xFFC17A4B), Color(0xFF3A2415)),
    CharacterFilter.Silver to CharacterFilterStyle(Color(0xFFC9CDD3), Color(0xFF2C2E30)),
    CharacterFilter.Gold to CharacterFilterStyle(Color(0xFFF4C542), Color(0xFF4A3A05)),
    CharacterFilter.Metal to CharacterFilterStyle(Color(0xFF7E93A6), Color(0xFF1F2A33))
)

@Composable
fun ObtainMethodScreen() {
    var selectedFilter by remember { mutableStateOf(CharacterFilter.All) }
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(ScreenBg)
            .padding(16.dp)
    ) {
        LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            items(CharacterFilter.values().toList()) { filter ->
                val style = characterFilterStyles.getValue(filter)
                val isActive = filter == selectedFilter

                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(999.dp))
                        .background(if (isActive) style.chipBackground else Color.Transparent)
                        .clickable { selectedFilter = filter }
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                ) {
                    Text(
                        text = filter.name,
                        color = if (isActive) style.accent else TabInactiveTextColor,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }

        Column(modifier = Modifier.padding(top = 14.dp)) {
            val displayedCharacters = when (selectedFilter) {
                CharacterFilter.All -> allCharacters.sortedWith(
                    compareBy<CharacterCard> { it.name }.thenBy { it.variant ?: "" }
                )
                CharacterFilter.Bronze -> allCharacters.filter { it.tier == Tier.Bronze }
                CharacterFilter.Silver -> allCharacters.filter { it.tier == Tier.Silver }
                CharacterFilter.Gold -> allCharacters.filter { it.tier == Tier.Gold }
                CharacterFilter.Metal -> allCharacters.filter { it.tier == Tier.Metal }
            }

            LazyVerticalGrid(
                columns = GridCells.Fixed(3),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(displayedCharacters) { character ->
                    Box(
                        modifier = Modifier
                            .size(width = 130.dp, height = 175.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(TilePlaceholderBg)
                            .clickable {
                                val intent = Intent(context, ObtainMethodDetailsActivity::class.java)
                                intent.putExtra("characterName", character.name)
                                intent.putExtra("characterVariant", character.variant)
                                context.startActivity(intent)
                            }
                    ) {
                        Image(
                            painter = painterResource(character.imageResource),
                            contentDescription = character.displayName(),
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Fit
                        )
                    }
                }
            }
        }
    }
}