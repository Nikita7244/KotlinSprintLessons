package lesson_17

class Package(
    private val num: Int,
    location: String,
) {
    var counterLocation: Int = 0
    var location: String = location
        set(value) {
            field = value
            counterLocation++
        }
}

fun main() {
    val pack = Package(1, "Склад")

    println("Счетчик: ${pack.counterLocation}. Локация: ${pack.location}")

    pack.location = "Транспортная компания"
    println("Счетчик: ${pack.counterLocation}. Локация: ${pack.location}")


}