package lesson_16

private const val PI = 3.14

class Circle (private val radius : Double) {
    fun circumference(): Double {
        return PI * radius * 2.0
    }

    fun square(): Double {
        return PI * radius * radius
    }
}

fun main() {
    val circle = Circle(4.0)

    println("Площадь круга %.1f".format(circle.square()))
    println("Длина окружность %.1f".format(circle.circumference()))
}