package com.empiretycoon.game.world

import org.junit.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

class WorldStateTest {

    @Test
    fun `fresh world contains valid grid and avatar placed on walkable tile`() {
        val world = WorldState.fresh()

        assertNotNull(world.grid)
        assertTrue(world.grid.width > 0)
        assertTrue(world.grid.height > 0)

        // The avatar should be placed on a walkable tile.
        // We use Math.floor since the avatar position has 0.5 added to its integer coordinates.
        val avatarX = Math.floor(world.avatar.x.toDouble()).toInt()
        val avatarY = Math.floor(world.avatar.y.toDouble()).toInt()
        assertTrue(world.grid.walkableAt(avatarX, avatarY), "Avatar at ($avatarX, $avatarY) should be on a walkable tile")

        // Initial setup validation
        assertEquals("downtown", world.currentDistrict)
        assertTrue(world.npcsPath.isEmpty())
        assertEquals(0L, world.lastInteractTick)
        assertEquals(Facing.DOWN, world.avatar.facing)
    }
}
