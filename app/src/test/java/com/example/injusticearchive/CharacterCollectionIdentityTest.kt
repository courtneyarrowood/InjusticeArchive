package com.example.injusticearchive

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class CharacterCollectionIdentityTest {

    @Test
    fun all144CharactersHaveCollectionIds() {
        assertEquals(144, allCharacters.size)

        assertTrue(
            allCharacters.all {
                it.collectionId().isNotBlank()
            }
        )
    }

    @Test
    fun allCollectionIdsAreUnique() {
        val ids = allCharacters.map {
            it.collectionId()
        }

        assertEquals(
            ids.size,
            ids.distinct().size
        )
    }

    @Test
    fun primeCharacterIdIsCorrect() {
        val character = findCharacter("Raven", null)

        assertEquals(
            "Prime_Raven",
            character.collectionId()
        )
    }

    @Test
    fun variantCharacterIdIsCorrect() {
        val character = findCharacter(
            "Harley Quinn",
            "Suicide Squad"
        )

        assertEquals(
            "Suicide Squad_Harley Quinn",
            character.collectionId()
        )
    }

    @Test
    fun characterVariantsHaveDifferentIds() {
        val prime = findCharacter("The Flash", null)
        val new52 = findCharacter("The Flash", "New 52")

        assertNotEquals(
            prime.collectionId(),
            new52.collectionId()
        )
    }

    @Test
    fun collectionIdsAreValidDocumentNames() {
        assertTrue(
            allCharacters.all {
                val id = it.collectionId()

                id.isNotBlank() &&
                        !id.contains("/") &&
                        id != "." &&
                        id != ".." &&
                        !id.matches(Regex("__.*__")) &&
                        id.toByteArray(Charsets.UTF_8).size <= 1500
            }
        )
    }
}