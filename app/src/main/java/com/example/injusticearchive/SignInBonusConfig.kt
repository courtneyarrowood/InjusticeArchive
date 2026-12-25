package com.example.injusticearchive

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

data class SignInBonusConfig(
    val totalDays: Int,
    val currencyCycle: List<Pair<SignInCurrency, String>>
) {
    init {
        require(totalDays > 0)
        require(totalDays % 10 == 0)
        require(currencyCycle.size == 9)
        require(currencyCycle.all {
            it.second.isNotBlank()
        })
    }
}

val localSignInBonusConfig = SignInBonusConfig(
    totalDays = 80,
    currencyCycle = listOf(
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
)

object SignInBonusConfigStore {

    var current by mutableStateOf(localSignInBonusConfig)
        private set

    fun update(config: SignInBonusConfig) {
        current = config
    }

    fun reset() {
        current = localSignInBonusConfig
    }
}