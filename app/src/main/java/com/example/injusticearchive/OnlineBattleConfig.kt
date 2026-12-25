package com.example.injusticearchive

import java.time.LocalDateTime
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf

data class OnlineBattleConfig(
    val anchorReward: String,
    val anchorOccurrence: Int,
    val anchorStart: LocalDateTime,
    val rotation: List<OnlineBattleRotation>
)

val localOnlineBattleConfig = OnlineBattleConfig(
    anchorReward = "The Master's Arms",
    anchorOccurrence = 1,
    anchorStart = LocalDateTime.of(2026, 6, 24, 18, 0),
    rotation = localOnlineBattleSchedule
)

object OnlineBattleConfigStore {

    var current by mutableStateOf(localOnlineBattleConfig)
        private set

    fun update(config: OnlineBattleConfig) {
        current = config
    }
}