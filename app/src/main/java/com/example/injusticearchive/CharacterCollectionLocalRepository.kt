package com.example.injusticearchive

import android.content.Context

data class CharacterCollectionProgress(
    val owned: Boolean = false,
    val level: Int = 1,
    val elite: String = "Normal",
    val breakthroughs: Int = 0
)

class CharacterCollectionLocalRepository(context: Context) {

    private val preferences = context.applicationContext
        .getSharedPreferences(
            "character_progress",
            Context.MODE_PRIVATE
        )

    fun readProgress(
        character: CharacterCard
    ): CharacterCollectionProgress {

        val key = character.collectionId()

        return CharacterCollectionProgress(
            owned = preferences.getBoolean(
                "${key}_owned", false
            ),
            level = preferences.getInt(
                "${key}_level", 1
            ),
            elite = preferences.getString(
                "${key}_elite", "Normal"
            ) ?: "Normal",
            breakthroughs = preferences.getInt(
                "${key}_breakthroughs", 0
            )
        )
    }

    fun readAllProgress():
            Map<String, CharacterCollectionProgress> {

        return allCharacters.associate { character ->
            character.collectionId() to readProgress(character)
        }
    }
}