package lesson_22

class RegularBook2(val title: String, val author: String)

data class DataBook2(val title: String, val author: String)

fun main() {
    val book1 = RegularBook2("Kotlin", "Kola")
    val book2 = DataBook2("C/C++", "Jain")

    println(book1) // RegularBook@
    println(book2) // DataBook2(title=C/C++, author=Jain), так как у data class автоматически генерируется метод toString
}