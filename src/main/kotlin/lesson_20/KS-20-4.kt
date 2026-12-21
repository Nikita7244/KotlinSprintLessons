package lesson_20

fun main() {
    val elementList = listOf("Кнопка", "Мышка", "Мячик")

    val lambdaList = elementList.withIndex().map{
        if (it.index > 0 && it.index % 2 == 0){
            {println("Нажми")}
        } else {
            {println("Нажат элемент ${it.value}")}
        }
    }

    lambdaList.forEach{it()}
}
