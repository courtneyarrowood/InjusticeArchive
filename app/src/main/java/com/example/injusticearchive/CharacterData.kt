package com.example.injusticearchive


data class CharacterCard(val name: String, val variant: String?, val tier: Tier, val imageResource: Int, val obtainMethod: List<String> = emptyList(), val passiveName: String = "Unknown", val speacial1Name: String = "Unknown", val special2Name: String = "Unknown", val supermoveName: String = "Unknown")

enum class Tier {
    Bronze,
    Silver,
    Gold,
    Metal
}

enum class CharacterFilter {
    All,
    Bronze,
    Silver,
    Gold,
    Metal
}

val allCharacters = listOf(

    // -------------------------------------------- BRONZE CHARACTERS ---------------------------------------- //
    CharacterCard("Catwoman", "Regime", Tier.Bronze, imageResource = R.drawable.catwoman_regime, listOf("Store", "Bronze Booster Pack"), "Sharpened Claws", "Cat Claws", "Cat Dash", "Nine Lives"),
    CharacterCard("Cyborg", null, Tier.Bronze, imageResource = R.drawable.cyborg,listOf("Store", "Bronze Booster Pack"), "Self-Repair", "Sonic Disrupter", "Target Acquired", "Target Lock"),
    CharacterCard("Deathstroke", "Insurgency", Tier.Bronze, imageResource = R.drawable.deathstroke_insurgency, listOf("Store", "Bronze Booster Pack"),  "Lock and Load", "Sword Spin", "Full Auto", "Eye for an Eye"),
    CharacterCard("Green Arrow","Insurgency", Tier.Bronze, imageResource = R.drawable.green_arrow_insurgency, listOf("Store", "Bronze Booster Pack"),  "Tactics", "Electric Arrow", "Savage Blast", "Arsenal Assault"),
    CharacterCard("Green Lantern",null, Tier.Bronze, imageResource = R.drawable.green_lantern, listOf("Store", "Bronze Booster Pack"),  "Energy Shield", "Turbine Smash", "Rocket Barrage", "Beware My Power"),
    CharacterCard("Green Lantern","New 52", Tier.Bronze, imageResource = R.drawable.green_lantern_new_52, listOf("WBID Unlock"),  "Protective Shield", "Turbine Smash", "Grand Slam", "Beware My Power"),
    CharacterCard("Harley Quinn", null, Tier.Bronze, imageResource = R.drawable.harley_quinn,listOf("Store", "Bronze Booster Pack"),  "Crazy Love", "Cartwheel", "Bag-o-Tricks", "Mallet Bomb"),
    CharacterCard("Lex Luthor", null, Tier.Bronze, imageResource = R.drawable.lex_luthor, listOf("Store", "Bronze Booster Pack"),  "Advanced Power Source", "Lance Blast", "Gravity Pull", "Coordinates Received"),
    CharacterCard("Nightwing", null, Tier.Bronze, imageResource = R.drawable.nightwing, listOf("Store", "Bronze Booster Pack"),  "Hand-to-Hand Combatant", "Ground Sparks", "Staff Spin", "Dark as Night"),
    CharacterCard("Sinestro", null, Tier.Bronze, imageResource = R.drawable.sinestro, listOf("Store", "Bronze Booster Pack"),  "Powered By Fear", "Death From Above", "Fear Blasts", "Sinestro's Might"),
    CharacterCard("Solomon Grundy", "Regime", Tier.Bronze, imageResource = R.drawable.solomon_grundy_regime, listOf("Store", "Bronze Booster Pack"),  "Born on a Monday", "Cleaver Spin", "Grave Rat", "Grave Digger"),
    CharacterCard("The Flash", null, Tier.Bronze, imageResource = R.drawable.the_flash, listOf("Store", "Bronze Booster Pack"),  "Speedforce", "Lightning Kick", "Sonic Pound", "Speed Zone"),
    CharacterCard("The Flash", "New 52", Tier.Bronze, imageResource = R.drawable.the_flash_new_52, listOf("Bronze Booster Pack"),  "", "", "", ""),

    // -------------------------------------------- SILVER CHARACTERS ---------------------------------------- //
    CharacterCard("Bane", "Knightfall", Tier.Silver, imageResource = R.drawable.bane_knightfall, listOf("Silver Booster Pack")),
    CharacterCard("Bane", "Regime", Tier.Silver, imageResource = R.drawable.bane_regime, listOf("Store", "Silver Booster Pack")),
    CharacterCard("Black Adam", null, Tier.Silver, imageResource = R.drawable.black_adam, listOf("Store", "Silver Booster Pack")),
    CharacterCard("Catwoman", null, Tier.Silver, imageResource = R.drawable.catwoman, listOf("Store", "Silver Booster Pack")),
    CharacterCard("Cyborg", "Regime", Tier.Silver, imageResource = R.drawable.cyborg_regime, listOf("Store", "Silver Booster Pack")),
    CharacterCard("Deathstroke",null, Tier.Silver, imageResource = R.drawable.deathstroke, listOf("Store", "Silver Booster Pack")),
    CharacterCard("Doomsday", "Regime", Tier.Silver, imageResource = R.drawable.doomsday_regime, listOf("Store", "Silver Booster Pack")),
    CharacterCard("Green Arrow", null, Tier.Silver, imageResource = R.drawable.green_arrow, listOf("Store", "Silver Booster Pack")),
    CharacterCard("Green Lantern", "Regime", Tier.Silver, imageResource = R.drawable.green_lantern_regime, listOf("Store", "Silver Booster Pack")),
    CharacterCard("Harley Quinn", "Insurgency", Tier.Silver, imageResource = R.drawable.harley_quinn_insurgency, listOf("Store", "Silver Booster Pack")),
    CharacterCard("Lex Luthor", "Insurgency", Tier.Silver, imageResource = R.drawable.lex_luthor_insurgency, listOf("Store", "Silver Booster Pack")),
    CharacterCard("Nightwing", "Regime", Tier.Silver, imageResource = R.drawable.nightwing_regime, listOf("Store", "Silver Booster Pack")),
    CharacterCard("Sinestro", "Regime", Tier.Silver, imageResource = R.drawable.sinestro_regime, listOf("Store", "Silver Booster Pack")),
    CharacterCard("Solomon Grundy",null, Tier.Silver, imageResource = R.drawable.solomon_grundy, listOf("Store", "Silver Booster Pack")),
    CharacterCard("The Flash", "Regime", Tier.Silver, imageResource = R.drawable.the_flash_regime, listOf("Store", "Silver Booster Pack")),
    CharacterCard("The Joker", null, Tier.Silver, imageResource = R.drawable.the_joker, listOf("Store", "Silver Booster Pack")),
    CharacterCard("Wonder Woman", null, Tier.Silver, imageResource = R.drawable.wonder_woman, listOf("Store", "Silver Booster Pack")),

    // -------------------------------------------- GOLD CHARACTERS ---------------------------------------- //
    CharacterCard("Aquaman", null, Tier.Gold, imageResource = R.drawable.aquaman, listOf("Challenge")),
    CharacterCard("Aquaman", "Flashpoint", Tier.Gold, imageResource = R.drawable.aquaman_flashpoint, listOf("Online Battle")),
    CharacterCard("Aquaman", "Injustice 2", Tier.Gold, imageResource = R.drawable.aquaman_injustice_2, listOf("Challenge")),
    CharacterCard("Aquaman", "Regime", Tier.Gold, imageResource = R.drawable.aquaman_regime, listOf("Gold Booster Pack", "Aquaman Celebration Pack")),
    CharacterCard("Ares", null, Tier.Gold, imageResource = R.drawable.ares, listOf("Online Battle")),
    CharacterCard("Bane", null, Tier.Gold, imageResource = R.drawable.bane, listOf("Store")),
    CharacterCard("Bane", "Arkham Origins", Tier.Gold, imageResource = R.drawable.bane_arkham_origins, listOf("Challenge")),
    CharacterCard("Bane", "Luchador", Tier.Gold, imageResource = R.drawable.bane_luchador, listOf("Challenge")),
    CharacterCard("Batgirl", null, Tier.Gold, imageResource = R.drawable.batgirl, listOf("Challenge")),
    CharacterCard("Batgirl", "Arkham Knight", Tier.Gold, imageResource = R.drawable.batgirl_arkham_knight, listOf("Challenge")),
    CharacterCard("Batgirl", "Cassandra Cain", Tier.Gold, imageResource = R.drawable.batgirl_cassandra_cain, listOf("Online Battle")),
    CharacterCard("Batman", null, Tier.Gold, imageResource = R.drawable.batman, listOf("Store")),
    CharacterCard("Batman", "Arkham Knight", Tier.Gold, imageResource = R.drawable.batman_arkham_knight, listOf("Gold Booster Pack")),
    CharacterCard("Batman", "Arkham Origins", Tier.Gold, imageResource = R.drawable.batman_arkham_origins, listOf("Store")),
    CharacterCard("Batman", "Batman Ninja", Tier.Gold, imageResource = R.drawable.batman_batman_ninja, listOf("Challenge")),
    CharacterCard("Batman", "Beyond", Tier.Gold, imageResource = R.drawable.batman_beyond, listOf("Gold Booster Pack")),
    CharacterCard("Batman Beyond", "Animated", Tier.Gold, imageResource = R.drawable.batman_beyond_animated, listOf("Challenge")),
    CharacterCard("Batman", "Blackest Night", Tier.Gold, imageResource = R.drawable.batman_blackest_night, listOf("Challenge")),
    CharacterCard("Batman", "Dawn of Justice", Tier.Gold, imageResource = R.drawable.batman_dawn_of_justice, listOf("Gold Booster Pack")),
    CharacterCard("Batman", "Flashpoint", Tier.Gold, imageResource = R.drawable.batman_flashpoint, listOf("Challenge")),
    CharacterCard("Batman", "Gaslight", Tier.Gold, imageResource = R.drawable.batman_gaslight, listOf("Challenge")),
    CharacterCard("Batman", "Insurgency", Tier.Gold, imageResource = R.drawable.batman_insurgency, listOf("Gold Booster Pack", "Phantom Zone: Veteran")),
    CharacterCard("Batman", "Red Son", Tier.Gold, imageResource = R.drawable.batman_red_son, listOf("Red Son Booster Pack")),
    CharacterCard("Black Adam", "Kahndaq", Tier.Gold, imageResource = R.drawable.black_adam_kahndaq, listOf("Challenge")),
    CharacterCard("Black Adam", "Regime", Tier.Gold, imageResource = R.drawable.black_adam_regime, listOf("Gold Booster Pack")),
    CharacterCard("Catwoman", "Ame-Comi", Tier.Gold, imageResource = R.drawable.catwoman_ame_comi, listOf("Challenge")),
    CharacterCard("Catwoman", "Arkham Knight", Tier.Gold, imageResource = R.drawable.catwoman_arkham_knight, listOf("Challenge")),
    CharacterCard("Catwoman", "Batman Returns", Tier.Gold, imageResource = R.drawable.catwoman_batman_returns, listOf("Store", "Gold Booster Pack")),
    CharacterCard("Cyborg", "Teen Titans", Tier.Gold, imageResource = R.drawable.cyborg_teen_titans, listOf("Store", "Gold Booster Pack")),
    CharacterCard("Darkseid", null, Tier.Gold, imageResource = R.drawable.darkseid, listOf("Challenge")),
    CharacterCard("Darkseid", "Apokolips", Tier.Gold, imageResource = R.drawable.darkseid_apokolips, listOf("Challenge")),
    CharacterCard("Deadshot", "Arkham Origins", Tier.Gold, imageResource = R.drawable.deadshot_arkham_origins, listOf("Online Battle")),
    CharacterCard("Deadshot", "Suicide Squad", Tier.Gold, imageResource = R.drawable.deadshot_suicide_squad, listOf("Challenge")),
    CharacterCard("Deathstroke", "Arkham Origins", Tier.Gold, imageResource = R.drawable.deathstroke_arkham_origins, listOf("Challenge")),
    CharacterCard("Deathstroke", "Flashpoint", Tier.Gold, imageResource = R.drawable.deathstroke_flashpoint, listOf("Online Battle")),
    CharacterCard("Deathstroke", "Red Son", Tier.Gold, imageResource = R.drawable.deathstroke_red_son, listOf("Gold Booster Pack")),
    CharacterCard("Doomsday", null, Tier.Gold, imageResource = R.drawable.doomsday, listOf("Store", "Gold Booster Pack")),
    CharacterCard("Doomsday", "Blackest Night", Tier.Gold, imageResource = R.drawable.doomsday_blackest_night, listOf("Online Battle")),
    CharacterCard("Doomsday", "Containment", Tier.Gold, imageResource = R.drawable.doomsday_containment, listOf("Gold Booster Pack")),
    CharacterCard("General Zod", "Man of Steel", Tier.Gold, imageResource = R.drawable.general_zod_man_of_steel, listOf("Store", "Gold Booster Pack")),
    CharacterCard("Green Arrow", "Arrow", Tier.Gold, imageResource = R.drawable.green_arrow_arrow, listOf("Store", "Gold Booster Pack")),
    CharacterCard("Green Arrow", "Rebirth", Tier.Gold, imageResource = R.drawable.green_arrow_rebirth, listOf("Challenge")),
    CharacterCard("Green Lantern", "John Stewart", Tier.Gold, imageResource = R.drawable.green_lantern_john_stewart, listOf("Challenge")),
    CharacterCard("Green Lantern", "Red Son", Tier.Gold, imageResource = R.drawable.green_lantern_red_son, listOf("Challenge")),
    CharacterCard("Hal Jordan","Red Lantern", Tier.Gold, imageResource = R.drawable.hal_jordan_red_lantern, listOf("Challenge")),
    CharacterCard("Hal Jordan", "Yellow Lantern", Tier.Gold, imageResource = R.drawable.hal_jordan_yellow_lantern, listOf("Challenge")),
    CharacterCard("Harley Quinn", "Animated", Tier.Gold, imageResource = R.drawable.harley_quinn_animated, listOf("Store", "Gold Booster Pack")),
    CharacterCard("Harley Quinn", "Arkham", Tier.Gold, imageResource = R.drawable.harley_quinn_arkham, listOf("Gold Booster Pack")),
    CharacterCard("Harley Quinn", "Arkham Knight", Tier.Gold, imageResource = R.drawable.harley_quinn_arkham_knight, listOf("Challenge")),
    CharacterCard("Harley Quinn", "Suicide Squad", Tier.Gold, imageResource = R.drawable.harley_quinn_suicide_squad, listOf("Challenge")),
    CharacterCard("Hawkgirl", null, Tier.Gold, imageResource = R.drawable.hawkgirl, listOf("Gold Booster Pack")),
    CharacterCard("Hawkgirl", "Blackest Night", Tier.Gold, imageResource = R.drawable.hawkgirl_blackest_night, listOf("Online Battle")),
    CharacterCard("Hawkgirl", "Earth 2", Tier.Gold, imageResource = R.drawable.hawkgirl_earth_2, listOf("Challenge")),
    CharacterCard("Hawkgirl", "Regime", Tier.Gold, imageResource = R.drawable.hawkgirl_regime, listOf("Challenge")),
    CharacterCard("Jessica Cruz", "Rebirth", Tier.Gold, imageResource = R.drawable.jessica_cruz_rebirth, listOf("Challenge")),
    CharacterCard("Killer Croc", "Arkham", Tier.Gold, imageResource = R.drawable.killer_croc_arkham, listOf("Challenge")),
    CharacterCard("Killer Frost", null, Tier.Gold, imageResource = R.drawable.killer_frost, listOf("Challenge")),
    CharacterCard("Killer Frost", "Regime", Tier.Gold, imageResource = R.drawable.killer_frost_regime, listOf("Gold Booster Pack")),
    CharacterCard("Lex Luthor", "Krypto", Tier.Gold, imageResource = R.drawable.lex_luthor_krypto, listOf("Store", "Gold Booster Pack")),
    CharacterCard("Lobo", null, Tier.Gold, imageResource = R.drawable.lobo, listOf("Store", "Gold Booster Pack")),
    CharacterCard("Lobo", "Bounty Hunter", Tier.Gold, imageResource = R.drawable.lobo_bounty_hunter, listOf("Gold Booster Pack")),
    CharacterCard("Lord Joker", "Batman Ninja", Tier.Gold, imageResource = R.drawable.lord_joker_batman_ninja, listOf("Challenge")),
    CharacterCard("Martian Manhunter", null, Tier.Gold, imageResource = R.drawable.martian_manhunter, listOf("Challenge")),
    CharacterCard("Martian Manhunter", "Blackest Night", Tier.Gold, imageResource = R.drawable.martian_manhunter_blackest_night, listOf("Online Battle")),
    CharacterCard("Nightwing", "New 52", Tier.Gold, imageResource = R.drawable.nightwing_new_52, listOf("Store", "Gold Booster Pack")),
    CharacterCard("Raven", null, Tier.Gold, imageResource = R.drawable.raven, listOf("Challenge")),
    CharacterCard("Raven", "Rebirth", Tier.Gold, imageResource = R.drawable.raven_rebirth, listOf("Challenge")),
    CharacterCard("Raven", "Regime", Tier.Gold, imageResource = R.drawable.raven_regime, listOf("Gold Booster Pack")),
    CharacterCard("Raven", "Teen Titans", Tier.Gold, imageResource = R.drawable.raven_teen_titans, listOf("Challenge")),
    CharacterCard("Reverse Flash", null, Tier.Gold, imageResource = R.drawable.reverse_flash, listOf("Online Battle", "Character Bundle Flash TV Pack")),
    CharacterCard("Scorpion", "Klassic", Tier.Gold, imageResource = R.drawable.scorpion_klassic, listOf("Challenge")),
    CharacterCard("Scorpion", "Mortal Kombat", Tier.Gold, imageResource = R.drawable.scorpion_mortal_kombat, listOf("Challenge")),
    CharacterCard("Scorpion", "Mortal Kombat X", Tier.Gold, imageResource = R.drawable.scorpion_mortal_kombat_x, listOf("Challenge")),
    CharacterCard("Shazam", null, Tier.Gold, imageResource = R.drawable.shazam, listOf("Gold Booster Pack")),
    CharacterCard("Sinestro", "Antimatter", Tier.Gold, imageResource = R.drawable.sinestro_antimatter, listOf("Challenge")),
    CharacterCard("Sinestro", "Green Lantern", Tier.Gold, imageResource = R.drawable.sinestro_green_lantern, listOf("Store", "Gold Booster Pack")),
    CharacterCard("Solomon Grundy", "Boss", Tier.Gold, imageResource = R.drawable.solomon_grundy_boss, listOf("Gold Booster Pack")),
    CharacterCard("Solomon Grundy", "Earth 2", Tier.Gold, imageResource = R.drawable.solomon_grundy_earth_2, listOf("Challenge")),
    CharacterCard("Solomon Grundy", "Red Son", Tier.Gold, imageResource = R.drawable.solomon_grundy_red_son, listOf("Gold Booster Pack")),
    CharacterCard("Static", null, Tier.Gold, imageResource = R.drawable.static_prime, listOf("Challenge")),
    CharacterCard("Superman", null, Tier.Gold, imageResource = R.drawable.superman, listOf("Store", "Gold Booster Pack")),
    CharacterCard("Superman", "Blackest Night", Tier.Gold, imageResource = R.drawable.superman_blackest_night, listOf("Online Battle")),
    CharacterCard("Superman", "Dawn of Justice", Tier.Gold, imageResource = R.drawable.superman_dawn_of_justice, listOf("Challenge")),
    CharacterCard("Superman", "Godfall", Tier.Gold, imageResource = R.drawable.superman_godfall, listOf("Challenge")),
    CharacterCard("Superman", "Injustice 2", Tier.Gold, imageResource = R.drawable.superman_injustice_2, listOf("Gold Booster Pack")),
    CharacterCard("Superman", "Man of Steel", Tier.Gold, imageResource = R.drawable.superman_man_of_steel, listOf("Store", "Gold Booster Pack")),
    CharacterCard("Superman", "New 52", Tier.Gold, imageResource = R.drawable.superman_new_52, listOf("Challenge")),
    CharacterCard("Superman", "Prison", Tier.Gold, imageResource = R.drawable.superman_prison, listOf("Gold Booster Pack")),
    CharacterCard("Superman", "Red Son", Tier.Gold, imageResource = R.drawable.superman_red_son, listOf("Gold Booster Pack")),
    CharacterCard("Superman", "Regime", Tier.Gold, imageResource = R.drawable.superman_regime, listOf("Store", "Gold Booster Pack")),
    CharacterCard("The Arkham Knight", "Arkham Knight", Tier.Gold, imageResource = R.drawable.the_arkham_knight_arkham_knight, listOf("Challenge")),
    CharacterCard("The Flash", "Blackest Night", Tier.Gold, imageResource = R.drawable.the_flash_blackest_night, listOf("Online Battle")),
    CharacterCard("The Flash", "Earth 2", Tier.Gold, imageResource = R.drawable.the_flash_earth_2, listOf("Gold Booster Pack")),
    CharacterCard("The Flash", "Elseworld", Tier.Gold, imageResource = R.drawable.the_flash_elseworld, listOf("Gold Booster Pack")),
    CharacterCard("The Flash", "Metahuman", Tier.Gold, imageResource = R.drawable.the_flash_metahuman, listOf("Online Battle", "Character Bundle Flash TV Pack")),
    CharacterCard("The Joker", "Arkham Origins", Tier.Gold, imageResource = R.drawable.the_joker_arkham_origins, listOf("Gold Booster Pack")),
    CharacterCard("The Joker", "Insurgency", Tier.Gold, imageResource = R.drawable.the_joker_insurgency, listOf("Store", "Gold Booster Pack")),
    CharacterCard("The Joker", "Suicide Squad", Tier.Gold, imageResource = R.drawable.the_joker_suicide_squad, listOf("Challenge")),
    CharacterCard("The Joker", "The Killing Joke", Tier.Gold, imageResource = R.drawable.the_joker_the_killing_joke, listOf("Store")),
    CharacterCard("The Joker Unhinged", "Suicide Squad", Tier.Gold, imageResource = R.drawable.the_joker_unhinged_suicide_squad, listOf("Online Battle")),
    CharacterCard("Wally West", "Rebirth", Tier.Gold, imageResource = R.drawable.wally_west_rebirth, listOf("Online Battle")),
    CharacterCard("Wonder Woman", "600", Tier.Gold, imageResource = R.drawable.wonder_woman_600, listOf("Gold Booster Pack")),
    CharacterCard("Wonder Woman", "Dawn of Justice", Tier.Gold, imageResource = R.drawable.wonder_woman_dawn_of_justice, listOf("Challenge")),
    CharacterCard("Wonder Woman", "New 52", Tier.Gold, imageResource = R.drawable.wonder_woman_new_52, listOf("Challenge")),
    CharacterCard("Wonder Woman", "Red Son", Tier.Gold, imageResource = R.drawable.wonder_woman_red_son, listOf("Gold Booster Pack")),
    CharacterCard("Wonder Woman", "Regime", Tier.Gold, imageResource = R.drawable.wonder_woman_regime, listOf("Store", "Gold Booster Pack")),
    CharacterCard("Zatanna", null, Tier.Gold, imageResource = R.drawable.zatanna, listOf("Challenge")),
    CharacterCard("Zod", null, Tier.Gold, imageResource = R.drawable.zod, listOf("Gold Booster Pack")),

    // -------------------------------------------- METAL CHARACTERS ---------------------------------------- //
    CharacterCard("Black Adam", "New 52", Tier.Metal, imageResource = R.drawable.black_adam_new_52, listOf("Phantom Zone", "Nth Metal Pack", "Nth Metal Pro Pack", "Nth Metal Ultimate Pack")),
    CharacterCard("Catwoman", "Batman Ninja", Tier.Metal, imageResource = R.drawable.catwoman_batman_ninja, listOf("Phantom Zone", "Nth Metal Pack", "Nth Metal Pro Pack", "Nth Metal Ultimate Pack")),
    CharacterCard("Nightwing", "New 52", Tier.Metal, imageResource = R.drawable.nightwing_batman_ninja, listOf("Phantom Zone", "Nth Metal Pack", "Nth Metal Pro Pack", "Nth Metal Ultimate Pack")),
    CharacterCard("Shazam", "New 52", Tier.Metal, imageResource = R.drawable.shazam_new_52, listOf("Phantom Zone", "Nth Metal Pack", "Nth Metal Pro Pack", "Nth Metal Ultimate Pack")),
    CharacterCard("The Batman Who Laughs", null, Tier.Metal, imageResource = R.drawable.the_batman_who_laughs, listOf("Phantom Zone", "Nth Metal Pack", "Nth Metal Pro Pack", "Nth Metal Ultimate Pack")),
    CharacterCard("The Merciless", null, Tier.Metal, imageResource = R.drawable.the_merciless, listOf("Phantom Zone", "Nth Metal Pack", "Nth Metal Pro Pack", "Nth Metal Ultimate Pack")),
)

fun findCharacter(name: String, variant: String?): CharacterCard {
    return allCharacters.first {
        it.name == name && it.variant == variant
    }
}


fun CharacterCard.displayName(): String {
    return if (variant == null) {
        name
    } else  {
        "$variant $name"
    }
}