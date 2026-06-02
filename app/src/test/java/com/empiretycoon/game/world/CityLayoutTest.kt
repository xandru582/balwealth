package com.empiretycoon.game.world

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class CityLayoutTest {

    @Test
    fun `build() generates grid with correct dimensions`() {
        val grid = CityBlueprint.build()
        assertNotNull(grid)
        assertEquals(CityBlueprint.width, grid.width)
        assertEquals(CityBlueprint.height, grid.height)
    }

    @Test
    fun `districtAt() returns correct district for y coordinates`() {
        // PARK (y < 18, x in 28..68)
        assertEquals(District.PARK, CityBlueprint.districtAt(48, 10))

        // SUBURB (y < 18, x < 28 or x > 68)
        assertEquals(District.SUBURB, CityBlueprint.districtAt(10, 10))
        assertEquals(District.SUBURB, CityBlueprint.districtAt(70, 10))

        // RESIDENTIAL (18 <= y < 30)
        assertEquals(District.RESIDENTIAL, CityBlueprint.districtAt(48, 25))

        // DOWNTOWN (30 <= y < 50)
        assertEquals(District.DOWNTOWN, CityBlueprint.districtAt(48, 40))

        // COMMERCIAL (50 <= y < 62)
        assertEquals(District.COMMERCIAL, CityBlueprint.districtAt(48, 55))

        // INDUSTRIAL (62 <= y < 76)
        assertEquals(District.INDUSTRIAL, CityBlueprint.districtAt(48, 70))

        // HARBOR (y >= 76)
        assertEquals(District.HARBOR, CityBlueprint.districtAt(48, 85))
    }

    @Test
    fun `places list contains required landmarks`() {
        val places = CityBlueprint.places
        assertTrue(places.isNotEmpty())

        // Check for specific places to ensure they are defined
        assertTrue(places.any { it.id == "p_city_hall" })
        assertTrue(places.any { it.id == "p_bank" })
        assertTrue(places.any { it.id == "p_market" })
        assertTrue(places.any { it.id == "p_statue" })

        // Validate that all places are within the grid bounds
        places.forEach { place ->
            assertTrue("Place ${place.id} is out of bounds on x: ${place.x}", place.x in 0 until CityBlueprint.width)
            assertTrue("Place ${place.id} is out of bounds on y: ${place.y}", place.y in 0 until CityBlueprint.height)
        }
    }

    @Test
    fun `build() places buildings at designated locations`() {
        val grid = CityBlueprint.build()

        // Check that doors are placed correctly
        CityBlueprint.places.forEach { place ->
            // In CityLayout.kt, build() paints a TileType.DOOR at the place's coordinates
            val tile = grid.tileAt(place.x, place.y)
            assertEquals("Expected a DOOR tile at ${place.x}, ${place.y} for ${place.id}", TileType.DOOR, tile)

            // The payload for the door should be the place id
            val payload = grid.decoMap[(place.y * CityBlueprint.width + place.x).toLong()]
            assertEquals("Expected payload ${place.id} at ${place.x}, ${place.y}", place.id, payload)
        }
    }
}
