package lesson_21

fun String.voweCount(): Int {
    val vowes = "aeiouy"
    return count { it.lowercase() in vowes}
}

fun main() {
    println("Hello World".voweCount())
}
