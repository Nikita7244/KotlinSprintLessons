package lesson_21

fun String.vowelCount(): Int {
    val vowels = "aeiou"
    return count { it.lowercase() in vowels}
}

fun main() {
    println("Hello World".vowelCount())
}
