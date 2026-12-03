package lesson_14

open class Liner (
    val name: String = "",
    open val speed : Int = 15,
    open val capacity: Int = 100,
    open val carryingCapacity: Int = 20,
    ) {
    open fun printInfo() = println("Название корабля: $name. Скорость: $speed. Пассажировместимость: $capacity")
}

class CargoShip(
    name: String,
    override val speed: Int = 7,
    override val capacity: Int = 5,
    override val carryingCapacity: Int = 100,
    ): Liner(name) {
    override fun printInfo() {
        super.printInfo()
        println("Грузоподъемность = $carryingCapacity")
    }
}

class Icebreaker (
    name: String,
    override val speed: Int = 8,
    override val capacity: Int = 40,
    val canBreakIce: Boolean,
): Liner(name) {
    override fun printInfo() {
        super.printInfo()
        println("Возможность колоть лед: $canBreakIce")
    }
}

fun main() {
    val liner = Liner("Avrora")
    liner.printInfo()
    println()

    val cargo = CargoShip("Duwer", 10, 0, 130)
    cargo.printInfo()
    println()

    val iceBreaker = Icebreaker("Atom", 7, 40, true)
    iceBreaker.printInfo()
}
