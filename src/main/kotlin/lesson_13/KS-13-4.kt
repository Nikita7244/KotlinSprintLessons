package lesson_13

class TelDirectory4(
    val number: Long?,
    val name: String,
    val nameOfCompany: String? = null,
) {
    fun printData() {
        println("Имя: $name | Номер: $number | Компания: ${nameOfCompany}")
    }
}

fun main() {
    val contactList: MutableList<TelDirectory4> = mutableListOf()

    do {
        var answer: String = ""

        println("Добавление контакта в телефонную книгу")
        println("Введите имя")
        val inputName = readln()

        println("Введите номер контакта")
        val inputNumber = readln()

        if (inputNumber.isEmpty()) {
            println("Номер не введен")
            println("Хотите ввести контакт заново?")
            answer = readln()
            continue
        }

        println("Введите имя компании")
        val inputNameOfCompany = readln()

        contactList += TelDirectory4(
            inputNumber.toLongOrNull(),
            inputName,
            if (inputNameOfCompany.isEmpty()) null else inputNameOfCompany)

        println("Добавить ещё один контакт?")
        answer = readln()

    } while (answer.equals("да", true))

    contactList.forEach { it.printData() }
}
