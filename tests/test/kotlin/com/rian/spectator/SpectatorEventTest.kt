package com.rian.spectator

import org.junit.Assert
import org.junit.Test
import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import java.io.DataInputStream
import java.io.DataOutputStream

class SpectatorEventTest {
    @Test
    fun `writes event layout`() {
        val bytes = SpectatorEvent(1500f, 12_345L, 6, 1, 2, 3, 4, 5, 7, 8, 9).serialize()

        // float + long + 9 ints
        Assert.assertEquals(4 + 8 + 9 * 4, bytes.size)

        DataInputStream(ByteArrayInputStream(bytes)).use {
            Assert.assertEquals(1500f, it.readFloat(), 0f)
            Assert.assertEquals(12_345L, it.readLong())

            // combo, 300, 100, 50, misses, then head, tick, repeat and end hits
            for (expected in listOf(6, 1, 2, 3, 4, 5, 7, 8, 9)) {
                Assert.assertEquals(expected, it.readInt())
            }

            Assert.assertEquals(0, it.available())
        }
    }

    private fun SpectatorEvent.serialize(): ByteArray {
        val bytes = ByteArrayOutputStream()

        DataOutputStream(bytes).use {
            writeTo(it)
            it.flush()
        }

        return bytes.toByteArray()
    }
}
