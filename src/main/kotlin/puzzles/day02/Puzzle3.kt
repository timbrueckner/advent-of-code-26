package puzzles.day02

class Puzzle3(val input: String) {

    enum class RobotProgram(val shortcut: Char, val position: Int) {
        RED(shortcut = 'r', position = 1),
        ORANGE(shortcut = 'o', position = 2),
        YELLOW(shortcut = 'y', position = 3),
        GREEN(shortcut = 'g', position = 4),
        BLUE(shortcut = 'b', position = 5),
        VIOLET(shortcut = 'v', position = 6);

        fun getDistanceTo(other: RobotProgram): Int {
            return if (this == other) 6 else (other.position - this.position + 6) % 6
        }

        companion object {
            fun getByShortcut(shortcut: Char): RobotProgram {
                return requireNotNull(entries.first { it.shortcut == shortcut })
            }
        }
    }

    fun solve(): Int {
        println("executing program: $input")
        val programArray = ("r$input").toCharArray()

        var totalDistance = 0
        programArray.forEachIndexed { index, currentProgramCode ->
            if (index + 1 < programArray.size) {

                val currentProgram = RobotProgram.getByShortcut(currentProgramCode)
                val nextProgramCode = programArray[index + 1]
                val nextProgram = RobotProgram.getByShortcut(nextProgramCode)

                val distance = currentProgram.getDistanceTo(other = nextProgram)
                println("current program: $currentProgram, next program: $nextProgram, distance: $distance")
                totalDistance += distance
            }
        }

        println("total distance traveled: $totalDistance")
        return totalDistance
    }
}