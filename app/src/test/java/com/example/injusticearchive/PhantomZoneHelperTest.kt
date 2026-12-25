package com.example.injusticearchive

import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.LocalDateTime

class PhantomZoneHelperTest {

    private val originalAnchor =
        LocalDateTime.of(2026, 7, 2, 18, 0)

    private val confirmedStart =
        LocalDateTime.of(2026, 12, 17, 18, 0)

    private val active = PhantomZoneRotation("Active")
    private val inactive = PhantomZoneRotation("Inactive")

    @Test
    fun rotationContainsTwoStatuses() {
        assertEquals(
            listOf("Active", "Inactive"),
            phantomZoneSchedule.map { it.status }
        )
    }

    @Test
    fun confirmedActivePeriodIsCorrect() {
        assertEquals(
            active,
            getCurrentPhantomZone(confirmedStart.plusDays(8))
        )
    }

    @Test
    fun activePeriodStartsAtCorrectTime() {

        assertEquals(
            inactive,
            getCurrentPhantomZone(
                confirmedStart.minusSeconds(1)
            )
        )

        assertEquals(
            active,
            getCurrentPhantomZone(confirmedStart)
        )
    }

    @Test
    fun activePeriodEndsAtCorrectTime() {

        val end = confirmedStart.plusDays(14)

        assertEquals(
            active,
            getCurrentPhantomZone(end.minusSeconds(1))
        )

        assertEquals(
            inactive,
            getCurrentPhantomZone(end)
        )
    }

    @Test
    fun inactivePeriodLasts14Days() {

        assertEquals(
            inactive,
            getCurrentPhantomZone(
                confirmedStart.plusDays(28).minusSeconds(1)
            )
        )

        assertEquals(
            active,
            getCurrentPhantomZone(
                confirmedStart.plusDays(28)
            )
        )
    }

    @Test
    fun rotationRepeatsAfter28Days() {
        assertEquals(
            getCurrentPhantomZone(confirmedStart),
            getCurrentPhantomZone(
                confirmedStart.plusDays(28)
            )
        )
    }

    @Test
    fun dateBeforeOriginalAnchorIsCorrect() {
        assertEquals(
            inactive,
            getCurrentPhantomZone(
                originalAnchor.minusSeconds(1)
            )
        )
    }

    @Test
    fun negativeRotationWraparoundIsCorrect() {
        assertEquals(
            inactive,
            getCurrentPhantomZone(
                originalAnchor.minusDays(14)
            )
        )
    }

    @Test
    fun anchorDateRangesMatchStatuses() {

        assertEquals(
            "July 2 - July 16 2026",
            phantomZoneDateRange(0)
        )

        assertEquals(
            "July 16 - July 30 2026",
            phantomZoneDateRange(1)
        )
    }

    @Test
    fun nextOffsetsAreCorrect() {

        assertEquals(
            0,
            nextPhantomZoneOffsetFor(
                active, confirmedStart
            )
        )

        assertEquals(
            1,
            nextPhantomZoneOffsetFor(
                inactive, confirmedStart
            )
        )
    }

    @Test
    fun previousOffsetsAreCorrect() {

        assertEquals(
            -1,
            previousPhantomZoneOffsetFor(
                inactive, confirmedStart
            )
        )

        assertEquals(
            -2,
            previousPhantomZoneOffsetFor(
                active, confirmedStart
            )
        )
    }

    @Test
    fun changedAnchorShiftsStatus() {

        val config = localPhantomZoneConfig.copy(
            anchorStart = originalAnchor.plusDays(14)
        )

        assertEquals(
            inactive,
            getCurrentPhantomZone(confirmedStart, config)
        )
    }

    @Test
    fun changedAnchorStatusIsRespected() {

        val config = localPhantomZoneConfig.copy(
            anchorStatus = "Inactive"
        )

        assertEquals(
            inactive,
            getCurrentPhantomZone(confirmedStart, config)
        )
    }

    @Test
    fun changedBlockDurationIsRespected() {

        val config = localPhantomZoneConfig.copy(
            anchorStart = confirmedStart,
            blockDays = 7L
        )

        assertEquals(
            active,
            getCurrentPhantomZone(
                confirmedStart.plusDays(6), config
            )
        )

        assertEquals(
            inactive,
            getCurrentPhantomZone(
                confirmedStart.plusDays(7), config
            )
        )

        assertEquals(
            active,
            getCurrentPhantomZone(
                confirmedStart.plusDays(14), config
            )
        )
    }

    @Test
    fun dateRangeUsesConfiguredDuration() {

        val config = localPhantomZoneConfig.copy(
            anchorStart = confirmedStart,
            blockDays = 7L
        )

        assertEquals(
            "December 17 - December 24 2026",
            phantomZoneDateRangeFromOffset(
                offset = 0,
                now = confirmedStart,
                config = config
            )
        )
    }

    @Test
    fun dateRangeCrossingYearsIsCorrect() {

        assertEquals(
            "December 31 2026 - January 14 2027",
            phantomZoneDateRangeFromOffset(
                offset = 1,
                now = confirmedStart
            )
        )
    }

    @Test(expected = IllegalArgumentException::class)
    fun invalidAnchorStatusIsRejected() {

        val config = localPhantomZoneConfig.copy(
            anchorStatus = "Unknown"
        )

        getCurrentPhantomZone(confirmedStart, config)
    }

    @Test(expected = IllegalArgumentException::class)
    fun invalidBlockDurationIsRejected() {

        val config = localPhantomZoneConfig.copy(
            blockDays = 0L
        )

        getCurrentPhantomZone(confirmedStart, config)
    }
}