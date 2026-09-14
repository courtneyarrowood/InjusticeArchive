package com.example.injusticearchive

import java.time.LocalDateTime
import java.time.format.TextStyle
import java.time.temporal.ChronoUnit
import java.util.Locale


fun getCurrentSurvivor(now: LocalDateTime): SurvivorRotation {
    val anchorIndex = 0
    val anchorStart = LocalDateTime.of(2026, 6, 24, 18, 0)

    val hoursSinceAnchor = ChronoUnit.HOURS.between(anchorStart, now)
    val weeksSinceAnchor = hoursSinceAnchor / 336

    val currentIndex = (anchorIndex + weeksSinceAnchor).toInt() % survivorSchedule.size

    return survivorSchedule[currentIndex]

}

// Searches forward through the survivor schedule (with wraparound, each
// step = one 2-week block) for the next time this exact set comes up.
// Returns the block offset to pass into survivorDateRangeFromOffset().
// 0 means the current block.
fun nextSurvivorOffsetFor(rotation: SurvivorRotation, now: LocalDateTime): Int {
    val currentRotation = getCurrentSurvivor(now)
    val currentIndex = survivorSchedule.indexOf(currentRotation)

    for (offset in 0 until survivorSchedule.size) {
        val candidateIndex = (currentIndex + offset) % survivorSchedule.size
        if (survivorSchedule[candidateIndex] == rotation) {
            return offset
        }
    }
    return 0
}

// Same idea, searching backward for this set's most recent past block.
// Returns a negative offset (e.g. -1 means "the block before this one").
fun previousSurvivorOffsetFor(rotation: SurvivorRotation, now: LocalDateTime): Int {
    val currentRotation = getCurrentSurvivor(now)
    val currentIndex = survivorSchedule.indexOf(currentRotation)

    for (offset in 1..survivorSchedule.size) {
        val candidateIndex = ((currentIndex - offset) % survivorSchedule.size + survivorSchedule.size) % survivorSchedule.size
        if (survivorSchedule[candidateIndex] == rotation) {
            return -offset
        }
    }
    return 0
}

fun survivorDateRange(index: Int): String {
    val anchorIndex = 0
    val anchorStart = LocalDateTime.of(2026,6,24, 18,0)
    val weeksFromAnchor = index - anchorIndex
    val start = anchorStart.plusWeeks((weeksFromAnchor * 2).toLong())
    val end = start.plusDays(14).minusMinutes(1)
    val startMonth = start.month.getDisplayName(TextStyle.FULL, Locale.US)
    val endMonth = end.month.getDisplayName(TextStyle.FULL, Locale.US)

    if (start.year == end.year) {
        return "${startMonth} ${start.dayOfMonth} - ${endMonth} ${end.dayOfMonth}, ${end.year}"
    } else {
        return "${startMonth} ${start.dayOfMonth} ${start.year} - ${endMonth} ${end.dayOfMonth}, ${end.year}"
    }
}