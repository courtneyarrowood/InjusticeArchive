package com.example.injusticearchive

import java.time.Duration
import java.time.LocalDateTime
import java.time.format.TextStyle
import java.util.Locale

private fun anchorIndex(config: ChallengeConfig): Int {

    val index = config.rotation.indexOfFirst {
        it.character.name == config.anchorName &&
                it.character.variant == config.anchorVariant
    }

    check(index >= 0) {
        "Challenge anchor character not found"
    }

    return index
}

private fun weeksSinceAnchor(
    now: LocalDateTime,
    config: ChallengeConfig
): Long {

    return Math.floorDiv(
        Duration.between(config.anchorStart, now).seconds,
        604_800L
    )
}

private fun currentChallengeIndex(
    now: LocalDateTime,
    config: ChallengeConfig
): Int {

    return Math.floorMod(
        anchorIndex(config) + weeksSinceAnchor(now, config),
        config.rotation.size.toLong()
    ).toInt()
}

fun getCurrentChallenge(
    now: LocalDateTime,
    config: ChallengeConfig = ChallengeConfigStore.current
): ChallengeEvent {

    val currentIndex = currentChallengeIndex(now, config)

    return config.rotation[currentIndex]
}

private fun formatChallengeDateRange(
    start: LocalDateTime
): String {

    val end = start.plusDays(7).minusMinutes(1)

    val startMonth = start.month.getDisplayName(
        TextStyle.FULL,
        Locale.US
    )

    val endMonth = end.month.getDisplayName(
        TextStyle.FULL,
        Locale.US
    )

    return if (start.year == end.year) {

        "$startMonth ${start.dayOfMonth} - " +
                "$endMonth ${end.dayOfMonth} ${end.year}"

    } else {

        "$startMonth ${start.dayOfMonth} ${start.year} - " +
                "$endMonth ${end.dayOfMonth} ${end.year}"
    }
}

fun challengeDateRange(
    index: Int,
    config: ChallengeConfig = ChallengeConfigStore.current
): String {

    val weeksFromAnchor = index - anchorIndex(config)

    val start = config.anchorStart.plusWeeks(
        weeksFromAnchor.toLong()
    )

    return formatChallengeDateRange(start)
}

fun challengeDateRangeFromOffset(
    offset: Int,
    config: ChallengeConfig = ChallengeConfigStore.current,
    now: LocalDateTime = LocalDateTime.now()
): String {

    val start = config.anchorStart.plusWeeks(
        weeksSinceAnchor(now, config) + offset
    )

    return formatChallengeDateRange(start)
}

fun nextChallengeOffsetFor(
    character: CharacterCard,
    now: LocalDateTime,
    config: ChallengeConfig = ChallengeConfigStore.current
): Int {

    val currentIndex = currentChallengeIndex(now, config)
    val rotation = config.rotation

    for (offset in 0 until rotation.size) {

        val candidateIndex = Math.floorMod(
            currentIndex + offset,
            rotation.size
        )

        if (rotation[candidateIndex].character == character) {
            return offset
        }
    }

    return 0
}

fun previousChallengeOffsetFor(
    character: CharacterCard,
    now: LocalDateTime,
    config: ChallengeConfig = ChallengeConfigStore.current
): Int {

    val currentIndex = currentChallengeIndex(now, config)
    val rotation = config.rotation

    for (offset in 1..rotation.size) {

        val candidateIndex = Math.floorMod(
            currentIndex - offset,
            rotation.size
        )

        if (rotation[candidateIndex].character == character) {
            return -offset
        }
    }

    return 0
}