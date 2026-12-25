package com.example.injusticearchive

import org.junit.Assert.*
import org.junit.Test

class SignInBonusDataTest {

    @Test
    fun scheduleContains80Days() {
        assertEquals(80, signInBonusSchedule.size)
    }

    @Test
    fun daysAreSequential() {
        assertEquals(
            (1..80).toList(),
            signInBonusSchedule.map { it.day }
        )
    }

    @Test
    fun characterMilestoneDaysAreCorrect() {
        val milestones = signInBonusSchedule
            .filter { it.currency == null }
            .map { it.day }

        assertEquals(
            listOf(10, 20, 30, 40, 50, 60, 70, 80),
            milestones
        )
    }

    @Test
    fun characterMilestonesHaveNoCurrencyAmount() {
        val milestones = signInBonusSchedule
            .filter { it.day % 10 == 0 }

        assertTrue(milestones.all {
            it.currency == null &&
                    it.amountText == null
        })
    }

    @Test
    fun scheduleContains72CurrencyRewards() {
        val rewards = signInBonusSchedule
            .filter { it.currency != null }

        assertEquals(72, rewards.size)

        assertTrue(rewards.all {
            !it.amountText.isNullOrBlank()
        })
    }

    @Test
    fun currencyCycleIsCorrect() {
        val expected = listOf(
            SignInCurrency.POWER_CREDITS to "+2,000",
            SignInCurrency.ENERGY_RECHARGES to "x3",
            SignInCurrency.ALLIANCE_CREDITS to "+2",
            SignInCurrency.POWER_CREDITS to "+6,000",
            SignInCurrency.ENERGY_RECHARGES to "x3",
            SignInCurrency.ALLIANCE_CREDITS to "+3",
            SignInCurrency.POWER_CREDITS to "+10,000",
            SignInCurrency.ENERGY_RECHARGES to "x3",
            SignInCurrency.ALLIANCE_CREDITS to "+4"
        )

        val actual = signInBonusSchedule
            .take(9)
            .map { it.currency to it.amountText }

        assertEquals(expected, actual)
    }

    @Test
    fun currencyCycleRepeatsAcrossAll80Days() {
        val expected = signInBonusSchedule
            .take(9)
            .map { it.currency to it.amountText }

        signInBonusSchedule.chunked(10).forEach { block ->
            val actual = block
                .take(9)
                .map { it.currency to it.amountText }

            assertEquals(expected, actual)
        }
    }
}