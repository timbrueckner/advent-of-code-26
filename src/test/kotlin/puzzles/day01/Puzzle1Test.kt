package puzzles.day01

import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class Puzzle1Test {

    val input = """
        57
        57
        55
        57
        76
        78
        57
        45
        43
        78
        43
        76
        43
        78
        57
        45
        57
        76
        43
        43
        76
    """.trimIndent()

    @Test
    fun solve() {
        val result = Puzzle1(input).solve()
        assertEquals(186276, result)
    }
}