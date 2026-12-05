package puzzles.day03

import kotlin.collections.mutableMapOf
import kotlin.math.max

class Puzzle6(val input: String) {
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
        readForestMapTo()

        val squares = countSquares()
        println("this is a $maxWidth x $maxHeight forest area with ${squares.size} square(s) 🎄")

        return squares.size
    }

    fun countSquares(): Set<Set<ForestPosition>> {
        val squares = mutableSetOf<Set<ForestPosition>>()

        val treePositions = getTreePositions()
        for (anchor in treePositions) {
            for (corner in treePositions) {
                if (corner == anchor) continue

                val directionY = corner.y - anchor.y
                val directionX = corner.x - anchor.x

                val third = ForestPosition(y = corner.y - directionX, x = corner.x + directionY)
                val fourth = ForestPosition(y = anchor.y - directionX, x = anchor.x + directionY)

                if (hasTree(third) && hasTree(fourth)) {
                    val square = setOf(anchor, corner, third, fourth)
                    if (squares.add(square)) {
                        val corners = square.sortedWith(compareBy({ it.y }, { it.x }))
                            .joinToString(" / ") { "(${it.y}, ${it.x})" }
                        println("there is a square at $corners")
                    }
                }
            }
        }
        return squares
    }

    private fun getTreePositions(): List<ForestPosition> = forestMap
        .filterValues { it == ForestArea.TREE }.keys.toList()

    private fun readForestMapTo() {
        input.lines().forEachIndexed { lineIndex, line ->
            line.toCharArray().forEachIndexed { characterIndex, character ->
                maxWidth = max(maxWidth, characterIndex + 1)
                maxHeight = max(maxHeight, lineIndex + 1)

                forestMap[ForestPosition(y = lineIndex, x = characterIndex)] = ForestArea.getByCharacter(character)
            }
        }
    }

    private fun hasTree(pos: ForestPosition): Boolean = forestMap[pos] == ForestArea.TREE
}
