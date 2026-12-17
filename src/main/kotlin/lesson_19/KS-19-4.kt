package lesson_19

enum class Ammo(val damage: Int) {
    BLUE(5),
    GREEN(10),
    RED(20)
}

class Tank {
    private var damage = 0

    fun reload(typeAmmo : Ammo) = when (typeAmmo) {
        Ammo.BLUE -> {
            damage = Ammo.BLUE.damage
        }
        Ammo.GREEN -> {
            damage = Ammo.GREEN.damage
        }
        Ammo.RED -> {
            damage = Ammo.RED.damage
        }
    }

    fun shoot() {
        println("Высстрел! Нанесен урон: $damage")
    }
}

fun main() {
    val tank = Tank()
    tank.reload(Ammo.BLUE)
    tank.shoot()

    tank.reload(Ammo.GREEN)
    tank.shoot()

    tank.reload(Ammo.RED)
    tank.shoot()
}