package lesson_15

interface Flyable {
    fun fly()
}

interface Swimmable {
    fun swim()
}

class Carp : Swimmable {
    override fun swim() {
        println("Метод передвижения: плавает")
    }
}

class Seagull : Swimmable, Flyable {
    override fun swim() {
        println("Метод передвижения: плавает")
    }

    override fun fly() {
        println("Метод передвижения: летает")
    }
}

class Duck : Swimmable, Flyable {
    override fun swim() {
        println("Метод передвижения: плавает")
    }

    override fun fly() {
        println("Метод передвижения: летает")
    }
}

fun main() {
    val duck: Duck = Duck()
    val seagull: Seagull = Seagull()
    val carp: Carp = Carp()

    duck.fly()
    duck.swim()

    seagull.fly()
    seagull.swim()

    carp.swim()
}