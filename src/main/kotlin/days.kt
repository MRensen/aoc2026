import common.Day

class Day01: Day<Int, String> {

    override fun part1(input: List<String>): Int {
        val map = mutableMapOf<Int, Int>()
        input.forEach { line ->
            val lineInt = line.trim().toInt()
            map[lineInt] = map.getOrPut(lineInt) { 0 } + 1
        }
        return map.entries.sortedBy { it.value }.reversed().map { it.key }.subList(0, 3).reduce(Int::times)
    }

    override fun part2(input: List<String>): Int {
        val map = mutableMapOf<Int, Int>()
        input.forEach { line ->
            val lineInt = line.trim().toInt()
            map[lineInt] = map.getOrPut(lineInt) { 0 } + 1
        }
        return map.entries.sortedBy { it.value }.map { it.key }.subList(0, 3).reduce(Int::times)
    }
}