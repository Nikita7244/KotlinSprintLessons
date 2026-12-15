package lesson_18

open class Dice {
    open fun roll() {
        println("Классический кубик брошен. Выпало: ${(1..6).random()}")
    }
}

class Dice4 : Dice() {
    override fun roll() {
        println("Брошен кубик с 4 гранями. Выпало: ${(1..4).random()}")
    }
}

class Dice8 : Dice() {
    override fun roll() {
        println("Брошен кубик с 8 гранями. Выпало: ${(1..8).random()}")
    }
}

fun main() {
    val classicDice: Dice = Dice()
    val dice4: Dice4 = Dice4()
    val dice8: Dice8 = Dice8()

    val diceList: List<Dice> = listOf(dice4, classicDice, dice8)

    for (item in diceList) {
        item.roll()
    }
}