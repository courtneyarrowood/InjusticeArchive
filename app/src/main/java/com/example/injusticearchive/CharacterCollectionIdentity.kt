package com.example.injusticearchive

fun CharacterCard.collectionId(): String {
    return "${variant ?: "Prime"}_${name}"
}