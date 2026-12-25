package com.example.injusticearchive

import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.LocalDateTime

class SurvivorHelperTest {

    private val originalAnchor =
        LocalDateTime.of(2026, 6, 24, 18, 0)

    private val confirmedStart =
        LocalDateTime.of(2026, 12, 23, 18, 0)

    @Test
    fun rotationContainsFourGearSets() {

        assertEquals(
            listOf(
                "4th World",
                "LexCorp",
                "League of Assassins",
                "Suicide Squad Companions"
            ),
            survivorSchedule.map { it.gearSet }
        )
    }

    @Test
    fun currentGearSetIsCorrect() {
        assertEquals(
            "LexCorp",
            getCurrentSurvivor(confirmedStart).gearSet
        )
    }

    @Test
    fun previousGearSetIsCorrect() {
        assertEquals(
            "4th World",
            getCurrentSurvivor(
                confirmedStart.minusDays(14)
            ).gearSet
        )
    }

    @Test
    fun nextGearSetIsCorrect() {
        assertEquals(
            "League of Assassins",
            getCurrentSurvivor(
                confirmedStart.plusDays(14)
            ).gearSet
        )
    }

    @Test
    fun rotationChangesAtCorrectTime() {

        assertEquals(
            "4th World",
            getCurrentSurvivor(
                confirmedStart.minusSeconds(1)
            ).gearSet
        )

        assertEquals(
            "LexCorp",
            getCurrentSurvivor(confirmedStart).gearSet
        )
    }

    @Test
    fun rotationRepeatsAfter56Days() {
        assertEquals(
            getCurrentSurvivor(confirmedStart),
            getCurrentSurvivor(
                confirmedStart.plusDays(56)
            )
        )
    }

    @Test
    fun dateBeforeOriginalAnchorIsCorrect() {

        assertEquals(
            "Suicide Squad Companions",
            getCurrentSurvivor(
                originalAnchor.minusSeconds(1)
            ).gearSet
        )
    }

    @Test
    fun negativeRotationWraparoundIsCorrect() {

        assertEquals(
            "Suicide Squad Companions",
            getCurrentSurvivor(
                originalAnchor.minusDays(14)
            ).gearSet
        )
    }

    @Test
    fun anchorDateRangesAreCorrect() {

        assertEquals(
            "June 24 - July 8 2026",
            survivorDateRange(0)
        )

        assertEquals(
            "July 8 - July 22 2026",
            survivorDateRange(1)
        )
    }

    @Test
    fun nextOffsetIsCorrect() {

        val target = survivorSchedule.first {
            it.gearSet == "League of Assassins"
        }

        assertEquals(
            1,
            nextSurvivorOffsetFor(target, confirmedStart)
        )
    }

    @Test
    fun previousOffsetIsCorrect() {

        val target = survivorSchedule.first {
            it.gearSet == "4th World"
        }

        assertEquals(
            -1,
            previousSurvivorOffsetFor(target, confirmedStart)
        )
    }

    @Test
    fun changedAnchorShiftsRotation() {

        val config = localSurvivorConfig.copy(
            anchorStart = originalAnchor.plusDays(14)
        )

        assertEquals(
            "4th World",
            getCurrentSurvivor(confirmedStart, config).gearSet
        )
    }

    @Test
    fun changedAnchorGearSetIsRespected() {

        val config = localSurvivorConfig.copy(
            anchorGearSet = "LexCorp"
        )

        assertEquals(
            "League of Assassins",
            getCurrentSurvivor(confirmedStart, config).gearSet
        )
    }

    @Test
    fun changedBlockDurationIsRespected() {

        val config = localSurvivorConfig.copy(
            anchorStart = confirmedStart,
            blockDays = 7L
        )

        assertEquals(
            "4th World",
            getCurrentSurvivor(
                confirmedStart.plusDays(6), config
            ).gearSet
        )

        assertEquals(
            "LexCorp",
            getCurrentSurvivor(
                confirmedStart.plusDays(7), config
            ).gearSet
        )

        assertEquals(
            "December 23 - December 30 2026",
            survivorDateRangeFromOffset(
                offset = 0,
                now = confirmedStart,
                config = config
            )
        )
    }

    @Test
    fun changedRotationOrderIsRespected() {

        val config = localSurvivorConfig.copy(
            anchorStart = confirmedStart,
            rotation = localSurvivorSchedule.reversed()
        )

        assertEquals(
            "Suicide Squad Companions",
            getCurrentSurvivor(
                confirmedStart.plusDays(14), config
            ).gearSet
        )
    }

    @Test
    fun currentDateRangeCrossingYearsIsCorrect() {

        assertEquals(
            "December 23 2026 - January 6 2027",
            survivorDateRangeFromOffset(
                offset = 0,
                now = confirmedStart
            )
        )
    }

    @Test
    fun nextDateRangeIsCorrect() {

        assertEquals(
            "January 6 - January 20 2027",
            survivorDateRangeFromOffset(
                offset = 1,
                now = confirmedStart
            )
        )
    }

    @Test
    fun previousDateRangeIsCorrect() {

        assertEquals(
            "December 9 - December 23 2026",
            survivorDateRangeFromOffset(
                offset = -1,
                now = confirmedStart
            )
        )
    }

    @Test(expected = IllegalArgumentException::class)
    fun invalidAnchorGearSetIsRejected() {

        val config = localSurvivorConfig.copy(
            anchorGearSet = "Unknown"
        )

        getCurrentSurvivor(confirmedStart, config)
    }

    @Test(expected = IllegalArgumentException::class)
    fun invalidBlockDurationIsRejected() {

        val config = localSurvivorConfig.copy(
            blockDays = 0L
        )

        getCurrentSurvivor(confirmedStart, config)
    }
}