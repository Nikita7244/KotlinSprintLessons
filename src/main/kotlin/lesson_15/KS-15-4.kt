package lesson_15

abstract class Item {
    abstract val name: String
    abstract val count: Int
}

interface Searchable {
    fun search()
}

class Instrument (override val name: String, override val count: Int ) : Item(), Searchable {
    override fun search() {
        println("Выполняется поиск")
    }
}

class Components (override val name: String, override val count: Int) : Item() {}

fun main() {
    val guitar = Instrument("Guitar", 3)
    val string = Components("String", 10)

    guitar.search()
}
