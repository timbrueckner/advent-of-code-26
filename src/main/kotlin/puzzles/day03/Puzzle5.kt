package puzzles.day03

import kotlin.collections.mutableMapOf
import kotlin.math.max

class Puzzle5(val input: String) {
    val forestMap = mutableMapOf<ForestPosition, ForestArea>()
    var maxWidth = 0
    var maxHeight = 0

    enum class ForestArea(val character: Char) {
        GROUND(character = '.'),
        TREE(character = '#');

        companion object {
            fun getByCharacter(character: Char): ForestArea {
                return entries.first { it.character == character }
            }
        }
    }

    fun solve(): Int {
        println(input)
        printDelimiter()
        readForestMapTo()
        println("this is a $maxWidth x $maxHeight forest area, let us count the squares")
        printDelimiter()

        var totalSquareCount = 0
        for (y in 0 until maxHeight) {
            for (x in 0 until maxWidth) {
                val tree = ForestPosition(y = y, x = x)
                if (!hasTree(tree)) continue

                println("there is a tree at ${tree.y}, ${tree.x} 🎄")
                totalSquareCount += countSquaresForPosition(topLeft = tree)
                printDelimiter()
            }
        }

        return totalSquareCount
    }

    private fun printDelimiter() {
        println("---")
    }

    private fun readForestMapTo() {
        input.lines().forEachIndexed { lineIndex, line ->
            line.toCharArray().forEachIndexed { characterIndex, character ->
                maxWidth = max(maxWidth, characterIndex + 1)
                maxHeight = max(maxHeight, lineIndex + 1)

                forestMap[ForestPosition(y = lineIndex, x = characterIndex)] = ForestArea.getByCharacter(character)
            }
        }
    }

    fun countSquaresForPosition(topLeft: ForestPosition): Int {
        var squareCount = 0

        var offset = 1
        while (topLeft.y + offset < maxHeight && topLeft.x + offset < maxWidth) {
            val east = ForestPosition(y = topLeft.y, x = topLeft.x + offset)
            val southEast = ForestPosition(y = topLeft.y + offset, x = topLeft.x + offset)
            val south = ForestPosition(y = topLeft.y + offset, x = topLeft.x)
            offset++

            val hasTreeEast = hasTree(east)
            val hasTreeSouthEast = hasTree(southEast)
            val hasTreeSouth = hasTree(south)

            if (hasTreeEast && hasTreeSouthEast && hasTreeSouth) squareCount++
        }

        println("the tree 🎄 at ${topLeft.y}, ${topLeft.x} belongs to $squareCount square(s)")
        return squareCount
    }

    private fun hasTree(pos: ForestPosition): Boolean {
        val area = forestMap[pos]
            ?: throw IllegalStateException("the elves have entered yeti territory 🫈: ${pos.y}, ${pos.x}")

        return area == ForestArea.TREE
    }
}
