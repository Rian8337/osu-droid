package com.rian.spectator

import java.io.DataOutputStream

/**
 * Represents a spectator event.
 */
data class SpectatorEvent(
    /**
     * The time at which the event occurred, in milliseconds.
     */
    @JvmField
    val time: Float,

    /**
     * The score of the player after this event.
     */
    @JvmField
    val score: Long,

    /**
     * The combo of the player after this event.
     */
    @JvmField
    val combo: Int,

    /**
     * The amount of 300s achieved after this event.
     */
    @JvmField
    val hit300: Int,

    /**
     * The amount of 100s achieved after this event.
     */
    @JvmField
    val hit100: Int,

    /**
     * The amount of 50s achieved after this event.
     */
    @JvmField
    val hit50: Int,

    /**
     * The number of misses after this event.
     */
    @JvmField
    val misses: Int,

    /**
     * The number of slider heads hit after this event.
     */
    @JvmField
    val sliderHeadHits: Int,

    /**
     * The number of slider ticks hit after this event.
     */
    @JvmField
    val sliderTickHits: Int,

    /**
     * The number of slider repeats hit after this event.
     */
    @JvmField
    val sliderRepeatHits: Int,

    /**
     * The number of slider ends hit after this event.
     */
    @JvmField
    val sliderEndHits: Int
) {
    /**
     * Writes this event to [out].
     */
    fun writeTo(out: DataOutputStream) {
        out.writeFloat(time)
        out.writeLong(score)
        out.writeInt(combo)
        out.writeInt(hit300)
        out.writeInt(hit100)
        out.writeInt(hit50)
        out.writeInt(misses)
        out.writeInt(sliderHeadHits)
        out.writeInt(sliderTickHits)
        out.writeInt(sliderRepeatHits)
        out.writeInt(sliderEndHits)
    }
}