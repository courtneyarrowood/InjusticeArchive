package com.example.injusticearchive

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.ComponentActivity

class CharacterDetailsActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val characterName = intent.getStringExtra("characterName")
        val characterVariant = intent.getStringExtra("characterVariant")

        val selectedCharacter = allCharacters.first {
            it.name == characterName && it.variant == characterVariant
        }

        setContent {
            CharacterDetailsScreen(character = selectedCharacter, onBack = { finish() })
        }
    }
}