package com.example.injusticearchive

enum class GearTier(val stars: Int) {
    COMMON(1),
    UNCOMMON(2),
    RARE(3),
    EPIC(4),
    LEGENDARY(5)
}

data class GearItem(
    val id: String,
    val name: String,
    val tier: GearTier,
    val signature: String? = null,
    val baseGearScore: Int,
    val maxedGearScore: Int,
    val baseStats: List<String>,
    val maxedStats: List<String>,
    val evolvesToId: String? = null,
    val imageRes: Int? = null
)

object GearRepository {

    val gear: List<GearItem> = listOf(
        // *** COMMON GEAR *** //
        GearItem(
            id = "prototype_weaponry",
            name = "Prototype Weaponry",
            tier = GearTier.COMMON,
            baseGearScore = 3,
            maxedGearScore = 10,
            baseStats = listOf("3% DAMAGE BOOST to Special 1", "[EVOLVED] 15% CRIT chance on Special 1"),
            maxedStats = listOf(),
            evolvesToId = "alien_weaponry",
            imageRes = R.drawable.prototype_weaponry,
        ),

        GearItem(
            id = "sorcerers_mask",
            name = "Sorcerer's Mask",
            tier = GearTier.COMMON,
            baseGearScore = 3,
            maxedGearScore = 10,
            baseStats = listOf("2% DAMAGE BOOST to Special 2", "[EVOLVED] 5% STUN chance on Special 2"),
            maxedStats = listOf(),
            evolvesToId = "demonic_mask",
            imageRes = R.drawable.sorcerers_mask,
        ),

        GearItem(
            id = "protection_amulet",
            name = "Protection Amulet",
            tier = GearTier.COMMON,
            baseGearScore = 3,
            maxedGearScore = 10,
            baseStats = listOf("5% MAX HEALTH increase", "[EVOLVED] 100% HEAL SELF 3% on Special 1"),
            maxedStats = listOf(),
            evolvesToId = "healing_amulet",
            imageRes = R.drawable.protection_amulet,
        ),

        GearItem(
            id = "power_symbol",
            name = "Power Symbol",
            tier = GearTier.COMMON,
            baseGearScore = 3,
            maxedGearScore = 10,
            baseStats = listOf("3% POWER GENERATION increase", "[EVOLVED] 5% STUN chance on Special 1"),
            maxedStats = listOf(),
            evolvesToId = "infernal_symbol",
            imageRes = R.drawable.power_symbol,
        ),

        GearItem(
            id = "combat_training",
            name = "Combat Training",
            tier = GearTier.COMMON,
            baseGearScore = 3,
            maxedGearScore = 10,
            baseStats = listOf(""),
            maxedStats = listOf(),
            evolvesToId = "martial_arts",
            imageRes = R.drawable.combat_training,
        ),

        GearItem(
            id = "shock_gloves",
            name = "Shock Gloves",
            tier = GearTier.COMMON,
            baseGearScore = 3,
            maxedGearScore = 10,
            baseStats = listOf(""),
            maxedStats = listOf(),
            evolvesToId = "power_gloves",
            imageRes = R.drawable.shock_gloves,
        ),

        GearItem(
            id = "forcefield_device",
            name = "Forcefield Device",
            tier = GearTier.COMMON,
            baseGearScore = 3,
            maxedGearScore = 10,
            baseStats = listOf(""),
            maxedStats = listOf(),
            evolvesToId = "shield_generator",
            imageRes = R.drawable.forcefield_device,
        ),

        GearItem(
            id = "med_kit",
            name = "Med Kit",
            tier = GearTier.COMMON,
            baseGearScore = 3,
            maxedGearScore = 10,
            baseStats = listOf("5% MAX HEALTH increase","[EVOLVED] HEAL SELF 5% on Special 2"),
            maxedStats = listOf(),
            evolvesToId = "trauma_kit",
            imageRes = R.drawable.med_kit,
        ),

        // *** UNCOMMON GEAR *** //
        GearItem(
            id = "black_ring",
            name = "Black Ring",
            tier = GearTier.UNCOMMON,
            baseGearScore = 6,
            maxedGearScore = 10,
            baseStats = listOf("5% DAMAGE BOOST to Special 1", "[EVOLVED] 10% LIFEDRAIN chance on Special 1"),
            maxedStats = listOf(),
            evolvesToId = "black_lantern_ring",
            imageRes = R.drawable.black_ring,
        ),

        GearItem(
            id = "blue_ring",
            name = "Blue Ring",
            tier = GearTier.UNCOMMON,
            baseGearScore = 1,
            maxedGearScore = 10,
            baseStats = listOf(),
            maxedStats = listOf(),
            evolvesToId = "blue_lantern_ring",
        ),
        GearItem(
            id = "cryo_pistol",
            name = "Cryo Pistol",
            tier = GearTier.UNCOMMON,
            baseGearScore = 6,
            maxedGearScore = 10,
            baseStats = listOf("5% DAMAGE BOOST to Special 1", "[EVOLVED] 10% STUN chance on Special 1"),
            maxedStats = listOf(),
            evolvesToId = "crypo_rifle",
            imageRes = R.drawable.cryo_pistol,
        ),
        GearItem(
            id = "dark_sword",
            name = "Dark Sword",
            tier = GearTier.UNCOMMON,
            baseGearScore = 6,
            maxedGearScore = 10,
            baseStats = listOf("5% DAMAGE BOOST on Special 2", "[EVOLVED] 20% CRIT chance on Special 2"),
            maxedStats = listOf(),
            evolvesToId = "demon_blade",
            imageRes = R.drawable.dark_sword,
        ),
        GearItem(
            id = "battle_staff",
            name = "Battle Staff",
            tier = GearTier.UNCOMMON,
            baseGearScore = 1,
            maxedGearScore = 10,
            baseStats = listOf(),
            maxedStats = listOf(),
            evolvesToId = "energy_lance",
        ),
        GearItem(
            id = "strange_elixir",
            name = "Strange Elixir",
            tier = GearTier.UNCOMMON,
            baseGearScore = 6,
            maxedGearScore = 10,
            baseStats = listOf("8% MAX HEALTH increase", "[EVOLVED] 100% HEAL SELF on Special 1"),
            maxedStats = listOf(),
            evolvesToId = "lazerus_formula",
            imageRes = R.drawable.strange_elixir,
        ),
        GearItem(
            id = "mark_of_the_tiger",
            name = "Mark of the Tiger",
            tier = GearTier.UNCOMMON,
            baseGearScore = 1,
            maxedGearScore = 10,
            baseStats = listOf(),
            maxedStats = listOf(),
            evolvesToId = "mark_of_lady_shiva",
        ),
        GearItem(
            id = "disruptor_gun",
            name = "Disruptor Gun",
            tier = GearTier.UNCOMMON,
            baseGearScore = 1,
            maxedGearScore = 10,
            baseStats = listOf(),
            maxedStats = listOf(),
            evolvesToId = "nullification_gun",
        ),
        GearItem(
            id = "kryptonite_shard",
            name = "Kryptonite Shard",
            tier = GearTier.UNCOMMON,
            baseGearScore = 6,
            maxedGearScore = 10,
            baseStats = listOf("5% POWER GENERATION increase", "[EVOLVED] DISABLE enemy Specials: 10% chance on Special 2"),
            maxedStats = listOf(),
            evolvesToId = "weaponized_kryptonite",
        ),

        // *** RARE GEAR *** //
        GearItem(
            id = "black_lantern_ring",
            name = "Black Lantern Ring",
            tier = GearTier.RARE,
            baseGearScore = 30,
            maxedGearScore = 50,
            baseStats = listOf(
                "13% damage boost to Special 1"
            ),
            maxedStats = listOf(
                "13% damage boost to Special 1",
                "20% lifedrain chance on Special 1"
            ),
            evolvesToId = null
        ),
        GearItem(
            id = "steel_claws",
            name = "Steel Claws",
            tier = GearTier.RARE,
            signature = "Catwoman signature gear",
            baseGearScore = 12,
            maxedGearScore = 20,
            baseStats = listOf(
                "8% damage boost to Special 2",
                "Catwoman crit boost: 30% more damage on crit attacks"
            ),
            maxedStats = listOf(
                "8% damage boost to Special 2",
                "Catwoman crit boost: 30% more damage on crit attacks",
                "35% crit chance on basic attacks"
            ),
            evolvesToId = "diamond_tipped_claws",
        ),

        GearItem(
            id = "kahndaq_garb",
            name = "Kahndaq Garb",
            tier = GearTier.RARE,
            baseGearScore = 1,
            maxedGearScore = 10,
            baseStats = listOf(""),
            maxedStats = listOf(),
            evolvesToId = "kahndaq_royal_garb",
            imageRes = R.drawable.kahndaq_garb,
        ),

        // *** EPIC GEAR *** //
        GearItem(
            id = "diamond_tipped_claws",
            name = "Diamond Tipped Claws",
            tier = GearTier.EPIC,
            signature = "Catwoman signature gear",
            baseGearScore = 40,
            maxedGearScore = 60,
            baseStats = listOf(
                "14% damage boost to Special 2",
                "Catwoman crit boost: 40% more damage on crit attacks"
            ),
            maxedStats = listOf(
                "14% damage boost to Special 2",
                "Catwoman crit boost: 40% more damage on crit attacks",
                "45% crit chance on basic attacks"
            ),
            evolvesToId = null
        ),
        GearItem(
            id = "kahndaq_royal_garb",
            name = "Kahndaq Royal Garb",
            tier = GearTier.EPIC,
            signature = "Black Adam signature gear",
            baseGearScore = 40,
            maxedGearScore = 60,
            baseStats = listOf(),
            maxedStats = listOf(),
            evolvesToId = null,
            imageRes = R.drawable.kahndaq_royal_garb
        ),
    )

    fun byTier(tier: GearTier): List<GearItem> =
        gear.filter { it.tier == tier }

    fun byId(id: String): GearItem? =
        gear.find { it.id == id }

    fun evolvesTo(item: GearItem): GearItem? =
        item.evolvesToId?.let { byId(it) }
}