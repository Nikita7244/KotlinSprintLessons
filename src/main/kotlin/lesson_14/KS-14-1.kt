package lesson_14

open class Liner (
    val name: String = "",
    var speed : Int = 0,
    var capacity: Int = 0,
    val carryingCapacity: Int = 0,
    ) {
    open fun printInfo() = println("Название корабля: $name. Скорость: $speed. Пассажировместимость: $capacity")
}

class CargoShip(
    name: String,
    speed: Int,
    capacity: Int,
    carryingCapacity: Int = 0,
    ): Liner(name, speed, capacity, carryingCapacity) {
    override fun printInfo() {
        super.printInfo()
        println("Грузоподъемность = $carryingCapacity")
    }
}

class Icebreaker (
    name: String,
    speed: Int,
    capacity: Int,
    val canBreakIce: Boolean,
): Liner(name, speed, capacity) {
    override fun printInfo() {
        super.printInfo()
        println("Возможность колоть лед: $canBreakIce")
    }
}

fun main() {
    val liner = Liner("Avrora", 14, 200)
    liner.speed++
    liner.printInfo()
    println()

    val cargo = CargoShip("Duwer", 10, 0, 130)
    cargo.capacity += 5
    cargo.printInfo()
    println()

    val iceBreaker = Icebreaker("Atom", 7, 40, true)
    iceBreaker.printInfo()
}
