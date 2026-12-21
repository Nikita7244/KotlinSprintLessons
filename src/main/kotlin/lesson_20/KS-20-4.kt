package lesson_20

fun main() {
    val elementList = listOf("Кнопка", "Мышка", "Мячик", "Лопата")

    val lambdaList = elementList.map{
            {println("Нажат элемент ${it}")}
    }

    lambdaList.forEachIndexed { index, function ->
        if (index % 2 == 1) function()
    }
}
