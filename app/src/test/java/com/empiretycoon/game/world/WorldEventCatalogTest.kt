package com.empiretycoon.game.world

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.random.Random

class WorldEventCatalogTest {

    @Test
    fun random_withoutExclusions_returnsRandomEvent() {
        val rng = Random(42)
        val event = WorldEventCatalog.random(rng, emptySet())
        assertNotNull(event)
        assertTrue(WorldEventCatalog.all.contains(event))
    }

    @Test
    fun random_withPartialExclusions_neverReturnsExcludedEvents() {
        val rng = Random(100)
        // Exclude first 5 events
        val excludedIds = WorldEventCatalog.all.take(5).map { it.id }.toSet()

        // Test multiple times to ensure randomness doesn't eventually pick an excluded one
        for (i in 1..100) {
            val event = WorldEventCatalog.random(rng, excludedIds)
            assertNotNull(event)
            assertFalse(excludedIds.contains(event!!.id))
            assertTrue(WorldEventCatalog.all.contains(event))
        }
    }

    @Test
    fun random_withAllExcluded_fallsBackToAnyEvent() {
        val rng = Random(999)
        val allIds = WorldEventCatalog.all.map { it.id }.toSet()

        // If all are excluded, it should fallback to returning any event
        val event = WorldEventCatalog.random(rng, allIds)
        assertNotNull(event)
        assertTrue(WorldEventCatalog.all.contains(event))
    }
}
