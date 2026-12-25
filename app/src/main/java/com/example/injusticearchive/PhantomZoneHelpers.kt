package com.example.injusticearchive

import java.time.Duration
import java.time.LocalDateTime
import java.time.format.TextStyle
import java.util.Locale

private fun phantomZoneAnchorIndex(
    config: PhantomZoneConfig
): Int {

    val index = phantomZoneSchedule.indexOfFirst {
        it.status == config.anchorStatus
    }

    require(index >= 0) {
        "Invalid Phantom Zone anchor status"
    }

    return index
}

private fun blocksSincePhantomZoneAnchor(
    now: LocalDateTime,
    config: PhantomZoneConfig
): Long {

    require(config.blockDays in 1L..365L) {
        "Invalid Phantom Zone block duration"
    }

    val blockSeconds = config.blockDays * 86_400L

    return Math.floorDiv(
        Duration.between(config.anchorStart, now).seconds,
        blockSeconds
    )
}

private fun currentPhantomZoneIndex(
    now: LocalDateTime,
    config: PhantomZoneConfig
): Int {
    return Math.floorMod(
        phantomZoneAnchorIndex(config) +
                blocksSincePhantomZoneAnchor(now, config),
        phantomZoneSchedule.size.toLong()
    ).toInt()
}

fun getCurrentPhantomZone(
    now: LocalDateTime,
    config: PhantomZoneConfig = PhantomZoneConfigStore.current
): PhantomZoneRotation {
    return phantomZoneSchedule[
        currentPhantomZoneIndex(now, config)
    ]
}

private fun formatPhantomZoneDateRange(
    start: LocalDateTime,
    config: PhantomZoneConfig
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

fun phantomZoneDateRange(
    index: Int,
    config: PhantomZoneConfig = PhantomZoneConfigStore.current
): String {

    val blocksFromAnchor =
        index - phantomZoneAnchorIndex(config)

    val start = config.anchorStart.plusDays(
        blocksFromAnchor * config.blockDays
    )

    return formatPhantomZoneDateRange(start, config)
}

fun phantomZoneDateRangeFromOffset(
    offset: Int,
    now: LocalDateTime = LocalDateTime.now(),
    config: PhantomZoneConfig = PhantomZoneConfigStore.current
): String {

    val start = config.anchorStart.plusDays(
        (blocksSincePhantomZoneAnchor(now, config) + offset) *
                config.blockDays
    )

    return formatPhantomZoneDateRange(start, config)
}

fun nextPhantomZoneOffsetFor(
    rotation: PhantomZoneRotation,
    now: LocalDateTime,
    config: PhantomZoneConfig = PhantomZoneConfigStore.current
): Int {

    val currentIndex = currentPhantomZoneIndex(now, config)

    for (offset in 0 until phantomZoneSchedule.size) {

        val candidateIndex = Math.floorMod(
            currentIndex + offset,
            phantomZoneSchedule.size
        )

        if (phantomZoneSchedule[candidateIndex] == rotation) {
            return offset
        }
    }

    return 0
}

fun previousPhantomZoneOffsetFor(
    rotation: PhantomZoneRotation,
    now: LocalDateTime,
    config: PhantomZoneConfig = PhantomZoneConfigStore.current
): Int {

    val currentIndex = currentPhantomZoneIndex(now, config)

    for (offset in 1..phantomZoneSchedule.size) {

        val candidateIndex = Math.floorMod(
            currentIndex - offset,
            phantomZoneSchedule.size
        )

        if (phantomZoneSchedule[candidateIndex] == rotation) {
            return -offset
        }
    }

    return 0
}