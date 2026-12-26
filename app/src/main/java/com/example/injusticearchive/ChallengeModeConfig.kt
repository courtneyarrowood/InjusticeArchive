package com.example.injusticearchive

import java.time.LocalDateTime
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf

data class ChallengeConfig(
    val anchorName: String,
    val anchorVariant: String?,
    val anchorStart: LocalDateTime,
    val rotation: List<ChallengeEvent>
)

val localChallengeConfig = ChallengeConfig(
    anchorName = "Deadshot",
    anchorVariant = "Suicide Squad",
    anchorStart = LocalDateTime.of(2026, 12, 17, 12, 0),
    rotation = localChallengeSchedule
)

object ChallengeConfigStore {

    var current by mutableStateOf(localChallengeConfig)
        private set

    fun update(config: ChallengeConfig) {
        current = config
    }
}