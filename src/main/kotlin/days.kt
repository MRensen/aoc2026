import common.Day

class Day06: Day<String, String>{

    class Node(val node:Int, val edges :MutableSet<Node> = mutableSetOf()){
        init{
            edges?.size?.let { require(it <= 4){"cannot have more than 4 edges"} }
        }
        override fun toString(): String {
            return """{node: $node, edges: $edges }""".trimIndent()
        }
    }
    override fun part1(input: List<String>): String {
        val map: MutableMap<Int, Node> = mutableMapOf()
        for(line in input) {
            val combination = line.split("-")

            val nodesSet = combination[1].split(",").toMutableSet().map { it.toInt() }.map { it ->
                if (!map.containsKey(it)) {
                    val n = Node(it)
                    map[it] = n
                    n
                } else {
                    map[it]!! //It really is not null. because there wouldn't be a key if it was null.
                }
            }.toMutableSet()
            val nodeKey = combination[0].trim().toInt()

            if(!map.containsKey(nodeKey)) {
                val node = Node(
                    nodeKey,
                    nodesSet
                )
                map[nodeKey] = node
            } else {
                map[nodeKey]!!.edges?.addAll(nodesSet)
            }
            for (item in nodesSet) {
                item.edges?.add(map[nodeKey]!!)
            }


//            for (key in nodesSet.toList()) {
//                if (key.toInt() in map) {
////                    nodesSet.addAll(map[node]?.toList().orEmpty())
//                    map[key.toInt()]?.add(key.toInt())
//                }
//            }
//            map[nodeKey] = nodesSet
//            println(map)
//            println(map.maxBy { it.value.size }.key)

//        val sortedMap = map.entries
//            .sortedByDescending { it.value.size }
//            .associate { it.key to it.value }
            print("")
        }
        println()
        return ""

    }

    override fun part2(input: List<String>): String {
        TODO("Not yet implemented")
    }

}

class Day05: Day<Int, String>{
    fun parseKey(acc: Int, key: String): Int{
        when{
            key == "oct" -> {return acc.toString(8).toInt()}
            key.length == 1 -> {return if (acc != 0) "${acc}${key}".toInt()  else key.toInt()}
            key.startsWith("*")-> {return acc * key[1].toString().toInt()}
            key.startsWith("/")-> {return acc.floorDiv(key[1].toString().toInt())}
            key == "bksp" -> {return if (acc >= 10) acc.toString().substring(0, acc.toString().length-1).toInt()  else 0}
            key.contains("->") -> { return acc.toString().replace(key.first(), key.last()).toInt() }
            else -> throw Exception("Invalid key")
        }
    }

    override fun part1(input: List<String>): Int {
        val totals = mutableSetOf<Int>(0) // init with "zero buttons pressed", which results in 0
        val keys = input[0].split(" ").map { it.substring(1, it.length-1) }

        for (key1 in keys){
            for (key2 in keys){
                for (key3 in keys){
                    totals.add(parseKey(parseKey(parseKey(0, key1), key2),key3))
                }
                totals.add(parseKey(parseKey(0, key1), key1))
            }
            totals.add(parseKey(0, key1))
        }
        return totals.fold(0) { acc, total -> acc + total }
    }

    override fun part2(input: List<String>): Int {
        val totals = mutableSetOf<Int>(0) // init with "zero buttons pressed", which results in 0
        val keys = input[0].split(" ").map { it.substring(1, it.length-1) }

        while(true){
            val new_totals = totals.toList()
            for (total in new_totals){
                for (key in keys){
                    val result = parseKey(total, key)
                    if (result.toString().length <= 4) {
                        totals.add(result)
                    }
                }

            }
            if (totals.size == new_totals.size){
                break
            }

        }


        return totals.fold(0) { acc, total -> acc + total }
    }

}

class Day04: Day<Int, String> {

    fun List<String>.allEqual(): Boolean{
        val base = this[0].toCharArray()

        for(part in drop(1)){
            val check = part.toCharArray()
            for (i in check.indices) {
                val baseChar = base[i]
                val checkChar = check[i]
                when {
                    baseChar == '?' && checkChar != '?' -> base[i] = checkChar
                    baseChar != '?' && checkChar != '?' && baseChar != checkChar -> return false
                }
            }
        }
        return true
    }

    override fun part1(input: List<String>): Int {
        var minimumTotalSteps = 0
        input.forEach {
            for(length in 1 .. it.length) {
                val chunked = it.chunked(length)
                if (chunked.allEqual()) {
                    println("all equal for $length : $chunked : [$it]")
                    minimumTotalSteps += length
                    break
                }
            }
        }
        return minimumTotalSteps
    }

    override fun part2(input: List<String>): Int {
        var minimumTotalSteps = 0
        val it = input.reduce { acc, string -> "$acc$string"  }
//        input.forEach {
            for(length in 1 .. it.length) {
                val chunked = it.chunked(length)
                if (chunked.allEqual()) {
//                    println("all equal for $length : $chunked : [$it]")
                    minimumTotalSteps += length
                    break
                }
            }
//        }
        return minimumTotalSteps    }

}

class Day03: Day<Int, String> {
    override fun part1(input: List<String>): Int {
        var grid: MutableList<MutableList<Char>> = mutableListOf()
        input.forEach {
            val row: MutableList<Char> = mutableListOf()
            it.trimEnd().toCharArray().forEach {
                row.add(it)
            }
            grid.add(row)
        }

        var squaresFound = 0

        for (row in grid.indices) {
            for (column in grid[0].indices) {
                if (grid[row][column] == '#') {
                    var spread = 1
                    while (column + spread < grid[0].size && row + spread < grid.size) {
                        if (grid[row][column + spread] == '#'
                            && grid[row + spread][column] == '#'
                            && grid[row + spread][column + spread] == '#') {
                            squaresFound++
                        }
                        spread ++
                    }
                }
            }
        }
        return squaresFound
    }

    class Square (val linksboven: Pair<Int, Int>,
                  val rechtsboven: Pair<Int, Int>,
                  val linksonder: Pair<Int, Int>,
                  val rechtsonder: Pair<Int, Int>){

        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (javaClass != other?.javaClass) return false
            if (other is Square) {
                val pairComparator =
                    compareBy<Pair<Int, Int>> { it.first }
                        .thenBy { it.second }

                return listOf(
                    other.linksboven,
                    other.rechtsboven,
                    other.linksonder,
                    other.rechtsonder
                ).sortedWith(pairComparator) ==
                listOf(
                    this.linksboven,
                    this.rechtsboven,
                    this.linksonder,
                    this.rechtsonder
                ).sortedWith(pairComparator)
            } else return false
        }
    }

    override fun part2(input: List<String>): Int {
        var grid: MutableList<MutableList<Char>> = mutableListOf()
        input.forEach {
            val row: MutableList<Char> = mutableListOf()
            it.trimEnd().toCharArray().forEach {
                row.add(it)
            }
            grid.add(row)
        }

        var squaresFound = 0
        var squaresFoundArr = mutableListOf<Square>()

        for (row in grid.indices) {
            for (column in grid[0].indices) {
                if (grid[row][column] == '#') { // linksboven
                    var spread = 1
                    while (spread <= grid.size) {
                        var found = false
                        for (offset in 0..spread) {
                            val rechtsbovenRow = row + offset
                            val rechtsbovenColumn = column + spread - offset

                            val rechtsonderRow = rechtsbovenRow + (spread - offset)
                            val rechtsonderColumn = rechtsbovenColumn - offset

                            val linksonderRow = rechtsbovenRow + (spread - 2 * offset)
                            val linksonderColumn = rechtsbovenColumn - spread

                            if (
                                rechtsbovenRow !in grid.indices ||
                                rechtsbovenColumn !in grid[0].indices ||
                                rechtsonderRow !in grid.indices ||
                                rechtsonderColumn !in grid[0].indices ||
                                linksonderRow !in grid.indices ||
                                linksonderColumn !in grid[0].indices
                            ) {
                                continue
                            }

//                            println("row: $row, column: $column, spread: $spread, offset: $offset")
//                            println("rechtsonder [$rechtsonderRow][$rechtsonderColumn]")
//                            println("rechtsboven [$rechtsbovenRow][$rechtsbovenColumn]")
//                            println("linksonder [$linksonderRow][$linksonderColumn]")

                            val rechtsonder = grid[rechtsonderRow][rechtsonderColumn] == '#'
                            val rechtsboven = grid[rechtsbovenRow][rechtsbovenColumn] == '#'
                            val linksonder = grid[linksonderRow][linksonderColumn] == '#'

                            if (rechtsonder && rechtsboven && linksonder) {
                                val square = Square(Pair(row, column),
                                    Pair(rechtsbovenRow, rechtsbovenColumn),
                                    Pair(linksonderRow, linksonderColumn),
                                    Pair(rechtsonderRow, rechtsonderColumn)
                                )
                                if (square !in squaresFoundArr) {
                                    squaresFoundArr.add(square)
                                    squaresFound++
                                    found = true
//                                    println("FOUND!!!!!!!!!!!!!!11")
                                }
//                                else println("Duplicate Square !!!!!")
                            }
                        }
//                        if (found) {break}
                        spread ++
                    }
                }
            }
        }
        return squaresFound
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

