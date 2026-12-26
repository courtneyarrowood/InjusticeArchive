package com.example.injusticearchive

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Checks the integrity of the current 53-week challenge schedule.
 *
 * Update the expected count or order only when the verified game rotation
 * intentionally changes.
 */
class ChallengeModeDataTest {

    @Test
    fun rotationContains53Entries() {
        assertEquals(53, challengeSchedule.size)
    }

    @Test
    fun rotationContainsNoDuplicateCharacters() {
        val identities = challengeSchedule.map {
            it.character.name to it.character.variant
        }
        val duplicates = identities.groupingBy { it }.eachCount()
            .filterValues { it > 1 }

        assertTrue("Duplicate character variants: $duplicates", duplicates.isEmpty())
    }

    @Test
    fun anchorExistsExactlyOnce() {
        val count = challengeSchedule.count {
            it.character.name == "Deadshot" &&
                    it.character.variant == "Suicide Squad"
        }

        assertEquals(1, count)
    }

    @Test
    fun allChallengesHaveGear() {
        val missingGear = challengeSchedule.filter { it.gear.isBlank() }

        assertTrue("Challenges with missing gear: $missingGear", missingGear.isEmpty())
    }

    @Test
    fun rotationStartsAndEndsWithExpectedCharacters() {
        val first = challengeSchedule.first()
        val last = challengeSchedule.last()

        assertEquals("Batman", first.character.name)
        assertEquals("Gaslight", first.character.variant)
        assertEquals("Bulletproof Batsuit", first.gear)

        assertEquals("Scorpion", last.character.name)
        assertEquals("Klassic", last.character.variant)
        assertEquals("Kama", last.gear)
    }

    @Test
    fun anchorHasCorrectGear() {
        val deadshot = challengeSchedule.single {
            it.character.name == "Deadshot" &&
                    it.character.variant == "Suicide Squad"
        }

        assertEquals("Balaclava", deadshot.gear)
    }
}
