package com.example.injusticearchive

import java.time.DayOfWeek
import java.time.LocalDateTime
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf

data class BreakthroughConfig(
    val anchorCharacters: List<String>,
    val anchorStart: LocalDateTime,
    val dailyTiers: Map<DayOfWeek, String>,
    val rotation: List<GoldBreakthroughRotation>
)

val localBreakthroughConfig = BreakthroughConfig(

    anchorCharacters = listOf(
        "Green Lantern",
        "Hawkgirl",
        "Lobo"
    ),

    anchorStart = LocalDateTime.of(2026, 6, 26, 0, 0),

    dailyTiers = mapOf(
        DayOfWeek.MONDAY to "Bronze",
        DayOfWeek.TUESDAY to "Silver",
        DayOfWeek.WEDNESDAY to "Bronze",
        DayOfWeek.THURSDAY to "Silver",
        DayOfWeek.FRIDAY to "Gold",
        DayOfWeek.SATURDAY to "Gold",
        DayOfWeek.SUNDAY to "Gold"
    ),

    rotation = localGoldBreakthroughRotation
)

object BreakthroughConfigStore {

    var current by mutableStateOf(localBreakthroughConfig)
        private set

    fun update(config: BreakthroughConfig) {
        current = config
    }
}