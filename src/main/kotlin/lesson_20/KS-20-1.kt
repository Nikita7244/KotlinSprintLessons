package lesson_20

fun main() {
    val greeting: (String) -> String = {userName -> "С наступающим Новым Годом, $userName!" }

    println(greeting("Павел"))
}
