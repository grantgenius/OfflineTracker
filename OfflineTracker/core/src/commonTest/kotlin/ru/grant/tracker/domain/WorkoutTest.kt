package ru.grant.tracker.domain

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class WorkoutTest {
    @Test
    fun `volumeKg multiplies reps by weight`() {
        val set =  WorkoutSet (
            id = "s1",
            reps = 10,
            weightKg = 60.0
        )
        val actualVolume = set.volumeKg

        assertEquals(
            expected = 600.0,
            actual = actualVolume,
            absoluteTolerance = 0.001,
        )
    }
}