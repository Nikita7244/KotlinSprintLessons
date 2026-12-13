package lesson_17

class Ship(name: String) {
    var name: String = name
        set(value) = println("Имя коробля нельзя изменить")

    var avgSpeed: Int = 0
    var port: String = ""
}

fun main() {
    val ship = Ship("Gart")

    ship.name = "FERTY"
    ship.avgSpeed = 5
    ship.port = "spb"
}