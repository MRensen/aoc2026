package common

interface Day<T, I> {
    fun part1(input: List<I>): T
    fun part2(input: List<I>): T
}