package com.example.injusticearchive


data class SurvivorRotation(val gearSet: String, val imageResource: Int)
val localSurvivorSchedule = listOf(
    SurvivorRotation("4th World", imageResource = R.drawable.fourth_world_set),
    SurvivorRotation("LexCorp", imageResource = R.drawable.lexcorp_set),
    SurvivorRotation("League of Assassins", imageResource = R.drawable.league_of_assassins_set),
    SurvivorRotation("Suicide Squad Companions", imageResource = R.drawable.suicide_squad_companion_set),
)

val survivorSchedule: List<SurvivorRotation>
    get() = SurvivorConfigStore.current.rotation