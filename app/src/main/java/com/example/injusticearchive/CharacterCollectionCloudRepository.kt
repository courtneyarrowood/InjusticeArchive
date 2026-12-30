package com.example.injusticearchive

import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.DocumentReference
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.ListenerRegistration
import com.google.firebase.firestore.MetadataChanges
import com.google.android.gms.tasks.Task
import com.google.android.gms.tasks.Tasks

object CharacterCollectionCloudRepository {

    private val db = FirebaseFirestore.getInstance()

    private fun documentId(character: CharacterCard): String {
        return if (character.variant == null) {
            character.name
        } else {
            "${character.name} - ${character.variant}"
        }
    }

    private fun characterReference(
        uid: String,
        character: CharacterCard
    ): DocumentReference {

        return db.collection("Users")
            .document(uid)
            .collection("Collection")
            .document(character.tier.name)
            .collection("Characters")
            .document(documentId(character))
    }

    fun observeProgress(
        character: CharacterCard,
        onProgress: (CharacterCollectionProgress) -> Unit,
        onError: (String) -> Unit
    ): ListenerRegistration? {

        val uid = FirebaseAuth.getInstance().currentUser?.uid

        if (uid == null) {
            onError("User is not signed in.")
            return null
        }

        return characterReference(uid, character)
            .addSnapshotListener(MetadataChanges.INCLUDE) { snapshot, error ->

                if (error != null) {
                    onError(error.message ?: "Unable to load progress.")
                    return@addSnapshotListener
                }

                if (snapshot == null) {
                    return@addSnapshotListener
                }

                if (snapshot.metadata.isFromCache ||
                    snapshot.metadata.hasPendingWrites()
                ) {
                    return@addSnapshotListener
                }

                val data = snapshot.data

                val owned = data?.get("owned") as? Boolean
                val level = data?.get("level") as? Long
                val elite = data?.get("elite") as? String
                val breakthroughs = data?.get("breakthroughs") as? Long

                if (owned == null ||
                    level == null ||
                    level !in 1L..60L ||
                    elite == null ||
                    breakthroughs == null ||
                    breakthroughs !in 0L..3L
                ) {
                    onError("Missing or invalid character progress.")
                    return@addSnapshotListener
                }

                onProgress(
                    CharacterCollectionProgress(
                        owned = owned,
                        level = level.toInt(),
                        elite = elite,
                        breakthroughs = breakthroughs.toInt()
                    )
                )
            }
    }
    fun updateOwned(
        character: CharacterCard,
        owned: Boolean
    ): Task<Void> {

        val uid = FirebaseAuth.getInstance().currentUser?.uid
            ?: return Tasks.forException(
                IllegalStateException("User is not signed in.")
            )

        return characterReference(uid, character)
            .update("owned", owned)
    }
    fun updateLevel(
        character: CharacterCard,
        newLevel: Int
    ): Task<Int> {

        val uid = FirebaseAuth.getInstance().currentUser?.uid
            ?: return Tasks.forException(
                IllegalStateException("User is not signed in.")
            )

        val reference = characterReference(uid, character)

        return db.runTransaction { transaction ->

            val snapshot = transaction.get(reference)

            check(snapshot.exists()) {
                "Character document not found."
            }

            check(snapshot.getBoolean("owned") == true) {
                "Character is not owned."
            }

            val currentLevel = snapshot.getLong("level")?.toInt()
                ?: error("Missing character level.")

            val breakthroughs = snapshot.getLong("breakthroughs")?.toInt()
                ?: error("Missing breakthrough count.")

            val elite = snapshot.getString("elite")
                ?: error("Missing elite rank.")

            val advancedUnlocked = character.tier == Tier.Metal ||
                    (currentLevel >= 50 && breakthroughs >= 3)

            val maxLevel = if (advancedUnlocked) 60 else 50

            require(newLevel in 1..maxLevel) {
                "Level must be between 1 and $maxLevel."
            }

            val changes = mutableMapOf<String, Any>(
                "level" to newLevel
            )

            val stillUnlocked = character.tier == Tier.Metal ||
                    (newLevel >= 50 && breakthroughs >= 3)

            if (!stillUnlocked &&
                elite in listOf("Elite VIII", "Elite IX", "Elite X")
            ) {
                changes["elite"] = "Elite VII"
            }

            transaction.update(reference, changes)

            newLevel
        }
    }
    fun updateElite(
        character: CharacterCard,
        elite: String
    ): Task<String> {
        return changeElite(character, elite)
    }

    fun promoteCharacter(
        character: CharacterCard
    ): Task<String> {
        return changeElite(character, null)
    }

    private fun changeElite(
        character: CharacterCard,
        requestedElite: String?
    ): Task<String> {

        val uid = FirebaseAuth.getInstance().currentUser?.uid
            ?: return Tasks.forException(
                IllegalStateException("User is not signed in.")
            )

        val reference = characterReference(uid, character)

        val eliteRanks = listOf(
            "Normal",
            "Elite I",
            "Elite II",
            "Elite III",
            "Elite IV",
            "Elite V",
            "Elite VI",
            "Elite VII",
            "Elite VIII",
            "Elite IX",
            "Elite X"
        )

        return db.runTransaction { transaction ->

            val snapshot = transaction.get(reference)

            check(snapshot.exists()) {
                "Character document not found."
            }

            check(snapshot.getBoolean("owned") == true) {
                "Character is not owned."
            }

            val level = snapshot.getLong("level")?.toInt()
                ?: error("Missing character level.")

            val breakthroughs = snapshot.getLong("breakthroughs")?.toInt()
                ?: error("Missing breakthrough count.")

            val currentElite = snapshot.getString("elite")
                ?: error("Missing elite rank.")

            val advancedUnlocked = character.tier == Tier.Metal ||
                    (level >= 50 && breakthroughs >= 3)

            val availableRanks = if (advancedUnlocked) {
                eliteRanks
            } else {
                eliteRanks.take(8)
            }

            val newElite = if (requestedElite != null) {

                require(requestedElite in availableRanks) {
                    "That elite rank is not unlocked."
                }

                requestedElite

            } else {

                val currentIndex = availableRanks.indexOf(currentElite)

                check(currentIndex >= 0) {
                    "Invalid current elite rank."
                }

                check(currentIndex < availableRanks.lastIndex) {
                    "Maximum elite rank reached."
                }

                availableRanks[currentIndex + 1]
            }

            transaction.update(reference, "elite", newElite)

            newElite
        }
    }
}