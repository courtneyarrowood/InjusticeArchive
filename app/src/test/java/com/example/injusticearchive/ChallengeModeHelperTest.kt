package com.example.injusticearchive

import java.time.Duration
import java.time.LocalDateTime
import org.junit.Assert.assertEquals
import org.junit.Assume.assumeTrue
import org.junit.Test

/**
 * Local JUnit 4 tests for ChallengeHelper.kt.
 *
 * Dec 17, 2026 at noon is the confirmed in-game anchor.
 * Other expected dates are derived from the supplied 53-week schedule.
 * Add further independently confirmed in-game dates as regression tests.
 */
class ChallengeModeHelperTest {

    private val anchor = LocalDateTime.of(2026, 12, 17, 12, 0)

    private fun assertChallenge(
        date: LocalDateTime,
        expectedName: String,
        expectedVariant: String?
    ) {
        val actual = getCurrentChallenge(date)

        assertEquals("Wrong character at $date", expectedName, actual.character.name)
        assertEquals("Wrong variant at $date", expectedVariant, actual.character.variant)
    }

    // Look up expected characters directly in the data, independently of the
    // helper methods being tested.
    private fun character(name: String, variant: String?): CharacterCard =
        challengeSchedule.single {
            it.character.name == name && it.character.variant == variant
        }.character

    private fun scheduleIndex(name: String, variant: String?): Int {
        val index = challengeSchedule.indexOfFirst {
            it.character.name == name && it.character.variant == variant
        }
        check(index >= 0) { "Missing character: $name / $variant" }
        return index
    }

    // --- Current challenge ---

    @Test
    fun confirmedAnchorReturnsSuicideSquadDeadshot() {
        assertChallenge(anchor, "Deadshot", "Suicide Squad")
    }

    @Test
    fun challengeRotationMatchesExpectedDates() {
        assertChallenge(LocalDateTime.of(2026, 11, 12, 12, 0), "Lord Joker", "Batman Ninja")
        assertChallenge(LocalDateTime.of(2026, 12, 10, 12, 0), "Black Adam", "Kahndaq")
        assertChallenge(LocalDateTime.of(2026, 12, 24, 12, 0), "Jessica Cruz", "Rebirth")
        assertChallenge(LocalDateTime.of(2026, 12, 31, 12, 0), "Harley Quinn", "Suicide Squad")
        assertChallenge(LocalDateTime.of(2027, 1, 7, 12, 0), "Superman", "Dawn of Justice")
    }

    @Test
    fun challengeChangesAtExactlyNoon() {
        val reset = anchor.plusWeeks(1)

        assertChallenge(reset.minusNanos(1), "Deadshot", "Suicide Squad")
        assertChallenge(reset, "Jessica Cruz", "Rebirth")
        assertChallenge(reset.plusNanos(1), "Jessica Cruz", "Rebirth")
    }

    @Test
    fun challengeBeforeAnchorIsCorrect() {
        // Regression: ChronoUnit.HOURS truncates negative partial hours.
        // Expected to fail with the original weeksSinceAnchor implementation.
        assertChallenge(anchor.minusSeconds(1), "Black Adam", "Kahndaq")
    }

    @Test
    fun historicalResetDoesNotAdvanceEarly() {
        // The same truncation issue also affects earlier weekly boundaries.
        val historicalReset = anchor.minusWeeks(1)

        assertChallenge(historicalReset.minusNanos(1), "Killer Frost", null)
        assertChallenge(historicalReset, "Black Adam", "Kahndaq")
    }

    @Test
    fun challengeWithNullVariantIsCorrect() {
        assertChallenge(anchor.minusWeeks(2), "Killer Frost", null)
    }

    @Test
    fun rotationWrapsAroundCorrectly() {
        val reset = LocalDateTime.of(2027, 6, 10, 12, 0)

        assertChallenge(reset.minusSeconds(1), "Scorpion", "Klassic")
        assertChallenge(reset, "Batman", "Gaslight")
        assertChallenge(reset.plusWeeks(1), "Green Lantern", "Red Son")
    }

    @Test
    fun rotationReturnsToAnchorAfter53Weeks() {
        assertChallenge(LocalDateTime.of(2027, 12, 23, 12, 0), "Deadshot", "Suicide Squad")
    }

    @Test
    fun repeatedAndOutOfOrderCalculationsRemainConsistent() {
        repeat(100) {
            assertChallenge(anchor.plusWeeks(25), "Batman", "Gaslight")
            assertChallenge(anchor.minusWeeks(1), "Black Adam", "Kahndaq")
            assertChallenge(anchor, "Deadshot", "Suicide Squad")
        }
    }

    @Test
    fun tenFullRotationsRemainConsistent() {
        val anchorIndex = scheduleIndex("Deadshot", "Suicide Squad")
        val expectedOrder = challengeSchedule.drop(anchorIndex) +
                challengeSchedule.take(anchorIndex)

        for (cycle in 0 until 10) {
            for ((week, expected) in expectedOrder.withIndex()) {
                val date = anchor.plusWeeks(cycle * 53L + week)

                assertEquals(
                    "Incorrect challenge at $date (cycle $cycle, week $week)",
                    expected,
                    getCurrentChallenge(date)
                )
            }
        }
    }

    // --- Date ranges ---

    @Test
    fun anchorDateRangeIsCorrect() {
        val index = scheduleIndex("Deadshot", "Suicide Squad")

        assertEquals("December 17 - December 24 2026", challengeDateRange(index))
    }

    @Test
    fun dateRangeCrossingMonthsIsCorrect() {
        val index = scheduleIndex("Solomon Grundy", "Earth 2")

        assertEquals("January 28 - February 4 2027", challengeDateRange(index))
    }

    @Test
    fun dateRangeCrossingYearsIsCorrect() {
        val index = scheduleIndex("Harley Quinn", "Suicide Squad")

        assertEquals(
            "December 31 2026 - January 7 2027",
            challengeDateRange(index)
        )
    }

    @Test
    fun dateRangeAtFirstScheduleIndexIsCorrect() {
        assertEquals("June 4 - June 11 2026", challengeDateRange(0))
    }

    /**
     * The supplied offset helper reads the system clock internally.
     * Translate fixed target weeks into offsets from the current week,
     * and skip only if the clock crosses a reset during the call.
     * No production changes or clock mocking are required.
     */
    private fun assertOffsetDateRange(targetWeek: Int, expected: String) {
        fun currentWeek(): Long = Math.floorDiv(
            Duration.between(anchor, LocalDateTime.now()).seconds,
            604_800L
        )

        val weekBefore = currentWeek()
        val offset = Math.toIntExact(targetWeek.toLong() - weekBefore)
        val actual = challengeDateRangeFromOffset(offset)

        assumeTrue("Weekly reset occurred during test", weekBefore == currentWeek())
        assertEquals(expected, actual)
    }

    @Test
    fun offsetDateRangeForAnchorIsCorrect() {
        assertOffsetDateRange(0, "December 17 - December 24 2026")
    }

    @Test
    fun offsetDateRangeAfterWraparoundIsCorrect() {
        assertOffsetDateRange(25, "June 10 - June 17 2027")
    }

    @Test
    fun offsetDateRangeAfterFullCycleIsCorrect() {
        assertOffsetDateRange(53, "December 23 - December 30 2027")
    }

    @Test
    fun offsetDateRangeCrossingYearsIsCorrect() {
        assertOffsetDateRange(2, "December 31 2026 - January 7 2027")
    }

    // --- Next and previous appearances ---

    @Test
    fun currentCharacterHasZeroNextOffset() {
        val deadshot = character("Deadshot", "Suicide Squad")

        assertEquals(0, nextChallengeOffsetFor(deadshot, anchor))
    }

    @Test
    fun forwardAndBackwardOffsetsMatchExpectedValues() {
        fun assertOffsets(name: String, variant: String?, next: Int, previous: Int) {
            val card = character(name, variant)
            assertEquals("Next offset for $name / $variant", next, nextChallengeOffsetFor(card, anchor))
            assertEquals("Previous offset for $name / $variant", previous, previousChallengeOffsetFor(card, anchor))
        }

        assertOffsets("Deadshot", "Suicide Squad", 0, -53)
        assertOffsets("Jessica Cruz", "Rebirth", 1, -52)
        assertOffsets("Harley Quinn", "Suicide Squad", 2, -51)
        assertOffsets("Black Adam", "Kahndaq", 52, -1)
        assertOffsets("Batman", "Gaslight", 25, -28)
        assertOffsets("Scorpion", "Klassic", 24, -29)
    }

    @Test
    fun offsetsWrapBetweenLastAndFirstCharacters() {
        val gaslight = character("Batman", "Gaslight")
        val klassic = character("Scorpion", "Klassic")
        val lastWeek = LocalDateTime.of(2027, 6, 3, 12, 0)
        val firstWeek = lastWeek.plusWeeks(1)

        assertEquals(1, nextChallengeOffsetFor(gaslight, lastWeek))
        assertEquals(-1, previousChallengeOffsetFor(klassic, firstWeek))
    }

    @Test
    fun allCharacterOffsetsLeadToCorrectAppearances() {
        val anchorIndex = scheduleIndex("Deadshot", "Suicide Squad")
        val expectedOrder = challengeSchedule.drop(anchorIndex) +
                challengeSchedule.take(anchorIndex)

        expectedOrder.forEachIndexed { expectedNext, event ->
            val next = nextChallengeOffsetFor(event.character, anchor)
            val previous = previousChallengeOffsetFor(event.character, anchor)
            val expectedPrevious = expectedNext - expectedOrder.size
            val name = "${event.character.name} / ${event.character.variant}"

            assertEquals("Next offset for $name", expectedNext, next)
            assertEquals("Previous offset for $name", expectedPrevious, previous)
            assertEquals(event, getCurrentChallenge(anchor.plusWeeks(next.toLong())))
            assertEquals(event, getCurrentChallenge(anchor.plusWeeks(previous.toLong())))
        }
    }
}
