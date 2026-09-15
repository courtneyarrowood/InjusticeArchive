package com.example.injusticearchive

// Support Enhancement cards are shared across an entire character "family" --
// not per CharacterCard variant, and in a few cases not even matching the
// variant's own base `name` field (e.g. Jessica Cruz shares Green Lantern's
// cards). Keyed here by the canonical family name.
data class SupportEnhancementSet(
    val healthRes: Int,
    val damageRes: Int,
    val energyRes: Int
)

val supportEnhancementData: Map<String, SupportEnhancementSet> = mapOf(
    "Aquaman" to SupportEnhancementSet(R.drawable.aquaman_support_health, R.drawable.aquaman_support_damage, R.drawable.aquaman_support_energy),
    "Ares" to SupportEnhancementSet(R.drawable.ares_support_health, R.drawable.ares_support_damage, R.drawable.ares_support_energy),
    "Bane" to SupportEnhancementSet(R.drawable.bane_support_health, R.drawable.bane_support_damage, R.drawable.bane_support_energy),
    "Batgirl" to SupportEnhancementSet(R.drawable.batgirl_support_health, R.drawable.batgirl_support_damage, R.drawable.batgirl_support_energy),
    "Batman" to SupportEnhancementSet(R.drawable.batman_support_health, R.drawable.batman_support_damage, R.drawable.batman_support_energy),
    "Black Adam" to SupportEnhancementSet(R.drawable.black_adam_support_health, R.drawable.black_adam_support_damage, R.drawable.black_adam_support_energy),
    "Catwoman" to SupportEnhancementSet(R.drawable.catwoman_support_health, R.drawable.catwoman_support_damage, R.drawable.catwoman_support_energy),
    "Cyborg" to SupportEnhancementSet(R.drawable.cyborg_support_health, R.drawable.cyborg_support_damage, R.drawable.cyborg_support_energy),
    "Deadshot" to SupportEnhancementSet(R.drawable.deadshot_support_health, R.drawable.deadshot_support_damage, R.drawable.deadshot_support_energy),
    "Deathstroke" to SupportEnhancementSet(R.drawable.deathstroke_support_health, R.drawable.deathstroke_support_damage, R.drawable.deathstroke_support_energy),
    "Doomsday" to SupportEnhancementSet(R.drawable.doomsday_support_health, R.drawable.doomsday_support_damage, R.drawable.doomsday_support_energy),
    "Green Arrow" to SupportEnhancementSet(R.drawable.green_arrow_support_health, R.drawable.green_arrow_support_damage, R.drawable.green_arrow_support_energy),
    "Green Lantern" to SupportEnhancementSet(R.drawable.green_lantern_support_health, R.drawable.green_lantern_support_damage, R.drawable.green_lantern_support_energy),
    "Harley Quinn" to SupportEnhancementSet(R.drawable.harley_quinn_support_health, R.drawable.harley_quinn_support_damage, R.drawable.harley_quinn_support_energy),
    "Hawkgirl" to SupportEnhancementSet(R.drawable.hawkgirl_support_health, R.drawable.hawkgirl_support_damage, R.drawable.hawkgirl_support_energy),
    "Killer Croc" to SupportEnhancementSet(R.drawable.killer_croc_support_health, R.drawable.killer_croc_support_damage, R.drawable.killer_croc_support_energy),
    "Lex Luthor" to SupportEnhancementSet(R.drawable.lex_luthor_support_health, R.drawable.lex_luthor_support_damage, R.drawable.lex_luthor_support_energy),
    "Lobo" to SupportEnhancementSet(R.drawable.lobo_support_health, R.drawable.lobo_support_damage, R.drawable.lobo_support_energy),
    "Nightwing" to SupportEnhancementSet(R.drawable.nightwing_support_health, R.drawable.nightwing_support_damage, R.drawable.nightwing_support_energy),
    "Raven" to SupportEnhancementSet(R.drawable.raven_support_health, R.drawable.raven_support_damage, R.drawable.raven_support_energy),
    "Scorpion" to SupportEnhancementSet(R.drawable.scorpion_support_health, R.drawable.scorpion_support_damage, R.drawable.scorpion_support_energy),
    "Shazam" to SupportEnhancementSet(R.drawable.shazam_support_health, R.drawable.shazam_support_damage, R.drawable.shazam_support_energy),
    "Sinestro" to SupportEnhancementSet(R.drawable.sinestro_support_health, R.drawable.sinestro_support_damage, R.drawable.sinestro_support_energy),
    "Solomon Grundy" to SupportEnhancementSet(R.drawable.solomon_grundy_support_health, R.drawable.solomon_grundy_support_damage, R.drawable.solomon_grundy_support_energy),
    "Superman" to SupportEnhancementSet(R.drawable.superman_support_health, R.drawable.superman_support_damage, R.drawable.superman_support_energy),
    "The Flash" to SupportEnhancementSet(R.drawable.the_flash_support_health, R.drawable.the_flash_support_damage, R.drawable.the_flash_support_energy),
    "The Joker" to SupportEnhancementSet(R.drawable.the_joker_support_health, R.drawable.the_joker_support_damage, R.drawable.the_joker_support_energy),
    "Wonder Woman" to SupportEnhancementSet(R.drawable.wonder_woman_support_health, R.drawable.wonder_woman_support_damage, R.drawable.wonder_woman_support_energy),
    "Zod" to SupportEnhancementSet(R.drawable.zod_support_health, R.drawable.zod_support_damage, R.drawable.zod_support_energy),
)

// Maps a character's own `name` field to the family name their Support
// Enhancement cards actually belong to. Anything not listed here just uses
// its own name unchanged (the common case).
private val supportEnhancementFamilyAliases: Map<String, String> = mapOf(
    "General Zod" to "Zod",
    "Jessica Cruz" to "Green Lantern",
    "Lord Joker" to "The Joker",
    "The Joker Unhinged" to "The Joker",
    "Batman Beyond" to "Batman",
    "The Merciless" to "Ares",
    "The Batman Who Laughs" to "The Joker",
    "Wally West" to "The Flash",
)

fun supportEnhancementFamily(character: CharacterCard): String {
    return supportEnhancementFamilyAliases[character.name] ?: character.name
}

fun getSupportEnhancements(character: CharacterCard): SupportEnhancementSet? {
    return supportEnhancementData[supportEnhancementFamily(character)]
}
