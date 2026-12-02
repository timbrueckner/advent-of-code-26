package puzzles.day02

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class Puzzle4Test {

    @Test
    fun `reshuffle program code`() {
        val totalDistance = Puzzle4("vrvbvg").solve()
        assertEquals(33, totalDistance)
    }

}