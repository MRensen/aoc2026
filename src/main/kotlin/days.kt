import common.Day

class Day03: Day<Int, String> {
    override fun part1(input: List<String>): Int {
        TODO("Not yet implemented")
    }

    override fun part2(input: List<String>): Int {
        TODO("Not yet implemented")
    }

}

class Day02: Day<Int, String> {
    private val waypoints = charArrayOf('r', 'o', 'y', 'g', 'b', 'v')

    override fun part1(input: List<String>): Int {
        val program = input[0]
            .toCharArray()
            .map { waypoints.indexOf(it)  }
        var result = 0
        var previous = 0
        for (step in program) {
            result += (step - previous + 5) % 6 + 1
            previous = step
        }
        return result
    }

    override fun part2(input: List<String>): Int {
        val program = input[0]
            .toCharArray()
            .map { waypoints.indexOf(it)}
        var result = 0
        val counts = listOf(0, 5, 4, 3, 2, 1)
            .map { value -> program.count { it == value } }
            .dropLastWhile { it == 0 }
        for (i in counts.indices) {
            if(counts[i]!=0){
                result += (if (i == 0) 6 else 5) + ((counts[i]-1) * 6)
            } else {
                result -= 1
            }
        }
        return result
    }
}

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

