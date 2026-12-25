package com.example.injusticearchive

import java.time.Duration
import java.time.LocalDateTime
import java.time.format.TextStyle
import java.util.Locale

private fun survivorAnchorIndex(
    config: SurvivorConfig
): Int {

    val index = config.rotation.indexOfFirst {
        it.gearSet == config.anchorGearSet
    }

    require(index >= 0) {
        "Invalid Survivor anchor gear set"
    }

    return index
}

private fun blocksSinceSurvivorAnchor(
    now: LocalDateTime,
    config: SurvivorConfig
): Long {

    require(config.blockDays in 1L..365L) {
        "Invalid Survivor block duration"
    }

    val blockSeconds = config.blockDays * 86_400L

    return Math.floorDiv(
        Duration.between(config.anchorStart, now).seconds,
        blockSeconds
    )
}

private fun currentSurvivorIndex(
    now: LocalDateTime,
    config: SurvivorConfig
): Int {
    return Math.floorMod(
        survivorAnchorIndex(config) +
                blocksSinceSurvivorAnchor(now, config),
        config.rotation.size.toLong()
    ).toInt()
}

fun getCurrentSurvivor(
    now: LocalDateTime,
    config: SurvivorConfig = SurvivorConfigStore.current
): SurvivorRotation {

    return config.rotation[
        currentSurvivorIndex(now, config)
    ]
}

private fun formatSurvivorDateRange(
    start: LocalDateTime,
    config: SurvivorConfig
): String {

    val end = start
        .plusDays(config.blockDays)
        .minusMinutes(1)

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

fun survivorDateRange(
    index: Int,
    config: SurvivorConfig = SurvivorConfigStore.current
): String {

    val blocksFromAnchor =
        index - survivorAnchorIndex(config)

    val start = config.anchorStart.plusDays(
        blocksFromAnchor * config.blockDays
    )

    return formatSurvivorDateRange(start, config)
}

fun survivorDateRangeFromOffset(
    offset: Int,
    now: LocalDateTime = LocalDateTime.now(),
    config: SurvivorConfig = SurvivorConfigStore.current
): String {

    val start = config.anchorStart.plusDays(
        (blocksSinceSurvivorAnchor(now, config) + offset) *
                config.blockDays
    )

    return formatSurvivorDateRange(start, config)
}

fun nextSurvivorOffsetFor(
    rotation: SurvivorRotation,
    now: LocalDateTime,
    config: SurvivorConfig = SurvivorConfigStore.current
): Int {

    val currentIndex = currentSurvivorIndex(now, config)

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

fun previousSurvivorOffsetFor(
    rotation: SurvivorRotation,
    now: LocalDateTime,
    config: SurvivorConfig = SurvivorConfigStore.current
): Int {

    val currentIndex = currentSurvivorIndex(now, config)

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