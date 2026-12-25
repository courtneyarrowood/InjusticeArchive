package com.example.injusticearchive

import java.time.LocalDateTime
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf

data class PhantomZoneConfig(
    val anchorStatus: String,
    val anchorStart: LocalDateTime,
    val blockDays: Long
)

val localPhantomZoneConfig = PhantomZoneConfig(

    anchorStatus = "Active",

    anchorStart = LocalDateTime.of(
        2026, 7, 2, 18, 0
    ),

    blockDays = 14L
)

object PhantomZoneConfigStore {

    var current by mutableStateOf(localPhantomZoneConfig)
        private set

    fun update(config: PhantomZoneConfig) {
        current = config
    }
}