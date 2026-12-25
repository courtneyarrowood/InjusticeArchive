package com.example.injusticearchive

import org.junit.Assert.*
import org.junit.Test

class SignInBonusConfigTest {

    @Test
    fun defaultConfigurationIsCorrect() {
        assertEquals(80, localSignInBonusConfig.totalDays)
        assertEquals(9, localSignInBonusConfig.currencyCycle.size)
    }

    @Test
    fun scheduleCanExpand() {
        val config = localSignInBonusConfig.copy(
            totalDays = 100
        )

        val schedule = buildSignInBonusSchedule(config)

        assertEquals(100, schedule.size)
        assertEquals(10, schedule.count { it.currency == null })
    }

    @Test
    fun modifiedCurrencyRewardIsApplied() {
        val cycle = localSignInBonusConfig.currencyCycle
            .toMutableList()

        cycle[0] = SignInCurrency.POWER_CREDITS to "+5,000"

        val config = localSignInBonusConfig.copy(
            currencyCycle = cycle
        )

        val schedule = buildSignInBonusSchedule(config)

        assertEquals("+5,000", schedule[0].amountText)
        assertEquals("+5,000", schedule[10].amountText)
        assertEquals("+5,000", schedule[70].amountText)
    }

    @Test(expected = IllegalArgumentException::class)
    fun rejectsZeroDays() {
        localSignInBonusConfig.copy(totalDays = 0)
    }

    @Test(expected = IllegalArgumentException::class)
    fun rejectsNegativeDays() {
        localSignInBonusConfig.copy(totalDays = -10)
    }

    @Test(expected = IllegalArgumentException::class)
    fun rejectsIncompleteMilestoneBlock() {
        localSignInBonusConfig.copy(totalDays = 85)
    }

    @Test(expected = IllegalArgumentException::class)
    fun rejectsShortCurrencyCycle() {
        localSignInBonusConfig.copy(
            currencyCycle = localSignInBonusConfig
                .currencyCycle.dropLast(1)
        )
    }

    @Test(expected = IllegalArgumentException::class)
    fun rejectsLongCurrencyCycle() {
        localSignInBonusConfig.copy(
            currencyCycle = localSignInBonusConfig.currencyCycle +
                    (SignInCurrency.POWER_CREDITS to "+100")
        )
    }

    @Test(expected = IllegalArgumentException::class)
    fun rejectsBlankRewardAmount() {
        val cycle = localSignInBonusConfig.currencyCycle
            .toMutableList()

        cycle[0] = SignInCurrency.POWER_CREDITS to ""

        localSignInBonusConfig.copy(currencyCycle = cycle)
    }

    @Test
    fun storeUpdatesAndResetsCorrectly() {
        SignInBonusConfigStore.reset()

        try {
            val config = localSignInBonusConfig.copy(
                totalDays = 100
            )

            SignInBonusConfigStore.update(config)

            assertEquals(100, signInBonusSchedule.size)

            SignInBonusConfigStore.reset()

            assertEquals(80, signInBonusSchedule.size)
        } finally {
            SignInBonusConfigStore.reset()
        }
    }
}