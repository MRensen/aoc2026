import common.Day
import common.DayInput
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals
import kotlin.time.measureTimedValue

class Day6 {
    var day: Day<String, String> = Day06()
val input = DayInput(99)

    @Test
    fun part1() {
        var result = "0"
//        for (i in 1..5){
        val (tmp, duration) = measureTimedValue {
            day.part1(input.getLines())
        }
        result = tmp
        println("Part 1: $duration")
//        }
        assertEquals("1613", result) //567 too low, 1613 too high
    }

    @Test
    fun part2() {
        var result = "0"
//        for (i in 1..5) {
        val (tmp, duration) = measureTimedValue {
            day.part2(input.getLines())
        }
        result = tmp
        println("Part 2: $duration")
//        }
        assertEquals("0", result)
    }
}

class Day5 {
    var day: Day<Int, String> = Day05()
    val input = DayInput(5)

    @Test
    fun part1() {
        var result = 0
//        for (i in 1..5){
        val (tmp, duration) = measureTimedValue {
            day.part1(input.getLines())
        }
        result = tmp
        println("Part 1: $duration")
//        }
        assertEquals(26802, result)
    }

    @Test
    fun part2() {
        var result = 0
//        for (i in 1..5) {
        val (tmp, duration) = measureTimedValue {
            day.part2(input.getLines())
        }
        result = tmp
        println("Part 2: $duration")
//        }
        assertEquals(37382526, result)
    }
}

class Day4{
    var day: Day<Int, String> = Day04()
    val input = DayInput(4)
    @BeforeEach
    fun setup(){
        day = Day04()
    }

    //7367 is too low
    @Test
    fun part1() {
        var result = 0
//        for (i in 1..5){
            val (tmp, duration) = measureTimedValue {
                day.part1(input.getLines())
            }
            result = tmp
            println("Part 1: $duration")
//        }
        assertEquals(8126, result)
    }

    @Test
    fun part2() {
        var result = 0
//        for (i in 1..5) {
            val (tmp, duration) = measureTimedValue {
                day.part2(input.getLines())
            }
            result = tmp
            println("Part 2: $duration")
//        }
        assertEquals(1746, result)
    }


}

class Day3{
    var day: Day<Int, String> = Day03()
    @BeforeEach
    fun setup(){
        day = Day03()
    }

    @Test
    fun part1_1(){
        val lst = listOf(
            "#...#\n" ,
                ".....\n" ,
                ".....\n" ,
                ".....\n" ,
                "#...#\n")
        assertEquals(1, day.part1(lst))
    }
    @Test
    fun part1_2(){
        val lst = listOf(
            ".#..#\n" ,
                    ".....\n" ,
                    ".....\n" ,
                    ".#..#\n" ,
                    ".....")
        assertEquals(1, day.part1(lst))
    }
    @Test
    fun part1_3(){
        val lst = listOf(
            ".....\n" ,
                    ".....\n" ,
                    ".##..\n" ,
                    ".##..\n" ,
                    ".....")
        assertEquals(1, day.part1(lst))
    }
    @Test
    fun part1_4(){
        val lst = listOf(
            "#.###\n" ,
                    ".##.#\n" ,
                    "##.##\n" ,
                    ".#.#.\n" ,
                    ".##.#")
        assertEquals(1, day.part1(lst))
    }
    @Test
    fun part1_5(){
        val lst = listOf(
            "#..#\n" ,
                    ".##.\n" ,
                    ".##.\n" ,
                    "#..#")
        assertEquals(2, day.part1(lst))
    }
    @Test
    fun part1_6(){
        val lst = listOf(
            "#...#\n" ,
                    ".....\n" ,
                    "..#.#\n" ,
                    ".....\n" ,
                    "#.#.#")
        assertEquals(2, day.part1(lst))
    }
    @Test
    fun part1_7(){
        val lst = listOf(
            "#...#..\n" ,
                    ".......\n" ,
                    "..#...#\n" ,
                    ".......\n" ,
                    "#...#..\n" ,
                    ".......\n" ,
                    "..#...#")
        assertEquals(2, day.part1(lst))
    }
    @Test
    fun part1_8(){
        val lst = listOf(
            ".##..\n" ,
                    ".##.#\n" ,
                    ".....\n" ,
                    "#.##.\n" ,
                    "..##.")
        assertEquals(2, day.part1(lst))
    }
    @Test
    fun part1_9(){
        val lst = listOf(
            "#.#.#\n" ,
                    ".....\n" ,
                    "#.#.#\n" ,
                    ".....\n" ,
                    "#.#.#")
        assertEquals(5, day.part1(lst))
    }
    @Test fun part1_10(){
        val lst = listOf(
            "#####\n" ,
            "#####\n" ,
            "#####\n" ,
            "#####\n" ,
            "#####")
        assertEquals(30, day.part1(lst))
    }
    @Test fun part2_1(){
        val lst = listOf(
            "#...#\n" ,
                    ".....\n" ,
                    ".....\n" ,
                    ".....\n" ,
                    "#...#")
        assertEquals(1, day.part2(lst))
    }
    @Test fun part2_2(){
        val lst = listOf(
            ".#...\n" ,
            "....#\n" ,
            ".....\n" ,
            "#....\n" ,
            "...#.")
        assertEquals(1, day.part2(lst))
    }
    @Test fun part2_3(){
        val lst = listOf(
            "..#..\n" ,
                    ".....\n" ,
                    "#...#\n" ,
                    ".....\n" ,
                    "..#..")
        assertEquals(1, day.part2(lst))
    }
    @Test fun part2_4(){
        val lst = listOf(
            "....#..\n" ,
                    ".......\n" ,
                    "#......\n" ,
                    ".......\n" ,
                    "......#\n" ,
                    ".......\n" ,
                    "..#....")
        assertEquals(1, day.part2(lst))
    }
    @Test fun part2_5(){
        // Deze telt
        val lst = listOf(
            "#..#..#\n" ,
                    ".......\n" ,
                    ".......\n" ,
                    "#..#..#\n" ,
                    ".......\n" ,
                    ".......\n" ,
                    "#..#..#")
        assertEquals(6, day.part2(lst))
    }
    @Test fun part2_6(){
        val lst = listOf(
            "..#....\n" ,
                    "....#..\n" ,
                    ".#....#\n" ,
                    "...#...\n" ,
                    "#....#.\n" ,
                    "..#....\n" ,
                    "....#..\n")
        assertEquals(6, day.part2(lst))
    }
    @Test fun part2_7(){
        val lst = listOf(
            "#.###\n" ,
                    ".##.#\n" ,
                    "##.##\n" ,
                    ".#.#.\n" ,
                    ".##.#")
        assertEquals(5, day.part2(lst))
    }
    @Test fun part2_8(){
        val lst = listOf(
            "#######\n" ,
                    "#######\n" ,
                    "#######\n" ,
                    "#######\n" ,
                    "#######\n" ,
                    "#######\n" ,
                    "#######")
        assertEquals(196, day.part2(lst))
    }

    @Test
    fun part1(){
        val input = DayInput(3)
        var result = 0
        for (i in 1..5){
            val (tmp, duration) = measureTimedValue {
                day.part1(input.getLines())
            }
            result = tmp
            println("Part 1: $duration")
        }
        assertEquals(357, result)
    }

    @Test
    fun part2(){
        val input = DayInput(3)
        var result = 0
        for (i in 1..5){
            val (tmp, duration) = measureTimedValue {
                day.part2(input.getLines())
            }
            result = tmp
            println("Part 2: $duration")
        }
        assertEquals(1588, result)
    }


}

class Day2{

    var input: DayInput = DayInput(2)

    @Test
    fun part1_1() {
        val day: Day<Int, String> = Day02()
        assertEquals(36, day.part1(listOf("rrrrrr")))
    }
    @Test
    fun part1_2() {
        val day: Day<Int, String> = Day02()
        assertEquals(16, day.part1(listOf("obbvb")))
    }
    @Test
    fun part1_3() {
        val day: Day<Int, String> = Day02()
        assertEquals(11, day.part1(listOf("roygbv")))
    }
    @Test
    fun part1_4() {
        val day: Day<Int, String> = Day02()
        assertEquals(30, day.part1(listOf("vbgyor")))
    }
    @Test
    fun part1_5() {
        val day: Day<Int, String> = Day02()
        assertEquals(35, day.part1(listOf("vvvvvv")))
    }

    @Test
    fun part2_1() {
        val day: Day<Int, String> = Day02()
        assertEquals(32, day.part2(listOf("rybryb")))
    }

    @Test
    fun part2_2() {
        val day: Day<Int, String> = Day02()
        assertEquals(33, day.part2(listOf("vrvbvg")))
    }

    @Test
    fun part2_3() {
        val day: Day<Int, String> = Day02()
        assertEquals(55, day.part2(listOf("groovyyoyo")))
    }

    @Test
    fun part2_4() {
        val day: Day<Int, String> = Day02()
        assertEquals(103, day.part2(listOf("roygbvroygbvroygbv")))
    }

    @Test
    fun part2() {
        val day: Day<Int, String> = Day02()
        var result = 0
        for (i in 1..5) {
            val (tmp, duration) = measureTimedValue {
                day.part2(input.getLines())
            }
            result = tmp
            println("Part 2: $duration")
        }
        assertEquals(6409, result)
    }

    @Test
    fun part1() {
        val day: Day<Int, String> = Day02()
        var result = 0
        for (i in 1..5){
            val (tmp, duration) = measureTimedValue {
                day.part1(input.getLines())
            }
            result = tmp
            println("Part 1: $duration")
        }
        assertEquals(3790, result)
    }
}

class Day1{

    var input: DayInput = DayInput(99)

    @Test
    fun part1() {
        val day: Day<Int, String> = Day01()
        assertEquals(689672100, day.part1(input.getLines()))
    }

    @Test
    fun part2() {
        val day: Day<Int, String> = Day01()
        assertEquals(157068288, day.part2(input.getLines()))
    }
}

