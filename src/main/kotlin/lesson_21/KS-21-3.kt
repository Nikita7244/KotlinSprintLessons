package lesson_21

class Player(
    val name: String,
    val health: Int,
    val maxHealth: Int,
)

fun Player.isHealthy(): Boolean = this.health == this.maxHealth

fun main() {
    val player = Player("John Smith", 28, 28)
    val player2 = Player("Aboba", 28, 100)

    println(player.isHealthy())
    println(player2.isHealthy())

}