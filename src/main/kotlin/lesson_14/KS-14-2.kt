package lesson_14

open class Liner2(
    val name: String = "",
    open val speed: Int = 15,
    open val capacity: Int = 100,
    open val carryingCapacity: Int = 20,
) {
    open fun printInfo() =
        println("Название корабля: $name. Скорость: $speed. Пассажировместимость: $capacity. Грузоподъемность: $carryingCapacity")

    open fun startLoad() = println("Для посадки людей выдвинут горизонтальный трап со шкафута")
    open fun stopLoad() = println("Посадка завершена. Горизонтальный трап убран на шкафут")

}

class CargoShip2(
    name: String,
    override val speed: Int = 7,
    override val capacity: Int = 5,
    override val carryingCapacity: Int = 100,
) : Liner2(name) {

    override fun startLoad() {
        println("Для загрузки запущен погрузочный кран")
    }

    override fun stopLoad() {
        println("Загрузка завершена. Погрузочный кран остановлен")
    }
}

class Icebreaker2(
    name: String,
    override val speed: Int = 8,
    override val capacity: Int = 40,
    val canBreakIce: Boolean,
) : Liner2(name) {
    override fun printInfo() {
        super.printInfo()
        println("Возможность колоть лед: $canBreakIce")
    }

    override fun startLoad() {
        println("Для загрузки открыты грузовые ворота в корме")
    }

    override fun stopLoad() {
        println("Загрузка завершена. Ворота закрыты")
    }
}

fun main() {
    val liner = Liner2("Avrora")
    liner.printInfo()
    liner.startLoad()
    liner.stopLoad()
    println()

    val cargo = CargoShip2("Duwer", 10, 0, 130)
    cargo.printInfo()
    cargo.startLoad()
    cargo.stopLoad()
    println()

    val iceBreaker = Icebreaker2("Atom", 7, 40, true)
    iceBreaker.printInfo()
    iceBreaker.startLoad()
    iceBreaker.stopLoad()
}
