package com.example.injusticearchive

import java.time.Duration
import java.time.LocalDateTime
import java.time.format.TextStyle
import java.util.Locale

private fun anchorIndex(
    config: OnlineBattleConfig
): Int {
    val matchingIndices = config.rotation.indices.filter {
        config.rotation[it].reward == config.anchorReward
    }

    return requireNotNull(
        matchingIndices.getOrNull(config.anchorOccurrence - 1)
    ) {
        "Invalid Online Battle anchor"
    }
}

private fun weeksSinceAnchor(
    now: LocalDateTime,
    config: OnlineBattleConfig
): Long {
    return Math.floorDiv(
        Duration.between(config.anchorStart, now).seconds,
        604_800L
    )
}

private fun currentOnlineBattleIndex(
    now: LocalDateTime,
    config: OnlineBattleConfig
): Int {
    return Math.floorMod(
        anchorIndex(config) + weeksSinceAnchor(now, config),
        config.rotation.size.toLong()
    ).toInt()
}

fun getCurrentOnlineBattle(
    now: LocalDateTime,
    config: OnlineBattleConfig = OnlineBattleConfigStore.current
): OnlineBattleRotation {
    return config.rotation[
        currentOnlineBattleIndex(now, config)
    ]
}

private fun formatOnlineBattleDateRange(
    start: LocalDateTime
): String {
    val end = start.plusDays(7).minusMinutes(1)

    val startMonth = start.month.getDisplayName(
        TextStyle.FULL, Locale.US
    )

    val endMonth = end.month.getDisplayName(
        TextStyle.FULL, Locale.US
    )

    return if (start.year == end.year) {
        "$startMonth ${start.dayOfMonth} - " +
                "$endMonth ${end.dayOfMonth} ${end.year}"
    } else {
        "$startMonth ${start.dayOfMonth} ${start.year} - " +
                "$endMonth ${end.dayOfMonth} ${end.year}"
    }
}

fun onlineBattleDateRange(
    index: Int,
    config: OnlineBattleConfig = OnlineBattleConfigStore.current
): String {
    val weeksFromAnchor = index - anchorIndex(config)

    val start = config.anchorStart.plusWeeks(
        weeksFromAnchor.toLong()
    )

    return formatOnlineBattleDateRange(start)
}

fun onlineBattleDateRangeFromOffset(
    offset: Int,
    now: LocalDateTime = LocalDateTime.now(),
    config: OnlineBattleConfig = OnlineBattleConfigStore.current
): String {
    val start = config.anchorStart.plusWeeks(
        weeksSinceAnchor(now, config) + offset
    )

    return formatOnlineBattleDateRange(start)
}

fun nextOnlineBattleOffsetFor(
    rotation: OnlineBattleRotation,
    now: LocalDateTime,
    config: OnlineBattleConfig = OnlineBattleConfigStore.current
): Int {
    val currentIndex = currentOnlineBattleIndex(now, config)

    for (offset in 0 until config.rotation.size) {
        val candidateIndex = Math.floorMod(
            currentIndex + offset,
            config.rotation.size
        )

        if (config.rotation[candidateIndex] == rotation) {
            return offset
        }
    }

    return 0
}

fun previousOnlineBattleOffsetFor(
    rotation: OnlineBattleRotation,
    now: LocalDateTime,
    config: OnlineBattleConfig = OnlineBattleConfigStore.current
): Int {
    val currentIndex = currentOnlineBattleIndex(now, config)

    for (offset in 1..config.rotation.size) {
        val candidateIndex = Math.floorMod(
            currentIndex - offset,
            config.rotation.size
        )

        if (config.rotation[candidateIndex] == rotation) {
            return -offset
        }
    }

    return 0
}