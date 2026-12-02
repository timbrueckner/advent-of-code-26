package puzzles.day02

import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class Puzzle3Test {

    @Test
    fun `distance to same program is 6`() {
        val distanceBetween = Puzzle3.RobotProgram.RED.getDistanceTo(other = Puzzle3.RobotProgram.RED)
        assertEquals(expected = 6, actual = distanceBetween)
    }

    @Test
    fun `distance to other program without overlap`() {
        val distanceBetween = Puzzle3.RobotProgram.ORANGE.getDistanceTo(other = Puzzle3.RobotProgram.BLUE)
        assertEquals(expected = 3, actual = distanceBetween)
    }

    @Test
    fun `distance to other program with overlap`() {
        val distanceBetween = Puzzle3.RobotProgram.VIOLET.getDistanceTo(other = Puzzle3.RobotProgram.BLUE)
        assertEquals(expected = 5, actual = distanceBetween)
    }

    @Test
    fun `sums up the distance for first example`() {
        val distance = Puzzle3("roygbv").solve()
        assertEquals(11, distance)
    }

    @Test
    fun `sums up the distance for second example`() {
        val distance = Puzzle3("vbgyor").solve()
        assertEquals(30, distance)
    }

    @Test
    fun `sums up the distance for third example`() {
        val distance = Puzzle3("vvvvvv").solve()
        assertEquals(35, distance)
    }
}