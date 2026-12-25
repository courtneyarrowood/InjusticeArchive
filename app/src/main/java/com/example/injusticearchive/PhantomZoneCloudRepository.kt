package com.example.injusticearchive

import android.util.Log
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ListenerRegistration
import com.google.firebase.firestore.MetadataChanges
import java.time.LocalDateTime

object PhantomZoneCloudRepository {

    private val db = FirebaseFirestore.getInstance()

    fun observeConfiguration(
        onConfigReceived: (PhantomZoneConfig) -> Unit
    ): ListenerRegistration {

        return db.collection("Schedules")
            .document("PhantomZone")
            .addSnapshotListener(MetadataChanges.INCLUDE) { document, failure ->

                if (failure != null) {
                    Log.e(
                        "PhantomZoneCloud",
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

                    val anchorStatus = requireNotNull(
                        document.getString("anchorStatus")
                    ) {
                        "Missing anchorStatus"
                    }

                    require(
                        anchorStatus == "Active" ||
                                anchorStatus == "Inactive"
                    ) {
                        "Invalid anchor status"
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
                        "Invalid block duration"
                    }

                    val config = PhantomZoneConfig(
                        anchorStatus = anchorStatus,
                        anchorStart = anchorStart,
                        blockDays = blockDays
                    )

                    onConfigReceived(config)

                    val source = if (document.metadata.isFromCache) {
                        "Cache"
                    } else {
                        "Firebase server"
                    }

                    Log.d(
                        "PhantomZoneCloud",
                        "SUCCESS: $blockDays-day Phantom Zone " +
                                "configuration loaded from $source"
                    )

                } catch (e: Exception) {
                    Log.e(
                        "PhantomZoneCloud",
                        "Invalid cloud configuration. Keeping fallback.",
                        e
                    )
                }
            }
    }
}