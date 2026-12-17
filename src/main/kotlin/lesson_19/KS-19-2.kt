package lesson_19

enum class Category(val description: String) {
    CLOTHES("Одежда"),
    STATIONERY("Канцелярские товары"),
    OTHER("Другое"), ;

    fun getDescription(): String {
        return description
    }
}

class Product(
    val id: Int,
    val name: String,
    val category: Category,
) {
    fun printInfo() {
        println("Id: $id, Name: $name, Category: ${category.getDescription()}")
    }
}

fun main() {
    val shirt = Product(1, "Футболка", Category.CLOTHES)
    val knife = Product(2, "Нож", Category.STATIONERY)
    val book  = Product(3, "Книга", Category.OTHER)

    shirt.printInfo()
    knife.printInfo()
    book.printInfo()
}
