package lesson_22

class RegularBook(val title: String, val author: String)

data class DataBook(val title: String, val author: String)

fun main() {
    val book1 = RegularBook("Kotlin", "Jef")
    val book2 = RegularBook("Kotlin", "Jef")

    val book3 = DataBook("C/C++", "Brain")
    val book4 = DataBook("C/C++", "Brain")

    println("book1 == book2: ${book1 == book2}") // false
    println("book3 == book4: ${book3 == book4}") // true. Так как у data class автоматически генерируется метод equals
}
