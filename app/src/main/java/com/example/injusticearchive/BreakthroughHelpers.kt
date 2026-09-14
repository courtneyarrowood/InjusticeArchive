package com.example.injusticearchive

import java.time.DayOfWeek
import java.time.LocalDateTime
import java.time.format.TextStyle
import java.time.temporal.ChronoUnit
import java.util.Locale


fun getTodayBreakthroughTier(now: LocalDateTime): String {
    val day = now.dayOfWeek
    return when (day) {
        DayOfWeek.MONDAY, DayOfWeek.WEDNESDAY -> "Bronze"
        DayOfWeek.TUESDAY, DayOfWeek.THURSDAY -> "Silver"
        DayOfWeek.FRIDAY, DayOfWeek.SATURDAY, DayOfWeek.SUNDAY -> "Gold"
    }
}

fun getBreakthroughGoldLabel(now: LocalDateTime): String {
    val day = now.dayOfWeek
    return when (day) {
        DayOfWeek.MONDAY,
        DayOfWeek.TUESDAY,
        DayOfWeek.WEDNESDAY,
        DayOfWeek.THURSDAY -> "Next Gold Rotation"

        DayOfWeek.FRIDAY,
        DayOfWeek.SATURDAY,
        DayOfWeek.SUNDAY -> "Current Gold Rotation"
    }
}

fun getDisplayGoldBreakthrough(now: LocalDateTime): GoldBreakthroughRotation {
    val day = now.dayOfWeek
    val currentGoldRotation = getCurrentGoldBreakthrough(now)
    val currentIndex = goldBreakthroughRotation.indexOf(currentGoldRotation)

    val nextIndex = (currentIndex + 1)  % goldBreakthroughRotation.size

    return when (day) {
        DayOfWeek.MONDAY,
        DayOfWeek.TUESDAY,
        DayOfWeek.WEDNESDAY,
        DayOfWeek.THURSDAY -> goldBreakthroughRotation[nextIndex]

        DayOfWeek.FRIDAY,
        DayOfWeek.SATURDAY,
        DayOfWeek.SUNDAY -> currentGoldRotation
    }
}

fun getCurrentGoldBreakthrough(now: LocalDateTime): GoldBreakthroughRotation {
    val anchorIndex = 2
    val anchorStart = LocalDateTime.of(2026,6,26,0,0)

    val hoursSinceAnchor = ChronoUnit.HOURS.between(anchorStart, now)
    val weeksSinceAnchor = hoursSinceAnchor / 168

    val currentIndex = (anchorIndex + weeksSinceAnchor).toInt() % goldBreakthroughRotation.size

    return goldBreakthroughRotation[currentIndex]

}

// Gold rotations run Friday through Sunday (3 days), not a full week --
// this returns that 3-day window for "now" + a week offset, computed from
// real elapsed time so it stays correct even after the schedule cycles.
fun goldRotationDateRangeFromOffset(offset: Int): String {
    val anchorStart = LocalDateTime.of(2026, 6, 26, 0, 0)
    val now = LocalDateTime.now()
    val hoursSinceAnchor = ChronoUnit.HOURS.between(anchorStart, now)
    val weeksSinceAnchor = hoursSinceAnchor / 168

    val start = anchorStart.plusWeeks(weeksSinceAnchor + offset)
    val end = start.plusDays(2)
    val startMonth = start.month.getDisplayName(TextStyle.FULL, Locale.US)
    val endMonth = end.month.getDisplayName(TextStyle.FULL, Locale.US)

    return if (start.year == end.year) {
        "${startMonth} ${start.dayOfMonth} - ${endMonth} ${end.dayOfMonth}, ${end.year}"
    } else {
        "${startMonth} ${start.dayOfMonth} ${start.year} - ${endMonth} ${end.dayOfMonth}, ${end.year}"
    }
}

// Searches forward through the gold rotation list (with wraparound) for the
// next time this exact trio comes up. Returns the week offset to pass into
// goldRotationDateRangeFromOffset(). 0 means this weekend.
fun nextGoldRotationOffsetFor(rotation: GoldBreakthroughRotation, now: LocalDateTime): Int {
    val currentRotation = getCurrentGoldBreakthrough(now)
    val currentIndex = goldBreakthroughRotation.indexOf(currentRotation)

    for (offset in 0 until goldBreakthroughRotation.size) {
        val candidateIndex = (currentIndex + offset) % goldBreakthroughRotation.size
        if (goldBreakthroughRotation[candidateIndex] == rotation) {
            return offset
        }
    }
    return 0
}

// Same idea, searching backward for this trio's most recent past weekend.
// Returns a negative offset (e.g. -1 means "last weekend").
fun previousGoldRotationOffsetFor(rotation: GoldBreakthroughRotation, now: LocalDateTime): Int {
    val currentRotation = getCurrentGoldBreakthrough(now)
    val currentIndex = goldBreakthroughRotation.indexOf(currentRotation)

    for (offset in 1..goldBreakthroughRotation.size) {
        val candidateIndex = ((currentIndex - offset) % goldBreakthroughRotation.size + goldBreakthroughRotation.size) % goldBreakthroughRotation.size
        if (goldBreakthroughRotation[candidateIndex] == rotation) {
            return -offset
        }
    }
    return 0
}