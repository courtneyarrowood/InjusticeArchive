package com.example.injusticearchive

enum class SignInCurrency(
    val label: String,
    val iconRes: Int? = null
) {
    POWER_CREDITS("Power Credits", R.drawable.power_credit_icon),
    ALLIANCE_CREDITS("Alliance Credits", R.drawable.alliance_credit_icon),
    ENERGY_RECHARGES("Energy Recharges", R.drawable.energy_icon)
}

data class SignInBonusDay(
    val day: Int,
    val currency: SignInCurrency? = null,
    val amountText: String? = null
)

fun buildSignInBonusSchedule(
    config: SignInBonusConfig = SignInBonusConfigStore.current
): List<SignInBonusDay> {

    return (1..config.totalDays).map { day ->

        val position = (day - 1) % 10

        if (position == 9) {
            SignInBonusDay(day = day)
        } else {
            val (currency, amount) = config.currencyCycle[position]

            SignInBonusDay(
                day = day,
                currency = currency,
                amountText = amount
            )
        }
    }
}

val signInBonusSchedule: List<SignInBonusDay>
    get() = buildSignInBonusSchedule()

private val dailySignInDayPattern =
    Regex("Daily Sign-In Bonus: Day (\\d+)")

fun signInBonusCharacterFor(day: Int): CharacterCard? =
    allCharacters.firstOrNull { character ->
        character.obtainMethod.any { entry ->
            dailySignInDayPattern.find(entry)
                ?.groupValues?.get(1)
                ?.toIntOrNull() == day
        }
    }