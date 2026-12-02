package lesson_13

class TelDirectory5(
    val number: Long?,
    val name: String,
    val nameOfCompany: String? = null,
) {
    fun printData() {
        println("Имя: $name | Номер: $number | Компания: ${nameOfCompany}")
    }
}

fun main() {
    val contactList: MutableList<TelDirectory5> = mutableListOf()

    do {
        var answer: String = ""

        println("Добавление контакта в телефонную книгу")
        println("Введите имя")
        val inputName = readln()

        println("Введите номер контакта")
        var inputNumber: Long = 0
        try {
            inputNumber = readln().toLong()
        } catch (e: Exception) {
            println("Ошибка: ${e.message}")
            println("Хотите ввести контакт заново?")
            answer = readln()
            continue
        }

        println("Введите имя компании")
        val inputNameOfCompany = readln()

        contactList += TelDirectory5(
            inputNumber,
            inputName,
            if (inputNameOfCompany.isEmpty()) null else inputNameOfCompany)

        println("Добавить ещё один контакт?")
        answer = readln()

    } while (answer.equals("да", true))

    contactList.forEach { it.printData() }
}
