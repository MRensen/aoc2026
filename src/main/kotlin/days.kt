import common.Day

fun main(){
    val list = mutableListOf<Int>(1,2,3)
    val newlist = list.toList()
    list.add(4)
    println(newlist)
}

class Day05: Day<Int, String>{
//    TODO: zorg dat parsekey niet verder gaat als het geen wijziging heeft voortgebracht.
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

    fun parseKey2(acc: Int, key: String, prevKey: String): Pair<Int, Boolean>{
        var succes = true
        val result: Int = when{
            key == "oct" -> { acc.toString(8).toInt()}
            key.length == 1 -> { if (acc != 0) "${acc}${key}".toInt() else key.toInt()}
            key.startsWith("*")-> { acc * key[1].toString().toInt()}
            key.startsWith("/")-> { acc.floorDiv(key[1].toString().toInt())}
            key == "bksp" -> { if (acc >= 10) {
                if (prevKey.length == 1){
                    succes = false
                    acc
                } else {
                    acc.toString().substring(0, acc.toString().length - 1).toInt()
                }
            }  else {
                0
            }}
            key.contains("->") -> {
                val newAcc = "$acc".toInt()
                acc.toString().replace(key.first(), key.last()).toInt()
                if (acc == newAcc){
                    succes = false
                    acc
                } else {
                    acc
                }
            }
            else -> throw Exception("Invalid key")
        }
        return Pair(result, succes)
    }

    fun rotateLastIndex(lst: ArrayDeque<Int>, keys: List<String>): ArrayDeque<Int> {
        if (lst.isEmpty()) return lst
        val lastIndex = lst[lst.size-1]
        if (lastIndex == keys.size -1){
            lst.removeLast()
            return rotateLastIndex(lst, keys)
        } else {
            lst[lst.size-1] = lastIndex + 1
        }
        return lst
    }

    fun printlst(lst: ArrayDeque<Int>, keys: List<String>) {
        print("[")
        for(item in lst){
            print("${keys[item]} ")
        }
        print("]")
    }

    override fun part2(input: List<String>): Int {
        val totals = mutableSetOf<Int>(0) // init with "zero buttons pressed", which results in 0
        val keys = input[0].split(" ").map { it.substring(1, it.length-1) }
//        var lst = ArrayDeque<Int>()
//        lst.add(0)

//        Maak alle permutaties die een viercijferige uitkomst opleveren, ongeacht hoeveel keys de permutatie heeft.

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
//        while (true){
//            printlst(lst, keys)
//            var acc = 0
//            var toContinue = false
//            for (index in lst.indices){
//                val button = keys[lst[index]]
//                val resultpair = parseKey2(acc, button, if (index == 0) "none" else keys[lst[index -1]])
//                if (acc == resultpair.first || !resultpair.second){
//                    lst = rotateLastIndex(lst, keys)
//                    if (lst.isEmpty()) return totals.fold(0) { acc, total -> acc + total }
//                    toContinue = true
//                    break
//                } else acc = resultpair.first
//            }
//            println(": $acc")
//            if(toContinue) continue
//            if (acc.toString().length <= 4) {
//                totals.add(acc)
////                if (lst.size < 9) {
//                    lst.add(0)
////                    continue
////                }
//            }
//
//            lst = rotateLastIndex(lst, keys)
//            if (lst.isEmpty()) return totals.fold(0) { acc, total -> acc + total }
//
//
////
////            if ( key == keys.size - 1 ) {
////                key = 0
////                println(totals)
////            } else {
//////                list.removeLastOrNull()
////                key++
////            }
////            if (noAdditions){
////                return totals.fold(0) { acc, total -> acc + total }
////            }
//        }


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

