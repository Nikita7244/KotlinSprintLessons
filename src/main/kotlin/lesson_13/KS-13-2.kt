package lesson_13

class TelDirectory2(
    val number: Long,
    val name: String,
    val nameOfCompany: String? = null,
) {
    fun printData() {
        println("Имя: $name\nНомер: $number\nКомпания: ${nameOfCompany ?: "<не указано>"}")
    }
}

fun main() {
    val contact = TelDirectory2(8_977_555_35_35, "Pavel")
    contact.printData()
}
