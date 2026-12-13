package lesson_16

private const val START_HP = 100
private const val DAMAGE = 30

class Gamer(private val name: String, private var power: Int = 0) {
    private var health: Int = START_HP
    private var isDeath: Boolean = false

    private fun death() {
        power = 0
        health = 0
        isDeath = true

        println("Игрок $name мертв")
    }

    fun heal() {
        if (!isDeath) {
            if (health + 20 > START_HP) health = START_HP
            else health += 20

            println("Вы восстановили здоровье до $health hp")
        } else {
            println("Вы мертвы. Лечение невозможно")
        }
    }

    fun heat() {
        if (health - DAMAGE > 0) health -= DAMAGE
        else death()

        println("Получено $DAMAGE единиц урона. Осталось hp $health")
    }
}

fun main () {
    val gamer1 = Gamer("Add", 10)

    gamer1.heat()
    gamer1.heat()
    gamer1.heal()
    gamer1.heat()
    gamer1.heat()
    gamer1.heal()
}
