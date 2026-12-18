package lesson_20

const val MAX_HEALTH = 100

class Gamer(
    val name: String,
    var health: Int,
)

fun main() {
    val trx = Gamer(name = "Trx", health = 50)
    val healingPotion: (Gamer) -> String = {gamer -> gamer.health += 20
        "Healing ${gamer.name}; HP: ${gamer.health}"}

    println(healingPotion(trx))
}
