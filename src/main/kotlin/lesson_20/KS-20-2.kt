package lesson_20

class Gamer(
    val name: String,
    var health: Int,
    val maxHealth: Int,
)

fun main() {
    val trx = Gamer(name = "Trx", health = 50, 100)
    val healingPotion: (Gamer) -> String = {gamer -> gamer.health = gamer.maxHealth
        "Healing ${gamer.name}; HP: ${gamer.health}"}

    println(healingPotion(trx))
}
