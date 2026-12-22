package lesson_21

fun main() {
    val numbList: List<Int> = listOf(1, 2, 3, 4, 5)

    fun List<Int>.evenNumbersSum(): Int = filter { it % 2 == 0 }.sum()

    println(numbList.evenNumbersSum())
}
