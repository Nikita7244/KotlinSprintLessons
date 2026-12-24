package lesson_22

data class Car(val brand: String, val model: String, val year: Int)

fun main() {
    val car = Car("Volvo", "V70", 2024)
    val (brand, model, year) = car
    println("Brand: $brand, Model: $model, Year: $year")
}