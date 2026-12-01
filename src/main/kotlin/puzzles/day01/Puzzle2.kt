package puzzles.day01

class Puzzle2(val input: String) {
    fun solve(): Int {
        val indexList = input.lines().map { it.toInt() }
        val (first, second, third) = getThreeLeastCommon(indexList)

        printThemOut(first, second, third)
        return multiplyTheIndexes(first, second, third)
    }

    private fun printThemOut(
        first: Pair<Int, Int>,
        second: Pair<Int, Int>,
        third: Pair<Int, Int>
    ) {
        first.println()
        second.println()
        third.println()
    }

    private fun Pair<Int, Int>.println() {
        val (index, occurrences) = this
        println("$index = $occurrences")
    }

    private fun multiplyTheIndexes(
        first: Pair<Int, Int>,
        second: Pair<Int, Int>,
        third: Pair<Int, Int>
    ): Int {
        val product = first.indexValue() * second.indexValue() * third.indexValue()
        println("result = $product")
        return product
    }

    private fun Pair<Int, Int>.indexValue() = this.first

    private fun getThreeLeastCommon(indexList: List<Int>): Triple<Pair<Int, Int>, Pair<Int, Int>, Pair<Int, Int>> {
        val occurrences: MutableMap<Int, Int> = mutableMapOf()
        for (index in indexList) {
            val occurrenceCount = occurrences.getOrDefault(key = index, defaultValue = 0) + 1
            occurrences[index] = occurrenceCount
        }

        assert(occurrences.size >= 3) { "the elves have mingled with the indexes, there should be at least 3" }

        val threeLeastCommon = occurrences.toList().sortedBy { it.second }.subList(0, 3)
        return Triple(threeLeastCommon[0], threeLeastCommon[1], threeLeastCommon[2])
    }
}