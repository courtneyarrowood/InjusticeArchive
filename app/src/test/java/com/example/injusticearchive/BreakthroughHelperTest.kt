package com.example.injusticearchive

import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.LocalDateTime
import java.time.DayOfWeek

class BreakthroughHelperTest {

    private val confirmedStart =
        LocalDateTime.of(2026, 12, 25, 0, 0)

    private val currentGroup =
        listOf("Ares", "Bane", "Killer Frost")

    private val previousGroup =
        listOf("Batman", "Doomsday", "Lex Luthor")

    private val nextGroup =
        listOf("Green Arrow", "Scorpion", "Sinestro")

    @Test
    fun rotationContains12Groups() {
        assertEquals(12, goldBreakthroughRotation.size)
    }

    @Test
    fun dailyTierScheduleIsCorrect() {
        val monday = confirmedStart.minusDays(4)

        val expected = listOf(
            "Bronze",
            "Silver",
            "Bronze",
            "Silver",
            "Gold",
            "Gold",
            "Gold"
        )

        for (day in 0..6) {
            assertEquals(
                expected[day],
                getTodayBreakthroughTier(
                    monday.plusDays(day.toLong())
                )
            )
        }
    }

    @Test
    fun currentGoldRotationIsCorrect() {
        assertEquals(
            currentGroup,
            getCurrentGoldBreakthrough(confirmedStart).characters
        )
    }

    @Test
    fun previousGoldRotationIsCorrect() {
        assertEquals(
            previousGroup,
            getCurrentGoldBreakthrough(
                confirmedStart.minusWeeks(1)
            ).characters
        )
    }

    @Test
    fun nextGoldRotationIsCorrect() {
        assertEquals(
            nextGroup,
            getCurrentGoldBreakthrough(
                confirmedStart.plusWeeks(1)
            ).characters
        )
    }

    @Test
    fun goldRotationRemainsSameAllWeekend() {
        for (day in 0..2) {
            assertEquals(
                currentGroup,
                getCurrentGoldBreakthrough(
                    confirmedStart.plusDays(day.toLong())
                ).characters
            )
        }
    }

    @Test
    fun weekdayDisplaysUpcomingGoldRotation() {
        for (day in 1..4) {
            assertEquals(
                currentGroup,
                getDisplayGoldBreakthrough(
                    confirmedStart.minusDays(day.toLong())
                ).characters
            )
        }
    }

    @Test
    fun goldRotationLabelIsCorrect() {
        assertEquals(
            "Next Gold Rotation",
            getBreakthroughGoldLabel(
                confirmedStart.minusDays(1)
            )
        )

        assertEquals(
            "Current Gold Rotation",
            getBreakthroughGoldLabel(confirmedStart)
        )
    }

    @Test
    fun rotationChangesAtFridayMidnight() {
        assertEquals(
            previousGroup,
            getCurrentGoldBreakthrough(
                confirmedStart.minusSeconds(1)
            ).characters
        )

        assertEquals(
            currentGroup,
            getCurrentGoldBreakthrough(confirmedStart).characters
        )
    }

    @Test
    fun rotationRepeatsAfter12Weeks() {
        assertEquals(
            currentGroup,
            getCurrentGoldBreakthrough(
                confirmedStart.plusWeeks(12)
            ).characters
        )
    }

    @Test
    fun dateBeforeOriginalAnchorIsCorrect() {
        val anchor = LocalDateTime.of(2026, 6, 26, 0, 0)

        assertEquals(
            listOf("Killer Croc", "Harley Quinn", "Martian Manhunter"),
            getCurrentGoldBreakthrough(
                anchor.minusSeconds(1)
            ).characters
        )
    }

    @Test
    fun negativeRotationWraparoundIsCorrect() {
        val anchor = LocalDateTime.of(2026, 6, 26, 0, 0)

        assertEquals(
            listOf("Solomon Grundy", "The Flash", "Zatanna"),
            getCurrentGoldBreakthrough(
                anchor.minusWeeks(3)
            ).characters
        )
    }

    @Test
    fun nextAndPreviousOffsetsAreCorrect() {
        val next = GoldBreakthroughRotation(nextGroup)
        val previous = GoldBreakthroughRotation(previousGroup)

        assertEquals(
            1,
            nextGoldRotationOffsetFor(next, confirmedStart)
        )

        assertEquals(
            -1,
            previousGoldRotationOffsetFor(previous, confirmedStart)
        )
    }

    @Test
    fun changedAnchorShiftsRotation() {

        val config = localBreakthroughConfig.copy(
            anchorStart = localBreakthroughConfig.anchorStart
                .plusWeeks(1)
        )

        assertEquals(
            previousGroup,
            getCurrentGoldBreakthrough(
                confirmedStart, config
            ).characters
        )
    }

    @Test
    fun anchorCharacterOrderDoesNotMatter() {

        val config = localBreakthroughConfig.copy(
            anchorCharacters = listOf(
                "Lobo",
                "Hawkgirl",
                "Green Lantern"
            )
        )

        assertEquals(
            currentGroup,
            getCurrentGoldBreakthrough(
                confirmedStart, config
            ).characters
        )
    }

    @Test
    fun dailyTierConfigurationCanBeChanged() {

        val changedTiers = localBreakthroughConfig.dailyTiers +
                mapOf(
                    DayOfWeek.MONDAY to "Silver",
                    DayOfWeek.TUESDAY to "Bronze"
                )

        val config = localBreakthroughConfig.copy(
            dailyTiers = changedTiers
        )

        assertEquals(
            "Silver",
            getTodayBreakthroughTier(
                confirmedStart.minusDays(4), config
            )
        )

        assertEquals(
            "Bronze",
            getTodayBreakthroughTier(
                confirmedStart.minusDays(3), config
            )
        )
    }

    @Test
    fun dateRangeCrossingYearsIsCorrect() {

        assertEquals(
            "December 31 2027 - January 2 2028",
            goldRotationDateRangeFromOffset(
                offset = 0,
                now = LocalDateTime.of(2027, 12, 31, 0, 0)
            )
        )
    }

    @Test(expected = IllegalArgumentException::class)
    fun invalidAnchorGroupIsRejected() {

        val config = localBreakthroughConfig.copy(
            anchorCharacters = listOf(
                "Batman",
                "Superman",
                "Wonder Woman"
            )
        )

        getCurrentGoldBreakthrough(confirmedStart, config)
    }

    @Test(expected = IllegalArgumentException::class)
    fun duplicateAnchorGroupIsRejected() {

        val duplicateGroup = GoldBreakthroughRotation(
            localBreakthroughConfig.anchorCharacters
        )

        val config = localBreakthroughConfig.copy(
            rotation = localBreakthroughConfig.rotation +
                    duplicateGroup
        )

        getCurrentGoldBreakthrough(confirmedStart, config)
    }
}