package lesson_19

enum class Fish {
    GUPPY,
    ANGELFISH,
    GOLDFISH,
    SIAMESE_FIGHTING_FISH
}

fun main() {
    println("Можно добавить следующих рыб в аквариум: ${Fish.values().joinToString(", ")}")
}
