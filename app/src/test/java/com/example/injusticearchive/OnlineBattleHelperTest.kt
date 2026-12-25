package com.example.injusticearchive

import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.LocalDateTime

class OnlineBattleHelperTest {

    private val confirmedStart =
        LocalDateTime.of(2026, 12, 23, 18, 0)

    @Test
    fun rotationContains33Entries() {
        assertEquals(33, onlineBattleSchedule.size)
    }

    @Test
    fun currentRewardIsCorrect() {
        assertEquals(
            "Ancient Katana",
            getCurrentOnlineBattle(confirmedStart).reward
        )
    }

    @Test
    fun previousRewardIsCorrect() {
        assertEquals(
            "Cassandra Cain Batgirl",
            getCurrentOnlineBattle(
                confirmedStart.minusWeeks(1)
            ).reward
        )
    }

    @Test
    fun nextRewardIsCorrect() {
        assertEquals(
            "Metahuman The Flash",
            getCurrentOnlineBattle(
                confirmedStart.plusWeeks(1)
            ).reward
        )
    }

    @Test
    fun rotationChangesAtResetTime() {
        assertEquals(
            "Cassandra Cain Batgirl",
            getCurrentOnlineBattle(
                confirmedStart.minusSeconds(1)
            ).reward
        )

        assertEquals(
            "Ancient Katana",
            getCurrentOnlineBattle(confirmedStart).reward
        )
    }

    @Test
    fun rotationRepeatsAfter33Weeks() {
        assertEquals(
            getCurrentOnlineBattle(confirmedStart),
            getCurrentOnlineBattle(
                confirmedStart.plusWeeks(33)
            )
        )
    }

    @Test
    fun dateBeforeOriginalAnchorIsCorrect() {
        val originalAnchor =
            LocalDateTime.of(2026, 6, 24, 18, 0)

        assertEquals(
            "Ares",
            getCurrentOnlineBattle(
                originalAnchor.minusSeconds(1)
            ).reward
        )
    }

    @Test
    fun secondAncientKatanaOccurrenceIsCorrect() {
        assertEquals(
            "Ancient Katana",
            getCurrentOnlineBattle(
                confirmedStart.plusWeeks(8)
            ).reward
        )
    }

    @Test
    fun nextOffsetHandlesDuplicateRewards() {
        val secondKatanaWeek =
            confirmedStart.plusWeeks(8)

        val deathstroke = onlineBattleSchedule.first {
            it.reward == "Flashpoint Deathstroke"
        }

        assertEquals(
            1,
            nextOnlineBattleOffsetFor(
                deathstroke,
                secondKatanaWeek
            )
        )
    }

    @Test
    fun previousOffsetHandlesDuplicateRewards() {
        val secondKatanaWeek =
            confirmedStart.plusWeeks(8)

        val katana = onlineBattleSchedule.first {
            it.reward == "Ancient Katana"
        }

        assertEquals(
            -8,
            previousOnlineBattleOffsetFor(
                katana,
                secondKatanaWeek
            )
        )
    }

    @Test
    fun changedAnchorShiftsRotation() {
        val config = localOnlineBattleConfig.copy(
            anchorStart = localOnlineBattleConfig.anchorStart
                .plusWeeks(1)
        )

        assertEquals(
            "Cassandra Cain Batgirl",
            getCurrentOnlineBattle(confirmedStart, config).reward
        )
    }

    @Test
    fun firstOccurrenceAnchorIsCorrect() {
        val config = localOnlineBattleConfig.copy(
            anchorReward = "Ancient Katana",
            anchorOccurrence = 1,
            anchorStart = confirmedStart
        )

        assertEquals(
            "Metahuman The Flash",
            getCurrentOnlineBattle(
                confirmedStart.plusWeeks(1), config
            ).reward
        )
    }

    @Test
    fun secondOccurrenceAnchorIsCorrect() {
        val config = localOnlineBattleConfig.copy(
            anchorReward = "Ancient Katana",
            anchorOccurrence = 2,
            anchorStart = confirmedStart
        )

        assertEquals(
            "Flashpoint Deathstroke",
            getCurrentOnlineBattle(
                confirmedStart.plusWeeks(1), config
            ).reward
        )
    }

    @Test
    fun dateRangeCrossingYearsIsCorrect() {
        assertEquals(
            "December 30 2026 - January 6 2027",
            onlineBattleDateRangeFromOffset(
                offset = 1,
                now = confirmedStart
            )
        )
    }

    @Test(expected = IllegalArgumentException::class)
    fun invalidAnchorOccurrenceIsRejected() {
        val config = localOnlineBattleConfig.copy(
            anchorReward = "Ancient Katana",
            anchorOccurrence = 3
        )

        getCurrentOnlineBattle(confirmedStart, config)
    }
}