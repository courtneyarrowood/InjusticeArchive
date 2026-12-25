package com.example.injusticearchive

import android.util.Log
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ListenerRegistration
import com.google.firebase.firestore.MetadataChanges

object SignInBonusCloudRepository {

    private val db = FirebaseFirestore.getInstance()

    fun observeConfiguration(
        onConfigReceived: (SignInBonusConfig) -> Unit
    ): ListenerRegistration {

        return db.collection("Schedules")
            .document("SignInBonus")
            .addSnapshotListener(MetadataChanges.INCLUDE) { document, error ->

                if (error != null) {
                    Log.e(
                        "SignInBonusCloud",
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

                    val totalDays = requireNotNull(
                        document.getLong("totalDays")
                    )

                    require(totalDays in 1L..Int.MAX_VALUE.toLong())

                    val entries =
                        document.get("currencyCycle") as? List<*>
                            ?: error("Missing currency cycle")

                    val currencyCycle = entries.map { entry ->

                        val item = entry as? Map<*, *>
                            ?: error("Invalid currency entry")

                        val currencyName = item["currency"] as? String
                            ?: error("Missing currency")

                        val amountText = item["amountText"] as? String
                            ?: error("Missing reward amount")

                        val currency = SignInCurrency.valueOf(currencyName)

                        currency to amountText
                    }

                    val config = SignInBonusConfig(
                        totalDays = totalDays.toInt(),
                        currencyCycle = currencyCycle
                    )

                    onConfigReceived(config)

                    val source = if (document.metadata.isFromCache) {
                        "local cache"
                    } else {
                        "Firebase server"
                    }

                    Log.d(
                        "SignInBonusCloud",
                        "SUCCESS: ${config.totalDays} days and " +
                                "${config.currencyCycle.size} currency rewards " +
                                "loaded from $source"
                    )

                } catch (e: Exception) {
                    Log.e(
                        "SignInBonusCloud",
                        "Invalid cloud configuration. Keeping fallback.",
                        e
                    )
                }
            }
    }
}