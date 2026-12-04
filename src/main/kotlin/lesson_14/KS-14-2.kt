open class Liner (
    val name: String = "",
    open val speed : Int = 15,
    open val capacity: Int = 100,
    open val carryingCapacity: Int = 20,
) {
    open fun printInfo() = println("Название корабля: $name. Скорость: $speed. Пассажировместимость: $capacity")
    open fun startBoot() = println("Для посадки людей выдвинут горизонтальный трап со шкафута")
    open fun stopBoot() = println("Посадка завершена. Горизонтальный трап убран на шкафут")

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

    override fun startBoot() {
        println("Для загрузки запущен погрузочный кран")
    }

    override fun stopBoot() {
        println("Загрузка завершена. Погрузочный кран остановлен")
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

    override fun startBoot() {
        println("Для загрузки открыты грузовые ворота в корме")
    }

    override fun stopBoot() {
        println("Загрузка завершена. Ворота закрыты")
    }
}

fun main() {
    val liner = Liner("Avrora")
    liner.printInfo()
    liner.startBoot()
    liner.stopBoot()
    println()

    val cargo = CargoShip("Duwer", 10, 0, 130)
    cargo.printInfo()
    cargo.startBoot()
    cargo.stopBoot()
    println()

    val iceBreaker = Icebreaker("Atom", 7, 40, true)
    iceBreaker.printInfo()
    iceBreaker.startBoot()
    iceBreaker.stopBoot()
}
