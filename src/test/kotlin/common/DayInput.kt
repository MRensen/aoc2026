package common

class DayInput(private val day: Int) {

    fun getLines(): List<String> {
        val filename = "/input-%02d.txt".format(day)

        val stream = DayInput::class.java.getResourceAsStream(filename)
            ?: error("Resource not found: $filename")

        return stream.bufferedReader(Charsets.UTF_8).use { it.readLines() }
    }
}