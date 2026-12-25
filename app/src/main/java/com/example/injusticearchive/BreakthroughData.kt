package com.example.injusticearchive

import java.time.DayOfWeek
import java.time.format.TextStyle
import java.util.Locale

data class BreakthroughRotation(val tier: String, val days: String)

val breakthroughSchedule: List<BreakthroughRotation>
    get() = listOf("Bronze", "Silver", "Gold").map { tier ->

        val days = DayOfWeek.values()
            .filter {
                BreakthroughConfigStore.current.dailyTiers[it] == tier
            }
            .joinToString("  ") {
                it.getDisplayName(TextStyle.FULL, Locale.US)
            }

        BreakthroughRotation(tier, days)
    }

data class GoldBreakthroughRotation(val characters: List<String>)

val localGoldBreakthroughRotation = listOf(
    GoldBreakthroughRotation(listOf("Raven", "Superman", "The Arkham Knight")),

    GoldBreakthroughRotation(listOf("Killer Croc", "Harley Quinn", "Martian Manhunter")),

    GoldBreakthroughRotation(listOf("Green Lantern","Hawkgirl", "Lobo")),

    GoldBreakthroughRotation(listOf("Batman", "Doomsday", "Lex Luthor")),

    GoldBreakthroughRotation(listOf("Ares", "Bane", "Killer Frost")),

    GoldBreakthroughRotation(listOf("Green Arrow", "Scorpion", "Sinestro")),

    GoldBreakthroughRotation(listOf("Darkseid", "Nightwing", "The Joker")),

    GoldBreakthroughRotation(listOf("Aquaman", "Shazam", "Zod")),

    GoldBreakthroughRotation(listOf("Catwoman", "Deathstroke", "Raven")),

    GoldBreakthroughRotation(listOf("Batgirl", "Black Adam", "Cyborg")),

    GoldBreakthroughRotation(listOf("Deadshot", "Static", "Wonder Woman")),

    GoldBreakthroughRotation(listOf("Solomon Grundy", "The Flash","Zatanna")),
)

val goldBreakthroughRotation: List<GoldBreakthroughRotation>
    get() = BreakthroughConfigStore.current.rotation
