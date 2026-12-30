package com.example.injusticearchive

import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.DocumentReference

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
}