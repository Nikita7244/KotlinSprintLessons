package lesson_13

class TelDirectory3(
    val number: Long,
    val name: String,
    val nameOfCompany: String? = null,
) {
    fun printData() {
        println("Имя: $name | Номер: $number | Компания: ${nameOfCompany}")
    }
}

fun main() {
    val contactList: List<TelDirectory3> = listOf(
        TelDirectory3(8_977_555_35_35, "Pavel", null),
        TelDirectory3(8_777_666_35_35, "Timur", null),
        TelDirectory3(8_926_666_23_34, "Artem", "null"),
        TelDirectory3(8_925_894_23_56, "Olga", "LeonRERT"),
        TelDirectory3(8_903_123_45_67, "Ded", "Roga"),
    )

    contactList.forEach { if (it.nameOfCompany != null) it.printData() }
}
