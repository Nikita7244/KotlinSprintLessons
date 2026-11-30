const val KELVIN = 273

class Wheather4(
    dayTemp: Int,
    nightTemp: Int,
    isPrecipitation: Boolean,
) {
    val dayT: Int = dayTemp - KELVIN
    val nightT: Int = nightTemp - KELVIN
    val isPrecipitation: Boolean = isPrecipitation

    init {
        require(dayT >= -273 && nightT >= -273) { println("Температура ниже абсолютного нуля")}

        println("Температура днем: $dayT, температура ночью: $nightT, наличие осадков в течение суток: $isPrecipitation")
    }
}

fun main() {
    val forecast1 = Wheather4(290, 280, true)
    val forecast2 = Wheather4(277, 270, false)
}
