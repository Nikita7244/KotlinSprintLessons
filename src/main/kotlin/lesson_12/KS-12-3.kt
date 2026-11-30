package lesson_12

const val KELVIN = 273

class Wheather3(
    dayTemp: Int,
    nightTemp: Int,
    isPrecipitation: Boolean,
) {
    val dayT: Int = dayTemp - KELVIN
    val nightT: Int = nightTemp - KELVIN
    val isPrecipitation: Boolean = isPrecipitation

    fun printData() {
        println("Температура днем: $dayT, температура ночью: $nightT, наличие осадков в течение суток: $isPrecipitation")
    }
}

fun main() {
    val forecast1 = Wheather3(283, 280, true)
    val forecast2 = Wheather3(277, 270, false)

    forecast1.printData()
    forecast2.printData()
}
