package com.example.injusticearchive

import android.util.Log
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ListenerRegistration
import com.google.firebase.firestore.MetadataChanges
import java.time.LocalDateTime

object SurvivorCloudRepository {

    private val db = FirebaseFirestore.getInstance()

    fun observeConfiguration(
        onConfigReceived: (SurvivorConfig) -> Unit
    ): ListenerRegistration {

        return db.collection("Schedules")
            .document("Survivor")
            .addSnapshotListener(MetadataChanges.INCLUDE) { document, failure ->

                if (failure != null) {
                    Log.e(
                        "SurvivorCloud",
                        "Cloud configuration unavailable.",
                        failure
                    )
                    return@addSnapshotListener
                }

                if (document == null || !document.exists()) {
                    return@addSnapshotListener
                }

                try {

                    require(document.getLong("schemaVersion") == 1L) {
                        "Unsupported schema version"
                    }

                    val anchorGearSet = requireNotNull(
                        document.getString("anchorGearSet")
                    ) {
                        "Missing anchorGearSet"
                    }

                    val anchorStart = LocalDateTime.parse(
                        requireNotNull(
                            document.getString("anchorStart")
                        ) {
                            "Missing anchorStart"
                        }
                    )

                    val blockDays = requireNotNull(
                        document.getLong("blockDays")
                    ) {
                        "Missing blockDays"
                    }

                    require(blockDays in 1L..365L) {
                        "Invalid Survivor block duration"
                    }

                    val entries = document.get("rotation") as? List<*>
                        ?: error("Missing rotation")

                    val gearSetsByName = localSurvivorSchedule
                        .associateBy { it.gearSet }

                    val rotation = entries.map { entry ->

                        val gearSet = entry as? String
                            ?: error("Invalid gear set entry")

                        requireNotNull(gearSetsByName[gearSet]) {
                            "Unknown gear set: $gearSet"
                        }
                    }

                    require(rotation.isNotEmpty())

                    require(
                        rotation.map {
                            it.gearSet
                        }.distinct().size == rotation.size
                    ) {
                        "Duplicate Survivor gear set"
                    }

                    require(
                        rotation.count {
                            it.gearSet == anchorGearSet
                        } == 1
                    ) {
                        "Invalid Survivor anchor"
                    }

                    val config = SurvivorConfig(
                        anchorGearSet = anchorGearSet,
                        anchorStart = anchorStart,
                        blockDays = blockDays,
                        rotation = rotation
                    )

                    onConfigReceived(config)

                    val source = if (document.metadata.isFromCache) {
                        "Cache"
                    } else {
                        "Firebase server"
                    }

                    Log.d(
                        "SurvivorCloud",
                        "SUCCESS: ${rotation.size} gear sets " +
                                "loaded from $source"
                    )

                } catch (e: Exception) {
                    Log.e(
                        "SurvivorCloud",
                        "Invalid cloud configuration. Keeping fallback.",
                        e
                    )
                }
            }
    }
}