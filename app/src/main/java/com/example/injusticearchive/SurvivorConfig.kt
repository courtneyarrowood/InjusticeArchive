package com.example.injusticearchive

import java.time.LocalDateTime
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf

data class SurvivorConfig(
    val anchorGearSet: String,
    val anchorStart: LocalDateTime,
    val blockDays: Long,
    val rotation: List<SurvivorRotation>
)

val localSurvivorConfig = SurvivorConfig(

    anchorGearSet = "4th World",

    anchorStart = LocalDateTime.of(
        2026, 6, 24, 18, 0
    ),

    blockDays = 14L,

    rotation = localSurvivorSchedule
)

object SurvivorConfigStore {

    var current by mutableStateOf(localSurvivorConfig)
        private set

    fun update(config: SurvivorConfig) {
        current = config
    }
}