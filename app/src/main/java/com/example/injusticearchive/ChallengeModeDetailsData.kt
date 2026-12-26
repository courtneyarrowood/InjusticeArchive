package com.example.injusticearchive

import androidx.compose.ui.graphics.Color

// The three difficulties a challenge character has, easiest to hardest.
// All three use the same crimson tile color.
enum class ChallengeModeDifficulty(
    val label: String,
    val tileTop: Color,
    val tileBottom: Color,
    val tileBorder: Color,
    val tileText: Color
) {
    STANDARD("Standard", Color(0xFF5B3F99), Color(0xFF3F2A6B), Color(0xFFB388FF), Color(0xFFEADFFF)),
    EXPERT("Expert", Color(0xFF5B3F99), Color(0xFF3F2A6B), Color(0xFFB388FF), Color(0xFFEADFFF)),
    NIGHTMARE("Nightmare", Color(0xFF5B3F99), Color(0xFF3F2A6B), Color(0xFFB388FF), Color(0xFFEADFFF))
}

// The number shown beside a reward in-game (2, 3, 4, 5), the reward line, and an optional
// second line under it. The second line is either typed text (like "1 UNCOMMON GEAR") or,
// with gearFromSchedule = true, the signature gear listed for that character in
// challengeSchedule (ChallengeModeData.kt), so a gear name is only ever typed in one place.
data class ChallengeModeReward(
    val milestone: Int,
    val reward: String,
    val detail: String? = null,
    val gearFromSchedule: Boolean = false
)

data class ChallengeModeDifficultyDetails(
    // Challenge 1..5 restriction text, in order, copied exactly as the game shows it.
    val requirements: List<String>,
    // Leave empty for Nightmare -- it is filled in automatically (see below).
    val rewards: List<ChallengeModeReward> = emptyList()
)

// Placeholder text, shared so it's easy to find: replace "NAME" with the character the game
// requires, or replace the whole line when the requirement is different.
private const val BRONZE_ONLY = "Only Bronze characters are allowed on your team."
private const val SILVER_ONLY = "Only Bronze or Silver characters are allowed on your team."

// Keyed by the character's display name (what CharacterCard.displayName() returns), then by
// difficulty. Every Challenge Character is pre-filled with placeholders (Bronze Booster Pack,
// +15,000 POWER CREDITS, Silver Booster Pack, the character) -- edit them as you find the
// real info. Nightmare rewards are filled in automatically (see challengeModeDetailsFor).
val challengeModeDetails: Map<String, Map<ChallengeModeDifficulty, ChallengeModeDifficultyDetails>> = mapOf(
    "Gaslight Batman" to mapOf(
        ChallengeModeDifficulty.STANDARD to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Batgirl must be on your team.",
                SILVER_ONLY,
                "Joker must be on your team.",
                "Raven must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Gaslight Batman")
            )
        ),
        ChallengeModeDifficulty.EXPERT to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Batgirl must be on your team.",
                SILVER_ONLY,
                "Joker must be on your team.",
                "Raven must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Gaslight Batman", "1 UNCOMMON GEAR")
            )
        ),
        ChallengeModeDifficulty.NIGHTMARE to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Batgirl must be on your team.",
                SILVER_ONLY,
                "Joker must be on your team.",
                "Raven must be on your team."
            )
            // rewards left empty on purpose: auto-filled as rewards 2-4 from Standard + character + signature gear
        )
    ),
    "Red Son Green Lantern" to mapOf(
        ChallengeModeDifficulty.STANDARD to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Lex Luthor must be on your team.",
                SILVER_ONLY,
                "Joker must be on your team.",
                "Catwoman must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Red Son Green Lantern")
            )
        ),
        ChallengeModeDifficulty.EXPERT to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Lex Luthor must be on your team.",
                SILVER_ONLY,
                "Joker must be on your team.",
                "Catwoman must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Red Son Green Lantern", "1 UNCOMMON GEAR")
            )
        ),
        ChallengeModeDifficulty.NIGHTMARE to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Lex Luthor must be on your team.",
                SILVER_ONLY,
                "Joker must be on your team.",
                "Catwoman must be on your team."
            )
            // rewards left empty on purpose: auto-filled as rewards 2-4 from Standard + character + signature gear
        )
    ),
    "Injustice 2 Superman" to mapOf(
        ChallengeModeDifficulty.STANDARD to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Harley Quinn must be on your team.",
                SILVER_ONLY,
                "Solomon Grundy must be on your team.",
                "Doomsday must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Injustice 2 Superman")
            )
        ),
        ChallengeModeDifficulty.EXPERT to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Harley Quinn must be on your team.",
                SILVER_ONLY,
                "Solomon Grundy must be on your team.",
                "Doomsday must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Injustice 2 Superman", "1 UNCOMMON GEAR")
            )
        ),
        ChallengeModeDifficulty.NIGHTMARE to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Harley Quinn must be on your team.",
                SILVER_ONLY,
                "Solomon Grundy must be on your team.",
                "Doomsday must be on your team."
            )
            // rewards left empty on purpose: auto-filled as rewards 2-4 from Standard + character + signature gear
        )
    ),
    "Arkham Knight The Arkham Knight" to mapOf(
        ChallengeModeDifficulty.STANDARD to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Green Arrow must be on your team.",
                SILVER_ONLY,
                "Green Lantern must be on your team.",
                "Superman must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Arkham Knight The Arkham Knight")
            )
        ),
        ChallengeModeDifficulty.EXPERT to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Green Arrow must be on your team.",
                SILVER_ONLY,
                "Green Lantern must be on your team.",
                "Superman must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Arkham Knight The Arkham Knight", "1 UNCOMMON GEAR")
            )
        ),
        ChallengeModeDifficulty.NIGHTMARE to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Green Arrow must be on your team.",
                SILVER_ONLY,
                "Green Lantern must be on your team.",
                "Superman must be on your team."
            )
            // rewards left empty on purpose: auto-filled as rewards 2-4 from Standard + character + signature gear
        )
    ),
    "Aquaman" to mapOf(
        ChallengeModeDifficulty.STANDARD to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Green Lantern must be on your team.",
                SILVER_ONLY,
                "Cyrborg must be on your team.",
                "Green Arrow must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Aquaman")
            )
        ),
        ChallengeModeDifficulty.EXPERT to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Green Lantern must be on your team.",
                SILVER_ONLY,
                "Cyrborg must be on your team.",
                "Green Arrow must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Aquaman", "1 UNCOMMON GEAR")
            )
        ),
        ChallengeModeDifficulty.NIGHTMARE to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Green Lantern must be on your team.",
                SILVER_ONLY,
                "Cyrborg must be on your team.",
                "Green Arrow must be on your team."
            )
            // rewards left empty on purpose: auto-filled as rewards 2-4 from Standard + character + signature gear
        )
    ),
    "Blackest Night Batman" to mapOf(
        ChallengeModeDifficulty.STANDARD to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Catwoman must be on your team.",
                SILVER_ONLY,
                "Nightwing must be on your team.",
                "Joker must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Blackest Night Batman")
            )
        ),
        ChallengeModeDifficulty.EXPERT to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Catwoman must be on your team.",
                SILVER_ONLY,
                "Nightwing must be on your team.",
                "Joker must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Blackest Night Batman", "1 UNCOMMON GEAR")
            )
        ),
        ChallengeModeDifficulty.NIGHTMARE to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Catwoman must be on your team.",
                SILVER_ONLY,
                "Nightwing must be on your team.",
                "Joker must be on your team."
            )
            // rewards left empty on purpose: auto-filled as rewards 2-4 from Standard + character + signature gear
        )
    ),
    "Antimatter Sinestro" to mapOf(
        ChallengeModeDifficulty.STANDARD to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Bane must be on your team.",
                SILVER_ONLY,
                "Lobo must be on your team.",
                "Black Adam must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Antimatter Sinestro")
            )
        ),
        ChallengeModeDifficulty.EXPERT to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Bane must be on your team.",
                SILVER_ONLY,
                "Lobo must be on your team.",
                "Black Adam must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Antimatter Sinestro", "1 UNCOMMON GEAR")
            )
        ),
        ChallengeModeDifficulty.NIGHTMARE to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Bane must be on your team.",
                SILVER_ONLY,
                "Lobo must be on your team.",
                "Black Adam must be on your team."
            )
            // rewards left empty on purpose: auto-filled as rewards 2-4 from Standard + character + signature gear
        )
    ),
    "Dawn of Justice Wonder Woman" to mapOf(
        ChallengeModeDifficulty.STANDARD to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Aquaman must be on your team.",
                SILVER_ONLY,
                "Cyborg must be on your team.",
                "Superman must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Dawn of Justice Wonder Woman")
            )
        ),
        ChallengeModeDifficulty.EXPERT to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Aquaman must be on your team.",
                SILVER_ONLY,
                "Cyborg must be on your team.",
                "Superman must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Dawn of Justice Wonder Woman", "1 UNCOMMON GEAR")
            )
        ),
        ChallengeModeDifficulty.NIGHTMARE to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Aquaman must be on your team.",
                SILVER_ONLY,
                "Cyborg must be on your team.",
                "Superman must be on your team."
            )
            // rewards left empty on purpose: auto-filled as rewards 2-4 from Standard + character + signature gear
        )
    ),
    "Mortal Kombat X Scorpion" to mapOf(
        ChallengeModeDifficulty.STANDARD to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Cyborg must be on your team.",
                SILVER_ONLY,
                "Solomon Grundy must be on your team.",
                "Catwoman must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Mortal Kombat X Scorpion")
            )
        ),
        ChallengeModeDifficulty.EXPERT to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Cyborg must be on your team.",
                SILVER_ONLY,
                "Solomon Grundy must be on your team.",
                "Catwoman must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Mortal Kombat X Scorpion", "1 UNCOMMON GEAR")
            )
        ),
        ChallengeModeDifficulty.NIGHTMARE to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Cyborg must be on your team.",
                SILVER_ONLY,
                "Solomon Grundy must be on your team.",
                "Catwoman must be on your team."
            )
            // rewards left empty on purpose: auto-filled as rewards 2-4 from Standard + character + signature gear
        )
    ),
    "Arkham Knight Batgirl" to mapOf(
        ChallengeModeDifficulty.STANDARD to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Nightwing must be on your team.",
                SILVER_ONLY,
                "Green Lantern must be on your team.",
                "Black Adam must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Arkham Knight Batgirl")
            )
        ),
        ChallengeModeDifficulty.EXPERT to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Nightwing must be on your team.",
                SILVER_ONLY,
                "Green Lantern must be on your team.",
                "Black Adam must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Arkham Knight Batgirl", "1 UNCOMMON GEAR")
            )
        ),
        ChallengeModeDifficulty.NIGHTMARE to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Nightwing must be on your team.",
                SILVER_ONLY,
                "Green Lantern must be on your team.",
                "Black Adam must be on your team."
            )
            // rewards left empty on purpose: auto-filled as rewards 2-4 from Standard + character + signature gear
        )
    ),
    "Zatanna" to mapOf(
        ChallengeModeDifficulty.STANDARD to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Harley Quinn must be on your team.",
                SILVER_ONLY,
                "Bane must be on your team.",
                "Black Adam must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Zatanna")
            )
        ),
        ChallengeModeDifficulty.EXPERT to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Harley Quinn must be on your team.",
                SILVER_ONLY,
                "Bane must be on your team.",
                "Black Adam must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Zatanna", "1 UNCOMMON GEAR")
            )
        ),
        ChallengeModeDifficulty.NIGHTMARE to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Harley Quinn must be on your team.",
                SILVER_ONLY,
                "Bane must be on your team.",
                "Black Adam must be on your team."
            )
            // rewards left empty on purpose: auto-filled as rewards 2-4 from Standard + character + signature gear
        )
    ),
    "New 52 Superman" to mapOf(
        ChallengeModeDifficulty.STANDARD to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Flash must be on your team.",
                SILVER_ONLY,
                "Green Lantern must be on your team.",
                "Wonder Woman must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "New 52 Superman")
            )
        ),
        ChallengeModeDifficulty.EXPERT to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Flash must be on your team.",
                SILVER_ONLY,
                "Green Lantern must be on your team.",
                "Wonder Woman must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "New 52 Superman", "1 UNCOMMON GEAR")
            )
        ),
        ChallengeModeDifficulty.NIGHTMARE to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Flash must be on your team.",
                SILVER_ONLY,
                "Green Lantern must be on your team.",
                "Wonder Woman must be on your team."
            )
            // rewards left empty on purpose: auto-filled as rewards 2-4 from Standard + character + signature gear
        )
    ),
    "Darkseid" to mapOf(
        ChallengeModeDifficulty.STANDARD to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Cyborg must be on your team.",
                SILVER_ONLY,
                "Catwoman must be on your team.",
                "Black Adam must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Darkseid")
            )
        ),
        ChallengeModeDifficulty.EXPERT to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Cyborg must be on your team.",
                SILVER_ONLY,
                "Catwoman must be on your team.",
                "Black Adam must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Darkseid", "1 UNCOMMON GEAR")
            )
        ),
        ChallengeModeDifficulty.NIGHTMARE to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Cyborg must be on your team.",
                SILVER_ONLY,
                "Catwoman must be on your team.",
                "Black Adam must be on your team."
            )
            // rewards left empty on purpose: auto-filled as rewards 2-4 from Standard + character + signature gear
        )
    ),
    "Earth 2 Hawkgirl" to mapOf(
        ChallengeModeDifficulty.STANDARD to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Flash must be on your team.",
                SILVER_ONLY,
                "Solomon Grundy must be on your team.",
                "Green Lantern must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Earth 2 Hawkgirl")
            )
        ),
        ChallengeModeDifficulty.EXPERT to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Flash must be on your team.",
                SILVER_ONLY,
                "Solomon Grundy must be on your team.",
                "Green Lantern must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Earth 2 Hawkgirl", "1 UNCOMMON GEAR")
            )
        ),
        ChallengeModeDifficulty.NIGHTMARE to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Flash must be on your team.",
                SILVER_ONLY,
                "Solomon Grundy must be on your team.",
                "Green Lantern must be on your team."
            )
            // rewards left empty on purpose: auto-filled as rewards 2-4 from Standard + character + signature gear
        )
    ),
    "Yellow Lantern Hal Jordan" to mapOf(
        ChallengeModeDifficulty.STANDARD to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Nightwing must be on your team.",
                SILVER_ONLY,
                "Green Lantern must be on your team.",
                "Black Adam must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Yellow Lantern Hal Jordan")
            )
        ),
        ChallengeModeDifficulty.EXPERT to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Nightwing must be on your team.",
                SILVER_ONLY,
                "Green Lantern must be on your team.",
                "Black Adam must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Yellow Lantern Hal Jordan", "1 UNCOMMON GEAR")
            )
        ),
        ChallengeModeDifficulty.NIGHTMARE to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Nightwing must be on your team.",
                SILVER_ONLY,
                "Green Lantern must be on your team.",
                "Black Adam must be on your team."
            )
            // rewards left empty on purpose: auto-filled as rewards 2-4 from Standard + character + signature gear
        )
    ),
    "Martian Manhunter" to mapOf(
        ChallengeModeDifficulty.STANDARD to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Lex Luthor must be on your team.",
                SILVER_ONLY,
                "Sinestro must be on your team.",
                "Bane must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Martian Manhunter")
            )
        ),
        ChallengeModeDifficulty.EXPERT to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Lex Luthor must be on your team.",
                SILVER_ONLY,
                "Sinestro must be on your team.",
                "Bane must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Martian Manhunter", "1 UNCOMMON GEAR")
            )
        ),
        ChallengeModeDifficulty.NIGHTMARE to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Lex Luthor must be on your team.",
                SILVER_ONLY,
                "Sinestro must be on your team.",
                "Bane must be on your team."
            )
            // rewards left empty on purpose: auto-filled as rewards 2-4 from Standard + character + signature gear
        )
    ),
    "Batgirl" to mapOf(
        ChallengeModeDifficulty.STANDARD to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Nightwing must be on your team.",
                SILVER_ONLY,
                "Joker must be on your team.",
                "Deathstroke must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Batgirl")
            )
        ),
        ChallengeModeDifficulty.EXPERT to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Nightwing must be on your team.",
                SILVER_ONLY,
                "Joker must be on your team.",
                "Deathstroke must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Batgirl", "1 UNCOMMON GEAR")
            )
        ),
        ChallengeModeDifficulty.NIGHTMARE to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Nightwing must be on your team.",
                SILVER_ONLY,
                "Joker must be on your team.",
                "Deathstroke must be on your team."
            )
            // rewards left empty on purpose: auto-filled as rewards 2-4 from Standard + character + signature gear
        )
    ),
    "Godfall Superman" to mapOf(
        ChallengeModeDifficulty.STANDARD to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Lex Luthor must be on your team.",
                SILVER_ONLY,
                "Batman must be on your team.",
                "Doomsday must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Godfall Superman")
            )
        ),
        ChallengeModeDifficulty.EXPERT to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Lex Luthor must be on your team.",
                SILVER_ONLY,
                "Batman must be on your team.",
                "Doomsday must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Godfall Superman", "1 UNCOMMON GEAR")
            )
        ),
        ChallengeModeDifficulty.NIGHTMARE to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Lex Luthor must be on your team.",
                SILVER_ONLY,
                "Batman must be on your team.",
                "Doomsday must be on your team."
            )
            // rewards left empty on purpose: auto-filled as rewards 2-4 from Standard + character + signature gear
        )
    ),
    "Mortal Kombat Scorpion" to mapOf(
        ChallengeModeDifficulty.STANDARD to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Harley Quinn must be on your team.",
                SILVER_ONLY,
                "Sinestro must be on your team.",
                "Joker must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Mortal Kombat Scorpion")
            )
        ),
        ChallengeModeDifficulty.EXPERT to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "NAME must be on your team.",
                SILVER_ONLY,
                "NAME must be on your team.",
                "NAME must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Mortal Kombat Scorpion", "1 UNCOMMON GEAR")
            )
        ),
        ChallengeModeDifficulty.NIGHTMARE to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "NAME must be on your team.",
                SILVER_ONLY,
                "NAME must be on your team.",
                "NAME must be on your team."
            )
            // rewards left empty on purpose: auto-filled as rewards 2-4 from Standard + character + signature gear
        )
    ),
    "Regime Hawkgirl" to mapOf(
        ChallengeModeDifficulty.STANDARD to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Catwoman must be on your team.",
                SILVER_ONLY,
                "Lex Luthor must be on your team.",
                "Doomsday must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Regime Hawkgirl")
            )
        ),
        ChallengeModeDifficulty.EXPERT to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Catwoman must be on your team.",
                SILVER_ONLY,
                "Lex Luthor must be on your team.",
                "Doomsday must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Regime Hawkgirl", "1 UNCOMMON GEAR")
            )
        ),
        ChallengeModeDifficulty.NIGHTMARE to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Catwoman must be on your team.",
                SILVER_ONLY,
                "Lex Luthor must be on your team.",
                "Doomsday must be on your team."
            )
            // rewards left empty on purpose: auto-filled as rewards 2-4 from Standard + character + signature gear
        )
    ),
    "Injustice 2 Aquaman" to mapOf(
        ChallengeModeDifficulty.STANDARD to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "One Red Son character must be on your team.",
                SILVER_ONLY,
                "One Arkham character must be on your team.",
                "Batman must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Injustice 2 Aquaman")
            )
        ),
        ChallengeModeDifficulty.EXPERT to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "One Red Son character must be on your team.",
                SILVER_ONLY,
                "One Arkham character must be on your team.",
                "Batman must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Injustice 2 Aquaman", "1 UNCOMMON GEAR")
            )
        ),
        ChallengeModeDifficulty.NIGHTMARE to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "One Red Son character must be on your team.",
                SILVER_ONLY,
                "One Arkham character must be on your team.",
                "Batman must be on your team."
            )
            // rewards left empty on purpose: auto-filled as rewards 2-4 from Standard + character + signature gear
        )
    ),
    "Luchador Bane" to mapOf(
        ChallengeModeDifficulty.STANDARD to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Wonder Woman must be on your team.",
                SILVER_ONLY,
                "Nightwing must be on your team.",
                "Flash must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Luchador Bane")
            )
        ),
        ChallengeModeDifficulty.EXPERT to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Wonder Woman must be on your team.",
                SILVER_ONLY,
                "Nightwing must be on your team.",
                "Flash must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Luchador Bane", "1 UNCOMMON GEAR")
            )
        ),
        ChallengeModeDifficulty.NIGHTMARE to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Wonder Woman must be on your team.",
                SILVER_ONLY,
                "Nightwing must be on your team.",
                "Flash must be on your team."
            )
            // rewards left empty on purpose: auto-filled as rewards 2-4 from Standard + character + signature gear
        )
    ),
    "Batman Ninja Lord Joker" to mapOf(
        ChallengeModeDifficulty.STANDARD to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Harley Quinn must be on your team.",
                SILVER_ONLY,
                "Deathstroke must be on your team.",
                "Joker must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Batman Ninja Lord Joker")
            )
        ),
        ChallengeModeDifficulty.EXPERT to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Harley Quinn must be on your team.",
                SILVER_ONLY,
                "Deathstroke must be on your team.",
                "Joker must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Batman Ninja Lord Joker", "1 UNCOMMON GEAR")
            )
        ),
        ChallengeModeDifficulty.NIGHTMARE to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Harley Quinn must be on your team.",
                SILVER_ONLY,
                "Deathstroke must be on your team.",
                "Joker must be on your team."
            )
            // rewards left empty on purpose: auto-filled as rewards 2-4 from Standard + character + signature gear
        )
    ),
    "Red Lantern Hal Jordan" to mapOf(
        ChallengeModeDifficulty.STANDARD to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Bane must be on your team.",
                SILVER_ONLY,
                "Joker must be on your team.",
                "Catwoman must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Red Lantern Hal Jordan")
            )
        ),
        ChallengeModeDifficulty.EXPERT to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Bane must be on your team.",
                SILVER_ONLY,
                "Joker must be on your team.",
                "Catwoman must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Red Lantern Hal Jordan", "1 UNCOMMON GEAR")
            )
        ),
        ChallengeModeDifficulty.NIGHTMARE to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Bane must be on your team.",
                SILVER_ONLY,
                "Joker must be on your team.",
                "Catwoman must be on your team."
            )
            // rewards left empty on purpose: auto-filled as rewards 2-4 from Standard + character + signature gear
        )
    ),
    "Bounty Hunter Lobo" to mapOf(
        ChallengeModeDifficulty.STANDARD to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Flash must be on your team.",
                SILVER_ONLY,
                "Green Arrow must be on your team.",
                "Green Lantern must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Bounty Hunter Lobo")
            )
        ),
        ChallengeModeDifficulty.EXPERT to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Flash must be on your team.",
                SILVER_ONLY,
                "Green Arrow must be on your team.",
                "Green Lantern must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Bounty Hunter Lobo", "1 UNCOMMON GEAR")
            )
        ),
        ChallengeModeDifficulty.NIGHTMARE to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Flash must be on your team.",
                SILVER_ONLY,
                "Green Arrow must be on your team.",
                "Green Lantern must be on your team."
            )
            // rewards left empty on purpose: auto-filled as rewards 2-4 from Standard + character + signature gear
        )
    ),
    "Arkham Killer Croc" to mapOf(
        ChallengeModeDifficulty.STANDARD to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Harley Quinn must be on your team.",
                SILVER_ONLY,
                "Flash must be on your team.",
                "Sinestro must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Arkham Killer Croc")
            )
        ),
        ChallengeModeDifficulty.EXPERT to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Harley Quinn must be on your team.",
                SILVER_ONLY,
                "Flash must be on your team.",
                "Sinestro must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Arkham Killer Croc", "1 UNCOMMON GEAR")
            )
        ),
        ChallengeModeDifficulty.NIGHTMARE to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Harley Quinn must be on your team.",
                SILVER_ONLY,
                "Flash must be on your team.",
                "Sinestro must be on your team."
            )
            // rewards left empty on purpose: auto-filled as rewards 2-4 from Standard + character + signature gear
        )
    ),
    "Killer Frost" to mapOf(
        ChallengeModeDifficulty.STANDARD to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Joker must be on your team.",
                SILVER_ONLY,
                "Nightwing must be on your team.",
                "Superman must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Killer Frost")
            )
        ),
        ChallengeModeDifficulty.EXPERT to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Joker must be on your team.",
                SILVER_ONLY,
                "Nightwing must be on your team.",
                "Superman must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Killer Frost", "1 UNCOMMON GEAR")
            )
        ),
        ChallengeModeDifficulty.NIGHTMARE to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Joker must be on your team.",
                SILVER_ONLY,
                "Nightwing must be on your team.",
                "Superman must be on your team."
            )
            // rewards left empty on purpose: auto-filled as rewards 2-4 from Standard + character + signature gear
        )
    ),
    "Kahndaq Black Adam" to mapOf(
        ChallengeModeDifficulty.STANDARD to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Sinestro must be on your team.",
                SILVER_ONLY,
                "Green Arrow must be on your team.",
                "Catwoman must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Kahndaq Black Adam")
            )
        ),
        ChallengeModeDifficulty.EXPERT to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Sinestro must be on your team.",
                SILVER_ONLY,
                "Green Arrow must be on your team.",
                "Catwoman must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Kahndaq Black Adam", "1 UNCOMMON GEAR")
            )
        ),
        ChallengeModeDifficulty.NIGHTMARE to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Sinestro must be on your team.",
                SILVER_ONLY,
                "Green Arrow must be on your team.",
                "Catwoman must be on your team."
            )
            // rewards left empty on purpose: auto-filled as rewards 2-4 from Standard + character + signature gear
        )
    ),
    "Suicide Squad Deadshot" to mapOf(
        ChallengeModeDifficulty.STANDARD to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                SILVER_ONLY,
                "No Requirements.",
                "No Requirements.",
                "No Requirements."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Silver Booster Pack"),
                ChallengeModeReward(3, "Gear Locker"),
                ChallengeModeReward(4, "Gold Booster Pack"),
                ChallengeModeReward(5, "Suicide Squad Deadshot")
            )
        ),
        ChallengeModeDifficulty.EXPERT to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Deathstroke must be on your team.",
                SILVER_ONLY,
                "Lobo must be on your team.",
                "Superman must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Silver Booster Pack"),
                ChallengeModeReward(3, "Gear Locker"),
                ChallengeModeReward(4, "Gold Booster Pack"),
                ChallengeModeReward(5, "Suicide Squad Deadshot", "1 UNCOMMON GEAR")
            )
        ),
        ChallengeModeDifficulty.NIGHTMARE to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Deathstroke must be on your team.",
                SILVER_ONLY,
                "Lobo must be on your team.",
                "Superman must be on your team."
            )
            // rewards left empty on purpose: auto-filled as rewards 2-4 from Standard + character + signature gear
        )
    ),
    "Rebirth Jessica Cruz" to mapOf(
        ChallengeModeDifficulty.STANDARD to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Flash must be on your team.",
                SILVER_ONLY,
                "Sinestro must be on your team.",
                "Superman must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Rebirth Jessica Cruz")
            )
        ),
        ChallengeModeDifficulty.EXPERT to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Flash must be on your team.",
                SILVER_ONLY,
                "Sinestro must be on your team.",
                "Superman must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Rebirth Jessica Cruz", "1 UNCOMMON GEAR")
            )
        ),
        ChallengeModeDifficulty.NIGHTMARE to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Flash must be on your team.",
                SILVER_ONLY,
                "Sinestro must be on your team.",
                "Superman must be on your team."
            )
            // rewards left empty on purpose: auto-filled as rewards 2-4 from Standard + character + signature gear
        )
    ),
    "Suicide Squad Harley Quinn" to mapOf(
        ChallengeModeDifficulty.STANDARD to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Black Adam must be on your team.",
                SILVER_ONLY,
                "Flash must be on your team.",
                "Raven must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Silver Booster Pack"),
                ChallengeModeReward(3, "Gear Locker"),
                ChallengeModeReward(4, "Gold Booster Pack"),
                ChallengeModeReward(5, "Suicide Squad Harley Quinn")
            )
        ),
        ChallengeModeDifficulty.EXPERT to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Black Adam must be on your team.",
                SILVER_ONLY,
                "Flash must be on your team.",
                "Raven must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Silver Booster Pack"),
                ChallengeModeReward(3, "Gear Locker"),
                ChallengeModeReward(4, "Gold Booster Pack"),
                ChallengeModeReward(5, "Suicide Squad Harley Quinn", "1 UNCOMMON GEAR")
            )
        ),
        ChallengeModeDifficulty.NIGHTMARE to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Black Adam must be on your team.",
                SILVER_ONLY,
                "Flash must be on your team.",
                "Raven must be on your team."
            )
            // rewards left empty on purpose: auto-filled as rewards 2-4 from Standard + character + signature gear
        )
    ),
    "Dawn of Justice Superman" to mapOf(
        ChallengeModeDifficulty.STANDARD to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Zod must be on your team.",
                SILVER_ONLY,
                "Lex Luthor must be on your team.",
                "Doomsday must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Dawn of Justice Superman")
            )
        ),
        ChallengeModeDifficulty.EXPERT to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Zod must be on your team.",
                SILVER_ONLY,
                "Lex Luthor must be on your team.",
                "Doomsday must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Dawn of Justice Superman", "1 UNCOMMON GEAR")
            )
        ),
        ChallengeModeDifficulty.NIGHTMARE to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Zod must be on your team.",
                SILVER_ONLY,
                "Lex Luthor must be on your team.",
                "Doomsday must be on your team."
            )
            // rewards left empty on purpose: auto-filled as rewards 2-4 from Standard + character + signature gear
        )
    ),
    "Animated Batman Beyond" to mapOf(
        ChallengeModeDifficulty.STANDARD to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Harley Quinn must be on your team.",
                SILVER_ONLY,
                "Bane must be on your team.",
                "Joker must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Animated Batman Beyond")
            )
        ),
        ChallengeModeDifficulty.EXPERT to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Harley Quinn must be on your team.",
                SILVER_ONLY,
                "Bane must be on your team.",
                "Joker must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Animated Batman Beyond", "1 UNCOMMON GEAR")
            )
        ),
        ChallengeModeDifficulty.NIGHTMARE to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Harley Quinn must be on your team.",
                SILVER_ONLY,
                "Bane must be on your team.",
                "Joker must be on your team."
            )
            // rewards left empty on purpose: auto-filled as rewards 2-4 from Standard + character + signature gear
        )
    ),
    "Raven" to mapOf(
        ChallengeModeDifficulty.STANDARD to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Wonder Woman must be on your team.",
                SILVER_ONLY,
                "Nightwing must be on your team.",
                "Flash must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Raven")
            )
        ),
        ChallengeModeDifficulty.EXPERT to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Wonder Woman must be on your team.",
                SILVER_ONLY,
                "Nightwing must be on your team.",
                "Flash must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Raven", "1 UNCOMMON GEAR")
            )
        ),
        ChallengeModeDifficulty.NIGHTMARE to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Wonder Woman must be on your team.",
                SILVER_ONLY,
                "Nightwing must be on your team.",
                "Flash must be on your team."
            )
            // rewards left empty on purpose: auto-filled as rewards 2-4 from Standard + character + signature gear
        )
    ),
    "Earth 2 Solomon Grundy" to mapOf(
        ChallengeModeDifficulty.STANDARD to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Wonder Woman must be on your team.",
                SILVER_ONLY,
                "Cyborg must be on your team.",
                "Sinestro must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Earth 2 Solomon Grundy")
            )
        ),
        ChallengeModeDifficulty.EXPERT to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Wonder Woman must be on your team.",
                SILVER_ONLY,
                "Cyborg must be on your team.",
                "Sinestro must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Earth 2 Solomon Grundy", "1 UNCOMMON GEAR")
            )
        ),
        ChallengeModeDifficulty.NIGHTMARE to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Wonder Woman must be on your team.",
                SILVER_ONLY,
                "Cyborg must be on your team.",
                "Sinestro must be on your team."
            )
            // rewards left empty on purpose: auto-filled as rewards 2-4 from Standard + character + signature gear
        )
    ),
    "Static" to mapOf(
        ChallengeModeDifficulty.STANDARD to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Flash must be on your team.",
                SILVER_ONLY,
                "Green Arrow must be on your team.",
                "Green Lantern must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Static")
            )
        ),
        ChallengeModeDifficulty.EXPERT to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Flash must be on your team.",
                SILVER_ONLY,
                "Green Arrow must be on your team.",
                "Green Lantern must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Static", "1 UNCOMMON GEAR")
            )
        ),
        ChallengeModeDifficulty.NIGHTMARE to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Flash must be on your team.",
                SILVER_ONLY,
                "Green Arrow must be on your team.",
                "Green Lantern must be on your team."
            )
            // rewards left empty on purpose: auto-filled as rewards 2-4 from Standard + character + signature gear
        )
    ),
    "Flashpoint Batman" to mapOf(
        ChallengeModeDifficulty.STANDARD to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Catwoman must be on your team.",
                SILVER_ONLY,
                "Nightwing must be on your team.",
                "Joker must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Flashpoint Batman")
            )
        ),
        ChallengeModeDifficulty.EXPERT to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Catwoman must be on your team.",
                SILVER_ONLY,
                "Nightwing must be on your team.",
                "Joker must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Flashpoint Batman", "1 UNCOMMON GEAR")
            )
        ),
        ChallengeModeDifficulty.NIGHTMARE to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Catwoman must be on your team.",
                SILVER_ONLY,
                "Nightwing must be on your team.",
                "Joker must be on your team."
            )
            // rewards left empty on purpose: auto-filled as rewards 2-4 from Standard + character + signature gear
        )
    ),
    "John Stewart Green Lantern" to mapOf(
        ChallengeModeDifficulty.STANDARD to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                SILVER_ONLY,
                "Nightwing must be on your team.",
                "Regime Characters must be on your team.",
                "Doomsday must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "John Stewart Green Lantern")
            )
        ),
        ChallengeModeDifficulty.EXPERT to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                SILVER_ONLY,
                "Nightwing must be on your team.",
                "Regime Characters must be on your team.",
                "Doomsday must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "John Stewart Green Lantern", "1 UNCOMMON GEAR")
            )
        ),
        ChallengeModeDifficulty.NIGHTMARE to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                SILVER_ONLY,
                "Nightwing must be on your team.",
                "Regime Characters must be on your team.",
                "Doomsday must be on your team."
            )
            // rewards left empty on purpose: auto-filled as rewards 2-4 from Standard + character + signature gear
        )
    ),
    "Earth 2 The Flash" to mapOf(
        ChallengeModeDifficulty.STANDARD to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Cyborg must be on your team.",
                SILVER_ONLY,
                "Flash must be on your team.",
                "Hawkgirl must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Earth 2 The Flash")
            )
        ),
        ChallengeModeDifficulty.EXPERT to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Cyborg must be on your team.",
                SILVER_ONLY,
                "Flash must be on your team.",
                "Hawkgirl must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Earth 2 The Flash", "1 UNCOMMON GEAR")
            )
        ),
        ChallengeModeDifficulty.NIGHTMARE to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Cyborg must be on your team.",
                SILVER_ONLY,
                "Flash must be on your team.",
                "Hawkgirl must be on your team."
            )
            // rewards left empty on purpose: auto-filled as rewards 2-4 from Standard + character + signature gear
        )
    ),
    "Apokolips Darkseid" to mapOf(
        ChallengeModeDifficulty.STANDARD to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Bane must be on your team.",
                SILVER_ONLY,
                "Nightwing must be on your team.",
                "Wonder Woman must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Apokolips Darkseid")
            )
        ),
        ChallengeModeDifficulty.EXPERT to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Bane must be on your team.",
                SILVER_ONLY,
                "Nightwing must be on your team.",
                "Wonder Woman must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Apokolips Darkseid", "1 UNCOMMON GEAR")
            )
        ),
        ChallengeModeDifficulty.NIGHTMARE to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Bane must be on your team.",
                SILVER_ONLY,
                "Nightwing must be on your team.",
                "Wonder Woman must be on your team."
            )
            // rewards left empty on purpose: auto-filled as rewards 2-4 from Standard + character + signature gear
        )
    ),
    "Arkham Knight Catwoman" to mapOf(
        ChallengeModeDifficulty.STANDARD to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Green Lantern must be on your team.",
                SILVER_ONLY,
                "Nightwing must be on your team.",
                "Joker must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Arkham Knight Catwoman")
            )
        ),
        ChallengeModeDifficulty.EXPERT to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Green Lantern must be on your team.",
                SILVER_ONLY,
                "Nightwing must be on your team.",
                "Joker must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Arkham Knight Catwoman", "1 UNCOMMON GEAR")
            )
        ),
        ChallengeModeDifficulty.NIGHTMARE to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Green Lantern must be on your team.",
                SILVER_ONLY,
                "Nightwing must be on your team.",
                "Joker must be on your team."
            )
            // rewards left empty on purpose: auto-filled as rewards 2-4 from Standard + character + signature gear
        )
    ),
    "Blackest Night Martian Manhunter" to mapOf(
        ChallengeModeDifficulty.STANDARD to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                SILVER_ONLY,
                "Cyborg must be on your team.",
                "Sinestro must be on your team.",
                "Lex Luthor must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Blackest Night Martian Manhunter")
            )
        ),
        ChallengeModeDifficulty.EXPERT to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                SILVER_ONLY,
                "Cyborg must be on your team.",
                "Sinestro must be on your team.",
                "Lex Luthor must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Blackest Night Martian Manhunter", "1 UNCOMMON GEAR")
            )
        ),
        ChallengeModeDifficulty.NIGHTMARE to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                SILVER_ONLY,
                "Cyborg must be on your team.",
                "Sinestro must be on your team.",
                "Lex Luthor must be on your team."
            )
            // rewards left empty on purpose: auto-filled as rewards 2-4 from Standard + character + signature gear
        )
    ),
    "Arkham Origins The Joker" to mapOf(
        ChallengeModeDifficulty.STANDARD to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Cyborg must be on your team.",
                SILVER_ONLY,
                "Bane must be on your team.",
                "Wonder Woman must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Arkham Origins The Joker")
            )
        ),
        ChallengeModeDifficulty.EXPERT to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Cyborg must be on your team.",
                SILVER_ONLY,
                "Bane must be on your team.",
                "Wonder Woman must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Arkham Origins The Joker", "1 UNCOMMON GEAR")
            )
        ),
        ChallengeModeDifficulty.NIGHTMARE to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Cyborg must be on your team.",
                SILVER_ONLY,
                "Bane must be on your team.",
                "Wonder Woman must be on your team."
            )
            // rewards left empty on purpose: auto-filled as rewards 2-4 from Standard + character + signature gear
        )
    ),
    "Rebirth Green Arrow" to mapOf(
        ChallengeModeDifficulty.STANDARD to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Cyborg must be on your team.",
                SILVER_ONLY,
                "Nightwing must be on your team.",
                "Killer Frost must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Rebirth Green Arrow")
            )
        ),
        ChallengeModeDifficulty.EXPERT to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Cyborg must be on your team.",
                SILVER_ONLY,
                "Nightwing must be on your team.",
                "Killer Frost must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Rebirth Green Arrow", "1 UNCOMMON GEAR")
            )
        ),
        ChallengeModeDifficulty.NIGHTMARE to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Cyborg must be on your team.",
                SILVER_ONLY,
                "Nightwing must be on your team.",
                "Killer Frost must be on your team."
            )
            // rewards left empty on purpose: auto-filled as rewards 2-4 from Standard + character + signature gear
        )
    ),
    "Teen Titans Raven" to mapOf(
        ChallengeModeDifficulty.STANDARD to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Killer Frost must be on your team.",
                SILVER_ONLY,
                "Scorpion must be on your team.",
                "Hawkgirl must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Teen Titans Raven")
            )
        ),
        ChallengeModeDifficulty.EXPERT to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Killer Frost must be on your team.",
                SILVER_ONLY,
                "Scorpion must be on your team.",
                "Hawkgirl must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Teen Titans Raven", "1 UNCOMMON GEAR")
            )
        ),
        ChallengeModeDifficulty.NIGHTMARE to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Killer Frost must be on your team.",
                SILVER_ONLY,
                "Scorpion must be on your team.",
                "Hawkgirl must be on your team."
            )
            // rewards left empty on purpose: auto-filled as rewards 2-4 from Standard + character + signature gear
        )
    ),
    "New 52 Wonder Woman" to mapOf(
        ChallengeModeDifficulty.STANDARD to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Deathstroke must be on your team.",
                SILVER_ONLY,
                "Doomsday must be on your team.",
                "Lobo must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "New 52 Wonder Woman")
            )
        ),
        ChallengeModeDifficulty.EXPERT to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Deathstroke must be on your team.",
                SILVER_ONLY,
                "Doomsday must be on your team.",
                "Lobo must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "New 52 Wonder Woman", "1 UNCOMMON GEAR")
            )
        ),
        ChallengeModeDifficulty.NIGHTMARE to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Deathstroke must be on your team.",
                SILVER_ONLY,
                "Doomsday must be on your team.",
                "Lobo must be on your team."
            )
            // rewards left empty on purpose: auto-filled as rewards 2-4 from Standard + character + signature gear
        )
    ),
    "Suicide Squad The Joker" to mapOf(
        ChallengeModeDifficulty.STANDARD to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Wonder Woman must be on your team.",
                SILVER_ONLY,
                "Batgirl must be on your team.",
                "Batman must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Silver Booster Pack"),
                ChallengeModeReward(3, "Gear Locker"),
                ChallengeModeReward(4, "Gold Booster Pack"),
                ChallengeModeReward(5, "Suicide Squad The Joker")
            )
        ),
        ChallengeModeDifficulty.EXPERT to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Wonder Woman must be on your team.",
                SILVER_ONLY,
                "Batgirl must be on your team.",
                "Batman must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Suicide Squad The Joker", "1 UNCOMMON GEAR")
            )
        ),
        ChallengeModeDifficulty.NIGHTMARE to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Wonder Woman must be on your team.",
                SILVER_ONLY,
                "Batgirl must be on your team.",
                "Batman must be on your team."
            )
            // rewards left empty on purpose: auto-filled as rewards 2-4 from Standard + character + signature gear
        )
    ),
    "Ame-Comi Catwoman" to mapOf(
        ChallengeModeDifficulty.STANDARD to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Bane must be on your team.",
                SILVER_ONLY,
                "Joker must be on your team.",
                "Killer Frost must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Ame-Comi Catwoman")
            )
        ),
        ChallengeModeDifficulty.EXPERT to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Bane must be on your team.",
                SILVER_ONLY,
                "Joker must be on your team.",
                "Killer Frost must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Ame-Comi Catwoman", "1 UNCOMMON GEAR")
            )
        ),
        ChallengeModeDifficulty.NIGHTMARE to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Bane must be on your team.",
                SILVER_ONLY,
                "Joker must be on your team.",
                "Killer Frost must be on your team."
            )
            // rewards left empty on purpose: auto-filled as rewards 2-4 from Standard + character + signature gear
        )
    ),
    "Arkham Knight Harley Quinn" to mapOf(
        ChallengeModeDifficulty.STANDARD to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Sinestro must be on your team.",
                SILVER_ONLY,
                "Black Adam must be on your team.",
                "Batman must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Arkham Knight Harley Quinn")
            )
        ),
        ChallengeModeDifficulty.EXPERT to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Sinestro must be on your team.",
                SILVER_ONLY,
                "Black Adam must be on your team.",
                "Batman must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Arkham Knight Harley Quinn", "1 UNCOMMON GEAR")
            )
        ),
        ChallengeModeDifficulty.NIGHTMARE to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Sinestro must be on your team.",
                SILVER_ONLY,
                "Black Adam must be on your team.",
                "Batman must be on your team."
            )
            // rewards left empty on purpose: auto-filled as rewards 2-4 from Standard + character + signature gear
        )
    ),
    "Arkham Origins Bane" to mapOf(
        ChallengeModeDifficulty.STANDARD to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Deathstroke must be on your team.",
                SILVER_ONLY,
                "Black Adam must be on your team.",
                "Sinestro must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Arkham Origins Bane")
            )
        ),
        ChallengeModeDifficulty.EXPERT to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Deathstroke must be on your team.",
                SILVER_ONLY,
                "Black Adam must be on your team.",
                "Sinestro must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Arkham Origins Bane", "1 UNCOMMON GEAR")
            )
        ),
        ChallengeModeDifficulty.NIGHTMARE to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Deathstroke must be on your team.",
                SILVER_ONLY,
                "Black Adam must be on your team.",
                "Sinestro must be on your team."
            )
            // rewards left empty on purpose: auto-filled as rewards 2-4 from Standard + character + signature gear
        )
    ),
    "Batman Ninja Batman" to mapOf(
        ChallengeModeDifficulty.STANDARD to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Catwoman must be on your team.",
                SILVER_ONLY,
                "Nightwing must be on your team.",
                "Batman must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Batman Ninja Batman")
            )
        ),
        ChallengeModeDifficulty.EXPERT to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Catwoman must be on your team.",
                SILVER_ONLY,
                "Nightwing must be on your team.",
                "Batman must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Batman Ninja Batman", "1 UNCOMMON GEAR")
            )
        ),
        ChallengeModeDifficulty.NIGHTMARE to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Catwoman must be on your team.",
                SILVER_ONLY,
                "Nightwing must be on your team.",
                "Batman must be on your team."
            )
            // rewards left empty on purpose: auto-filled as rewards 2-4 from Standard + character + signature gear
        )
    ),
    "Rebirth Raven" to mapOf(
        ChallengeModeDifficulty.STANDARD to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Black Adam must be on your team.",
                SILVER_ONLY,
                "Harley Quinn must be on your team.",
                "Lex Luthor must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Rebirth Raven")
            )
        ),
        ChallengeModeDifficulty.EXPERT to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Black Adam must be on your team.",
                SILVER_ONLY,
                "Harley Quinn must be on your team.",
                "Lex Luthor must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Rebirth Raven", "1 UNCOMMON GEAR")
            )
        ),
        ChallengeModeDifficulty.NIGHTMARE to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Black Adam must be on your team.",
                SILVER_ONLY,
                "Harley Quinn must be on your team.",
                "Lex Luthor must be on your team."
            )
            // rewards left empty on purpose: auto-filled as rewards 2-4 from Standard + character + signature gear
        )
    ),
    "Klassic Scorpion" to mapOf(
        ChallengeModeDifficulty.STANDARD to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Nightwing must be on your team.",
                SILVER_ONLY,
                "Catwoman must be on your team.",
                "Aquaman must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Klassic Scorpion")
            )
        ),
        ChallengeModeDifficulty.EXPERT to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Nightwing must be on your team.",
                SILVER_ONLY,
                "Catwoman must be on your team.",
                "Aquaman must be on your team."
            ),
            rewards = listOf(
                ChallengeModeReward(2, "Bronze Booster Pack"),
                ChallengeModeReward(3, "+15,000 POWER CREDITS"),
                ChallengeModeReward(4, "Silver Booster Pack"),
                ChallengeModeReward(5, "Klassic Scorpion", "1 UNCOMMON GEAR")
            )
        ),
        ChallengeModeDifficulty.NIGHTMARE to ChallengeModeDifficultyDetails(
            requirements = listOf(
                BRONZE_ONLY,
                "Nightwing must be on your team.",
                SILVER_ONLY,
                "Catwoman must be on your team.",
                "Aquaman must be on your team."
            )
            // rewards left empty on purpose: auto-filled as rewards 2-4 from Standard + character + signature gear
        )
    )
)

// The difficulties that have something entered for this character, easiest first.
//
// Nightmare rule, for every character: rewards 2-4 are copied from their other difficulty,
// and reward 5 is ALWAYS the character plus their signature gear (from challengeSchedule).
// So for Nightmare you only type the five challenges and leave rewards empty.
fun challengeModeDetailsFor(character: CharacterCard): List<Pair<ChallengeModeDifficulty, ChallengeModeDifficultyDetails>> {
    val entered = challengeModeDetails[character.displayName()]
        ?.entries
        ?.filter { it.value.requirements.isNotEmpty() || it.value.rewards.isNotEmpty() }
        ?.sortedBy { it.key.ordinal }
        ?.map { it.key to it.value }
        ?: return emptyList()

    return entered.map { (difficulty, details) ->
        if (difficulty == ChallengeModeDifficulty.NIGHTMARE) {
            val sharedRewards = entered
                .firstOrNull { it.first != ChallengeModeDifficulty.NIGHTMARE && it.second.rewards.isNotEmpty() }
                ?.second
                ?.rewards
                ?.filter { it.milestone != 5 }
                .orEmpty()

            difficulty to details.copy(
                rewards = sharedRewards +
                        ChallengeModeReward(5, character.displayName(), gearFromSchedule = true)
            )
        } else {
            difficulty to details
        }
    }
}