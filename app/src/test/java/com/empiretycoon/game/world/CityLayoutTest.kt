package com.empiretycoon.game.world

import org.junit.Assert.assertEquals
import org.junit.Test

class CityLayoutTest {

    @Test
    fun testDistrictPark() {
        // y < 18, x in 28..68
        assertEquals(District.PARK, CityBlueprint.districtAt(40, 10))

        // Boundaries
        assertEquals(District.PARK, CityBlueprint.districtAt(28, 0))
        assertEquals(District.PARK, CityBlueprint.districtAt(68, 17))
    }

    @Test
    fun testDistrictSuburb() {
        // y < 18, x outside 28..68
        assertEquals(District.SUBURB, CityBlueprint.districtAt(10, 10))
        assertEquals(District.SUBURB, CityBlueprint.districtAt(70, 10))

        // Boundaries
        assertEquals(District.SUBURB, CityBlueprint.districtAt(27, 0))
        assertEquals(District.SUBURB, CityBlueprint.districtAt(69, 17))
    }

    @Test
    fun testDistrictResidential() {
        // 18 <= y < 30
        assertEquals(District.RESIDENTIAL, CityBlueprint.districtAt(10, 20))

        // Boundaries
        assertEquals(District.RESIDENTIAL, CityBlueprint.districtAt(0, 18))
        assertEquals(District.RESIDENTIAL, CityBlueprint.districtAt(99, 29))
    }

    @Test
    fun testDistrictDowntown() {
        // 30 <= y < 50
        assertEquals(District.DOWNTOWN, CityBlueprint.districtAt(50, 40))

        // Boundaries
        assertEquals(District.DOWNTOWN, CityBlueprint.districtAt(0, 30))
        assertEquals(District.DOWNTOWN, CityBlueprint.districtAt(99, 49))
    }

    @Test
    fun testDistrictCommercial() {
        // 50 <= y < 62
        assertEquals(District.COMMERCIAL, CityBlueprint.districtAt(50, 55))

        // Boundaries
        assertEquals(District.COMMERCIAL, CityBlueprint.districtAt(0, 50))
        assertEquals(District.COMMERCIAL, CityBlueprint.districtAt(99, 61))
    }

    @Test
    fun testDistrictIndustrial() {
        // 62 <= y < 76
        assertEquals(District.INDUSTRIAL, CityBlueprint.districtAt(50, 70))

        // Boundaries
        assertEquals(District.INDUSTRIAL, CityBlueprint.districtAt(0, 62))
        assertEquals(District.INDUSTRIAL, CityBlueprint.districtAt(99, 75))
    }

    @Test
    fun testDistrictHarbor() {
        // y >= 76
        assertEquals(District.HARBOR, CityBlueprint.districtAt(50, 80))

        // Boundaries
        assertEquals(District.HARBOR, CityBlueprint.districtAt(0, 76))
        assertEquals(District.HARBOR, CityBlueprint.districtAt(99, 99)) // Assuming arbitrary large number
    }
}
