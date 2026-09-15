package com.example.injusticearchive

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class ObtainMethodDetailsActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val characterName = intent.getStringExtra("characterName")
        val characterVariant = intent.getStringExtra("characterVariant")

        val character = allCharacters.firstOrNull {
            it.name == characterName && it.variant == characterVariant
        }

        setContent {
            ObtainMethodDetailsScreen(character = character, onBack = { finish() })
        }
    }
}

@Composable
fun ObtainMethodDetailsScreen(
    character: CharacterCard?,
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
            if (character == null) {
                Text(
                    text = "Character not found.",
                    color = EmptyStateColor,
                    fontSize = 13.sp
                )
                return@Column
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.clickable { onBack() }
            ) {
                Icon(
                    imageVector = androidx.compose.material.icons.Icons.Filled.ArrowBack,
                    contentDescription = "Back",
                    tint = TileTitleColor
                )
                Spacer(modifier = Modifier.padding(start = 6.dp))
                Text(
                    text = character.displayName(),
                    color = TileTitleColor,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium
                )
            }

            Spacer(modifier = Modifier.padding(top = 14.dp))

            Image(
                painter = painterResource(character.imageResource),
                contentDescription = character.displayName(),
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .width(140.dp)
                    .aspectRatio(0.72f)
                    .clip(RoundedCornerShape(10.dp))
                    .background(TilePlaceholderBg)
            )

            Spacer(modifier = Modifier.padding(top = 16.dp))

            Text(
                text = "OBTAIN METHODS",
                color = TabInactiveTextColor,
                fontSize = 11.sp,
                fontWeight = FontWeight.Medium
            )

            Spacer(modifier = Modifier.padding(top = 8.dp))

            if (character.obtainMethod.isEmpty()) {
                Text(
                    text = "Not entered yet.",
                    color = EmptyStateColor,
                    fontSize = 13.sp
                )
            } else {
                character.obtainMethod.forEach { method ->
                    Text(
                        text = method,
                        color = StatTextColor,
                        fontSize = 13.sp,
                        modifier = Modifier.padding(bottom = 6.dp)
                    )
                }
            }
        }
    }
}