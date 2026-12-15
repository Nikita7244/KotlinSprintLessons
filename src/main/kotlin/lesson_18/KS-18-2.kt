package lesson_18

abstract class Dice {
    abstract val edge: Int
    abstract fun roll()
}

class Dice4 : Dice() {
    override val edge = 4
    override fun roll() {
        println("Брошен кубик с $edge гранями. Выпало: ${(1..edge).random()}")
    }
}

class Dice6 : Dice() {
    override val edge = 6
    override fun roll() {
        println("Брошен кубик с $edge гранями. Выпало: ${(1..edge).random()}")
    }
}

class Dice8 : Dice() {
    override val edge = 8
    override fun roll() {
        println("Брошен кубик с $edge гранями. Выпало: ${(1..edge).random()}")
    }
}

fun main() {
    val dice6: Dice6 = Dice6()
    val dice4: Dice4 = Dice4()
    val dice8: Dice8 = Dice8()

    val diceList: List<Dice> = listOf(dice4, dice6, dice8)

    for (item in diceList) {
        item.roll()
    }
}