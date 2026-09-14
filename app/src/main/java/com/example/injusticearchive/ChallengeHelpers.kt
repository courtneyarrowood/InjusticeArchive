package com.example.injusticearchive

import java.time.LocalDateTime
import java.time.format.TextStyle
import java.time.temporal.ChronoUnit
import java.util.Locale


fun getCurrentChallenge(now: LocalDateTime): ChallengeEvent {
    val anchorIndex = 3
    val anchorStart = LocalDateTime.of(2026,6,18, 12,0)

    val hoursSinceAnchor = ChronoUnit.HOURS.between(anchorStart, now)

    val weeksSinceAnchor = hoursSinceAnchor / 168

    val currentIndex = (anchorIndex + weeksSinceAnchor).toInt() % challengeSchedule.size
    return challengeSchedule[currentIndex]
}

fun challengeDateRange(index: Int): String {
    val anchorIndex = 3
    val anchorStart = LocalDateTime.of(2026,6,18, 12,0)
    val weeksFromAnchor = index - anchorIndex
    val start = anchorStart.plusWeeks(weeksFromAnchor.toLong())
    val end = start.plusDays(7).minusMinutes(1)
    val startMonth = start.month.getDisplayName(TextStyle.FULL, Locale.US)
    val endMonth = end.month.getDisplayName(TextStyle.FULL, Locale.US)

    if (start.year == end.year) {
        return "${startMonth} ${start.dayOfMonth} - ${endMonth} ${end.dayOfMonth}, ${end.year}"
    } else {
        return "${startMonth} ${start.dayOfMonth} ${start.year} - ${endMonth} ${end.dayOfMonth}, ${end.year}"
    }
}

// Safe alternative to challengeDateRange(index) -- computes the date range
// from real elapsed time + a week offset, so it stays correct even after
// the schedule cycles back around (challengeDateRange does not).
fun challengeDateRangeFromOffset(offset: Int): String {
    val anchorStart = LocalDateTime.of(2026, 6, 18, 12, 0)
    val now = LocalDateTime.now()
    val hoursSinceAnchor = ChronoUnit.HOURS.between(anchorStart, now)
    val weeksSinceAnchor = hoursSinceAnchor / 168

    val start = anchorStart.plusWeeks(weeksSinceAnchor + offset)
    val end = start.plusDays(7).minusMinutes(1)
    val startMonth = start.month.getDisplayName(TextStyle.FULL, Locale.US)
    val endMonth = end.month.getDisplayName(TextStyle.FULL, Locale.US)

    return if (start.year == end.year) {
        "${startMonth} ${start.dayOfMonth} - ${endMonth} ${end.dayOfMonth}, ${end.year}"
    } else {
        "${startMonth} ${start.dayOfMonth} ${start.year} - ${endMonth} ${end.dayOfMonth}, ${end.year}"
    }
}

// Finds how many weeks from "now" a given character next appears as the
// Challenge Character, searching forward through the schedule (with proper
// wraparound) rather than assuming a fixed list position. Returns the week
// offset to pass into challengeDateRangeFromOffset(). If today's rotation
// IS that character, returns 0.
fun nextChallengeOffsetFor(character: CharacterCard, now: LocalDateTime): Int {
    val currentChallenge = getCurrentChallenge(now)
    val currentIndex = challengeSchedule.indexOf(currentChallenge)

    for (offset in 0 until challengeSchedule.size) {
        val candidateIndex = (currentIndex + offset) % challengeSchedule.size
        if (challengeSchedule[candidateIndex].character == character) {
            return offset
        }
    }
    return 0
}

// Like nextChallengeOffsetFor, but returns the next `count` week-offsets
// instead of just the first. Searches past a full cycle if needed, since a
// character that only appears once per lap through the schedule will have
// their second occurrence exactly challengeSchedule.size weeks after their
// first.
// Finds how many weeks from "now" a character's most recent PAST appearance
// was, searching backward through the schedule with proper wraparound.
// Returns a negative offset (e.g. -1 means "one week ago").
fun previousChallengeOffsetFor(character: CharacterCard, now: LocalDateTime): Int {
    val currentChallenge = getCurrentChallenge(now)
    val currentIndex = challengeSchedule.indexOf(currentChallenge)

    for (offset in 1..challengeSchedule.size) {
        val candidateIndex = ((currentIndex - offset) % challengeSchedule.size + challengeSchedule.size) % challengeSchedule.size
        if (challengeSchedule[candidateIndex].character == character) {
            return -offset
        }
    }
    return 0
}