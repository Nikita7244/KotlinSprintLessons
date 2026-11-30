package lesson_12

class Wheather2(
    var nightTemp: Int,
    var dayTemp: Int,
    var isPrecipitation: Boolean,
) {
    fun printData() {
        println("Температура днем: $dayTemp, температура ночью: $nightTemp, наличие осадков в течение суток: $isPrecipitation")
    }
}

fun main() {
    val forecast1 = Wheather2(17, 7, true)
    val forecast2 = Wheather2(10, 2, false)

    forecast1.printData()
    forecast2.printData()
}
