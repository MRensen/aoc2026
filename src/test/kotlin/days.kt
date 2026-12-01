import common.Day
import common.DayInput
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals


class Days{

    var input01: DayInput = DayInput(99)

    @Test
    fun `day1 part1`() {
        val day: Day<Int, String> = Day01()
        assertEquals(689672100, day.part1(input01.getLines()))
    }

    @Test
    fun `day1 part2`() {
        val day: Day<Int, String> = Day01()
        assertEquals(157068288, day.part2(input01.getLines()))
    }
}