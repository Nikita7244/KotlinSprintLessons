package lesson_12

class wheather() {
    var nightTemp: Int = 999
    var dayTemp: Int = 888
    var isPrecipitation: Boolean = false

    fun printData() {
        println("Температура днем: $dayTemp, температура ночью: $nightTemp, наличие осадков в течение суток: $isPrecipitation")
    }
}

fun main() {
    val forecast1 = wheather()
    val forecast2 = wheather()

    forecast1.printData()
    forecast2.printData()

    forecast1.dayTemp = 17
    forecast2.dayTemp = 10

    forecast1.nightTemp = 7
    forecast2.nightTemp = 2

    forecast1.isPrecipitation = true
    forecast2.isPrecipitation = false

    forecast1.printData()
    forecast2.printData()
}
