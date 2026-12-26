package com.example.injusticearchive

import android.util.Log
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ListenerRegistration
import com.google.firebase.firestore.MetadataChanges
import java.time.LocalDateTime

object ChallengeCloudRepository {

    private val db = FirebaseFirestore.getInstance()

    fun observeConfiguration(
        onConfigReceived: (ChallengeConfig) -> Unit,
        onStatus: (String) -> Unit
    ): ListenerRegistration {

        return db.collection("Schedules")
            .document("CharacterChallenge")
            .addSnapshotListener(MetadataChanges.INCLUDE) { document, failure ->

                if (failure != null) {
                    onStatus("Firebase error: ${failure.message}")
                    return@addSnapshotListener
                }

                if (document == null || !document.exists()) {
                    onStatus("Challenge document unavailable.")
                    return@addSnapshotListener
                }

                try {

                    require(document.getLong("schemaVersion") == 1L) {
                        "Incorrect schemaVersion"
                    }

                    val anchorName =
                        requireNotNull(document.getString("anchorName")) {
                            "Missing anchorName"
                        }

                    require(document.contains("anchorVariant")) {
                        "Missing anchorVariant"
                    }

                    val anchorVariant =
                        document.getString("anchorVariant")

                    val anchorStart = LocalDateTime.parse(
                        requireNotNull(document.getString("anchorStart")) {
                            "Missing anchorStart"
                        }
                    )

                    val entries =
                        document.get("rotation") as? List<*>
                            ?: error("Missing rotation array")

                    val rotation = entries.mapIndexed { index, entry ->

                        val item = entry as? Map<*, *>
                            ?: error("Invalid entry at index $index")

                        val name = item["name"] as? String
                            ?: error("Missing name at index $index")

                        require(item.containsKey("variant")) {
                            "Missing variant for $name"
                        }

                        val rawVariant = item["variant"]

                        require(rawVariant == null || rawVariant is String) {
                            "Invalid variant for $name"
                        }

                        val variant = rawVariant as String?

                        val gear = item["gear"] as? String
                            ?: error("Missing gear for $variant $name")

                        require(gear.isNotBlank()) {
                            "Empty gear for $variant $name"
                        }

                        val character = findCharacter(name, variant)

                        require(
                            character.name == name &&
                                    character.variant == variant
                        ) {
                            "Character not matched: $variant $name"
                        }

                        ChallengeEvent(character, gear)
                    }

                    require(rotation.isNotEmpty()) {
                        "Rotation is empty"
                    }

                    require(
                        rotation.map {
                            it.character.name to it.character.variant
                        }.distinct().size == rotation.size
                    ) {
                        "Duplicate characters found"
                    }

                    require(
                        rotation.count {
                            it.character.name == anchorName &&
                                    it.character.variant == anchorVariant
                        } == 1
                    ) {
                        "Anchor character not found exactly once"
                    }

                    val config = ChallengeConfig(
                        anchorName = anchorName,
                        anchorVariant = anchorVariant,
                        anchorStart = anchorStart,
                        rotation = rotation
                    )

                    onConfigReceived(config)

                    val source = if (document.metadata.isFromCache) {
                        "Cache"
                    } else {
                        "Firebase server"
                    }

                    onStatus(
                        "SUCCESS: ${rotation.size} characters loaded from $source"
                    )

                } catch (e: Exception) {

                    onStatus("Validation error: ${e.message}")

                    Log.e(
                        "ChallengeCloud",
                        "Invalid cloud configuration.",
                        e
                    )
                }
            }
    }
}