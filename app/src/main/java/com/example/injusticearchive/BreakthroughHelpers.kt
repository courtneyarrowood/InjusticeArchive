package com.example.injusticearchive

import java.time.Duration
import java.time.LocalDateTime
import java.time.format.TextStyle
import java.util.Locale

private fun goldAnchorIndex(
    config: BreakthroughConfig
): Int {

    val matchingIndices = config.rotation.indices.filter {
        config.rotation[it].characters.toSet() ==
                config.anchorCharacters.toSet()
    }

    require(matchingIndices.size == 1) {
        "Invalid or ambiguous Gold Breakthrough anchor"
    }

    return matchingIndices.first()
}

private fun weeksSinceGoldAnchor(
    now: LocalDateTime,
    config: BreakthroughConfig
): Long {
    return Math.floorDiv(
        Duration.between(config.anchorStart, now).seconds,
        604_800L
    )
}

private fun currentGoldRotationIndex(
    now: LocalDateTime,
    config: BreakthroughConfig
): Int {
    return Math.floorMod(
        goldAnchorIndex(config) +
                weeksSinceGoldAnchor(now, config),
        config.rotation.size.toLong()
    ).toInt()
}

fun getTodayBreakthroughTier(
    now: LocalDateTime,
    config: BreakthroughConfig = BreakthroughConfigStore.current
): String {
    return config.dailyTiers.getValue(now.dayOfWeek)
}

fun getBreakthroughGoldLabel(
    now: LocalDateTime,
    config: BreakthroughConfig = BreakthroughConfigStore.current
): String {
    return if (getTodayBreakthroughTier(now, config) == "Gold") {
        "Current Gold Rotation"
    } else {
        "Next Gold Rotation"
    }
}

fun getCurrentGoldBreakthrough(
    now: LocalDateTime,
    config: BreakthroughConfig = BreakthroughConfigStore.current
): GoldBreakthroughRotation {
    return config.rotation[
        currentGoldRotationIndex(now, config)
    ]
}

fun getDisplayGoldBreakthrough(
    now: LocalDateTime,
    config: BreakthroughConfig = BreakthroughConfigStore.current
): GoldBreakthroughRotation {

    val currentIndex = currentGoldRotationIndex(now, config)

    val displayIndex =
        if (getTodayBreakthroughTier(now, config) == "Gold") {
            currentIndex
        } else {
            Math.floorMod(
                currentIndex + 1,
                config.rotation.size
            )
        }

    return config.rotation[displayIndex]
}

private fun formatGoldDateRange(
    start: LocalDateTime
): String {

    val end = start.plusDays(2)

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

fun goldRotationDateRangeFromOffset(
    offset: Int,
    now: LocalDateTime = LocalDateTime.now(),
    config: BreakthroughConfig = BreakthroughConfigStore.current
): String {

    val start = config.anchorStart.plusWeeks(
        weeksSinceGoldAnchor(now, config) + offset
    )

    return formatGoldDateRange(start)
}

fun nextGoldRotationOffsetFor(
    rotation: GoldBreakthroughRotation,
    now: LocalDateTime,
    config: BreakthroughConfig = BreakthroughConfigStore.current
): Int {

    val currentIndex = currentGoldRotationIndex(now, config)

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

fun previousGoldRotationOffsetFor(
    rotation: GoldBreakthroughRotation,
    now: LocalDateTime,
    config: BreakthroughConfig = BreakthroughConfigStore.current
): Int {

    val currentIndex = currentGoldRotationIndex(now, config)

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