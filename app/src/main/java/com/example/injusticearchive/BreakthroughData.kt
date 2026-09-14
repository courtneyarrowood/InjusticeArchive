package com.example.injusticearchive

data class BreakthroughRotation(val tier: String, val days: String)

val breakthroughSchedule = listOf(
    BreakthroughRotation("Bronze", "Monday  Wednesday"),
    BreakthroughRotation("Silver", "Tuesday  Thursday"),
    BreakthroughRotation("Gold", "Friday  Saturday  Sunday")
)

data class GoldBreakthroughRotation(val characters: List<String>)

val goldBreakthroughRotation = listOf(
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
