package com.example.injusticearchive

import android.util.Log
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ListenerRegistration
import com.google.firebase.firestore.MetadataChanges
import java.time.LocalDateTime

object OnlineBattleCloudRepository {

    private val db = FirebaseFirestore.getInstance()

    fun observeConfiguration(
        onConfigReceived: (OnlineBattleConfig) -> Unit
    ): ListenerRegistration {

        return db.collection("Schedules")
            .document("OnlineBattle")
            .addSnapshotListener(MetadataChanges.INCLUDE) { document, error ->

                if (error != null) {
                    Log.e(
                        "OnlineBattleCloud",
                        "Cloud configuration unavailable.",
                        error
                    )
                    return@addSnapshotListener
                }

                if (document == null || !document.exists()) {
                    return@addSnapshotListener
                }

                try {

                    require(document.getLong("schemaVersion") == 1L)

                    val anchorReward = requireNotNull(
                        document.getString("anchorReward")
                    )

                    val occurrence = requireNotNull(
                        document.getLong("anchorOccurrence")
                    )

                    require(occurrence in 1L..Int.MAX_VALUE.toLong())

                    val anchorOccurrence = occurrence.toInt()

                    val anchorStart = LocalDateTime.parse(
                        requireNotNull(
                            document.getString("anchorStart")
                        )
                    )

                    val entries = document.get("rotation") as? List<*>
                        ?: error("Missing rotation")

                    val rewardsByName = localOnlineBattleSchedule
                        .associateBy { it.reward }

                    val rotation = entries.map { entry ->

                        val reward = entry as? String
                            ?: error("Invalid reward entry")

                        requireNotNull(rewardsByName[reward]) {
                            "Unknown reward: $reward"
                        }
                    }

                    require(rotation.isNotEmpty())

                    require(
                        rotation.count {
                            it.reward == anchorReward
                        } >= anchorOccurrence
                    )

                    val config = OnlineBattleConfig(
                        anchorReward = anchorReward,
                        anchorOccurrence = anchorOccurrence,
                        anchorStart = anchorStart,
                        rotation = rotation
                    )

                    onConfigReceived(config)

                    val source = if (document.metadata.isFromCache) {
                        "Cache"
                    } else {
                        "Firebase server"
                    }

                    Log.d(
                        "OnlineBattleCloud",
                        "SUCCESS: ${rotation.size} rewards loaded from $source"
                    )

                } catch (e: Exception) {
                    Log.e(
                        "OnlineBattleCloud",
                        "Invalid cloud configuration. Keeping fallback.",
                        e
                    )
                }
            }
    }
}