package lesson_20

class Gamer2(
    val hasKey: Boolean,
)

fun main() {
    val gamer2 = Gamer2(hasKey = true);
    {it: Gamer2 -> if (it.hasKey) println("Игрок открыл дверь") else println("Дверь заперта") }(gamer2)
}
