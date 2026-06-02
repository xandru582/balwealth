package com.empiretycoon.game.world

import org.junit.Assert.assertEquals
import org.junit.Test

class CameraTest {

    @Test
    fun `follow updates camera position towards avatar`() {
        val camera = Camera(centerX = 0f, centerY = 0f)
        val avatar = Avatar(x = 10f, y = 10f)

        val newCamera = camera.follow(avatar, lerp = 0.5f)

        assertEquals(5f, newCamera.centerX, 0.001f)
        assertEquals(5f, newCamera.centerY, 0.001f)
    }

    @Test
    fun `follow with lerp 1 snaps to avatar`() {
        val camera = Camera(centerX = 0f, centerY = 0f)
        val avatar = Avatar(x = 10f, y = 10f)

        val newCamera = camera.follow(avatar, lerp = 1.0f)

        assertEquals(10f, newCamera.centerX, 0.001f)
        assertEquals(10f, newCamera.centerY, 0.001f)
    }

    @Test
    fun `follow with lerp 0 keeps camera at current position`() {
        val camera = Camera(centerX = 5f, centerY = 5f)
        val avatar = Avatar(x = 10f, y = 10f)

        val newCamera = camera.follow(avatar, lerp = 0.0f)

        assertEquals(5f, newCamera.centerX, 0.001f)
        assertEquals(5f, newCamera.centerY, 0.001f)
    }

    @Test
    fun `follow with negative coordinates works correctly`() {
        val camera = Camera(centerX = 5f, centerY = 5f)
        val avatar = Avatar(x = -5f, y = -5f)

        val newCamera = camera.follow(avatar, lerp = 0.5f)

        assertEquals(0f, newCamera.centerX, 0.001f)
        assertEquals(0f, newCamera.centerY, 0.001f)
    }

    @Test
    fun `follow default lerp is used when not provided`() {
        val camera = Camera(centerX = 0f, centerY = 0f)
        val avatar = Avatar(x = 100f, y = 100f)

        val newCamera = camera.follow(avatar)

        // Default lerp is 0.18f
        assertEquals(18f, newCamera.centerX, 0.001f)
        assertEquals(18f, newCamera.centerY, 0.001f)
    }

    @Test
    fun `follow does not change zoom level`() {
        val camera = Camera(centerX = 0f, centerY = 0f, zoom = 3.5f)
        val avatar = Avatar(x = 10f, y = 10f)

        val newCamera = camera.follow(avatar)

        assertEquals(3.5f, newCamera.zoom, 0.001f)
    }
}
