package lesson_19

enum class Gender(val description: String) {
    MALE("Муж"),
    FEMALE("Жен"),
}

class Human(val name: String, val gender: Gender)

fun main() {
    val cardIndex: MutableList<Human> = mutableListOf()

    println(
        """Для ввода человека в картотеку необходимо ввести:
                |- Имя: С заглавной буквы, на кириллице
                |- Пол: Два варианта - Муж или Жен
    """.trimMargin()
    )

    for (i in 0..4) {
        var name: String
        var gender: Gender = Gender.FEMALE

        println("Добавление нового человека")

        do {
            println("Введите имя:")
            var isNameTrue = false
            name = readln()

            if (name.isNotEmpty() && name[0].isUpperCase()) isNameTrue = true
            else println("Неправильный формат имени. Попробуй ещё раз")
        } while (!isNameTrue)

        do {
            println("Введите пол:")
            var isGenderTrue = false
            val inputGender = readln()

            when (inputGender) {
                Gender.MALE.description -> {
                    gender = Gender.MALE
                    isGenderTrue = true
                }

                Gender.FEMALE.description -> {
                    gender = Gender.FEMALE
                    isGenderTrue = true
                }

                else -> println("Неправильный формат ввода пола. Попробуй ещё раз")
            }
        } while (!isGenderTrue)

        cardIndex.add(Human(name, gender))
    }

    println("Список картотеки:")
    cardIndex.forEach {
        println("Имя: ${it.name}; Пол: ${it.gender.description}")
    }
}