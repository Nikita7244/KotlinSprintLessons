package lesson_20

class Gamer2(
    val hasKey: Boolean,
)

fun main() {
    val gamer = Gamer2(hasKey = true);
    val gamer2 = Gamer2(hasKey = false);

   val openDoor: (Gamer2) -> String = {if (it.hasKey) "Игрок открыл дверь" else "Дверь заперта" }

    println(openDoor(gamer))
    println(openDoor(gamer2))
}
