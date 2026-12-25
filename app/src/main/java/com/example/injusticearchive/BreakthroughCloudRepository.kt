package com.example.injusticearchive

import android.util.Log
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ListenerRegistration
import com.google.firebase.firestore.MetadataChanges
import java.time.DayOfWeek
import java.time.LocalDateTime
import java.time.LocalTime

object BreakthroughCloudRepository {

    private val db = FirebaseFirestore.getInstance()

    private fun parseCharacters(value: Any?): List<String> {

        val entries = value as? List<*>
            ?: error("Missing character group")

        val characters = entries.map {
            it as? String ?: error("Invalid character name")
        }

        val knownCharacters = localGoldBreakthroughRotation
            .flatMap { it.characters }
            .toSet()

        require(characters.size == 3) {
            "Each Gold group must contain three characters"
        }

        require(characters.distinct().size == 3) {
            "Duplicate character within Gold group"
        }

        require(characters.all { it in knownCharacters }) {
            "Unknown Gold Breakthrough character"
        }

        return characters
    }

    fun observeConfiguration(
        onConfigReceived: (BreakthroughConfig) -> Unit
    ): ListenerRegistration {

        return db.collection("Schedules")
            .document("Breakthrough")
            .addSnapshotListener(MetadataChanges.INCLUDE) { document, failure ->

                if (failure != null) {
                    Log.e(
                        "BreakthroughCloud",
                        "Cloud configuration unavailable.",
                        failure
                    )
                    return@addSnapshotListener
                }

                if (document == null || !document.exists()) {
                    return@addSnapshotListener
                }

                try {

                    require(document.getLong("schemaVersion") == 1L)

                    val anchorCharacters = parseCharacters(
                        document.get("anchorCharacters")
                    )

                    val anchorStart = LocalDateTime.parse(
                        requireNotNull(
                            document.getString("anchorStart")
                        ) {
                            "Missing anchorStart"
                        }
                    )

                    require(anchorStart.dayOfWeek == DayOfWeek.FRIDAY)

                    require(anchorStart.toLocalTime() == LocalTime.MIDNIGHT)

                    val rawTiers = document.get("dailyTiers") as? Map<*, *>
                        ?: error("Missing dailyTiers")

                    val expectedDays = DayOfWeek.values()
                        .map { it.name }
                        .toSet()

                    require(rawTiers.keys == expectedDays)

                    val dailyTiers = DayOfWeek.values().associateWith { day ->

                        val tier = rawTiers[day.name] as? String
                            ?: error("Missing tier for ${day.name}")

                        when (day) {
                            DayOfWeek.FRIDAY,
                            DayOfWeek.SATURDAY,
                            DayOfWeek.SUNDAY -> require(tier == "Gold")

                            else -> require(
                                tier == "Bronze" || tier == "Silver"
                            )
                        }

                        tier
                    }

                    val entries = document.get("rotation") as? List<*>
                        ?: error("Missing rotation")

                    val rotation = entries.map { entry ->

                        val item = entry as? Map<*, *>
                            ?: error("Invalid Gold rotation entry")

                        GoldBreakthroughRotation(
                            characters = parseCharacters(
                                item["characters"]
                            )
                        )
                    }

                    require(rotation.isNotEmpty())

                    require(
                        rotation.map {
                            it.characters.toSet()
                        }.distinct().size == rotation.size
                    ) {
                        "Duplicate Gold rotation group"
                    }

                    require(
                        rotation.count {
                            it.characters.toSet() ==
                                    anchorCharacters.toSet()
                        } == 1
                    ) {
                        "Invalid Gold anchor group"
                    }

                    val config = BreakthroughConfig(
                        anchorCharacters = anchorCharacters,
                        anchorStart = anchorStart,
                        dailyTiers = dailyTiers,
                        rotation = rotation
                    )

                    onConfigReceived(config)

                    val source = if (document.metadata.isFromCache) {
                        "Cache"
                    } else {
                        "Firebase server"
                    }

                    Log.d(
                        "BreakthroughCloud",
                        "SUCCESS: ${rotation.size} Gold groups " +
                                "and ${dailyTiers.size} daily tiers " +
                                "loaded from $source"
                    )

                } catch (e: Exception) {
                    Log.e(
                        "BreakthroughCloud",
                        "Invalid cloud configuration. Keeping fallback.",
                        e
                    )
                }
            }
    }
}