package lesson_16

class Dice {
    private val num: Int = (1..6).random()

    fun getNumInfo() {
        println("Выпало число: $num")
    }
}

fun main() {
    Dice().getNumInfo()
}
