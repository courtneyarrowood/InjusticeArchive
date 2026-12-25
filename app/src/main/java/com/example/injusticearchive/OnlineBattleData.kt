package com.example.injusticearchive


data class OnlineBattleRotation(val reward: String, val imageResource: Int)

val localOnlineBattleSchedule = listOf(
    OnlineBattleRotation("Gloves of Azrael", imageResource = R.drawable.gloves_of_azrael),
    OnlineBattleRotation("Blackest Night Superman", imageResource = R.drawable.superman_blackest_night),
    OnlineBattleRotation("Cloak", imageResource = R.drawable.cloak),
    OnlineBattleRotation("Blackest Night The Flash", imageResource = R.drawable.the_flash_blackest_night),
    OnlineBattleRotation("Mysterious Artifact", imageResource = R.drawable.mysterious_artifact),
    OnlineBattleRotation("Nightwing's Ninjato", imageResource = R.drawable.nightwings_ninjato),
    OnlineBattleRotation("Riddler's Cane", imageResource = R.drawable.riddlers_cane),
    OnlineBattleRotation("Suicide Squad The Joker Unhinged", imageResource = R.drawable.the_joker_unhinged_suicide_squad),
    OnlineBattleRotation("5-U-93-R Pill", imageResource = R.drawable.super_pill),
    OnlineBattleRotation("Flashpoint Aquaman", imageResource = R.drawable.aquaman_flashpoint),
    OnlineBattleRotation("Black Diamond", imageResource = R.drawable.black_diamond),
    OnlineBattleRotation("Sengoku Helmet", imageResource = R.drawable.sengoku_helmet),
    OnlineBattleRotation("Astro Force", imageResource = R.drawable.astro_force),
    OnlineBattleRotation("Time Capsule", imageResource = R.drawable.time_capsule),
    OnlineBattleRotation("Gingo Fruit", imageResource = R.drawable.gingo_fruit),
    OnlineBattleRotation("Black Power Battery", imageResource = R.drawable.black_power_battery),
    OnlineBattleRotation("War Gauntlet", imageResource = R.drawable.war_gauntlet),
    OnlineBattleRotation("Totem", imageResource = R.drawable.totem),
    OnlineBattleRotation("Scarecrow's Mask",imageResource = R.drawable.scarecrow_mask),
    OnlineBattleRotation("Arkham Origins Deadshot", imageResource = R.drawable.deadshot_arkham_origins),
    OnlineBattleRotation("Alien Artifact", imageResource = R.drawable.alien_artifact),
    OnlineBattleRotation("Cassandra Cain Batgirl", imageResource = R.drawable.batgirl_cassandra_cain),
    OnlineBattleRotation("Ancient Katana", imageResource = R.drawable.ancient_katana),
    OnlineBattleRotation("Metahuman The Flash", imageResource = R.drawable.the_flash_metahuman),
    OnlineBattleRotation("Reverse Flash", imageResource = R.drawable.reverse_flash),
    OnlineBattleRotation("Flashpoint Deathstroke", imageResource = R.drawable.deathstroke_flashpoint),
    OnlineBattleRotation("The Batmobile", imageResource = R.drawable.the_batmobile),
    OnlineBattleRotation("Blackest Night Doomsday", imageResource = R.drawable.doomsday_blackest_night),
    OnlineBattleRotation("Ares", imageResource = R.drawable.ares),
    OnlineBattleRotation("The Master's Arms", imageResource = R.drawable.the_masters_arms),
    OnlineBattleRotation("Ancient Katana", imageResource = R.drawable.ancient_katana),
    OnlineBattleRotation("Flashpoint Deathstroke", imageResource = R.drawable.deathstroke_flashpoint),
    OnlineBattleRotation("Rebirth Wally West", imageResource = R.drawable.wally_west_rebirth),

    )

val onlineBattleSchedule: List<OnlineBattleRotation>
    get() = OnlineBattleConfigStore.current.rotation