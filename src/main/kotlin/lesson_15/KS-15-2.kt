package lesson_15

abstract class WeatherStationStats {
    open var temperature: Int = 0
    open var precipitationAmount:Int = 0
}

class Temperature(temp: Int) : WeatherStationStats() {
    override var temperature = temp
}

class PrecipitationAmount(precipitation: Int) : WeatherStationStats() {
    override var precipitationAmount = precipitation
}

class WeatherServer {
    fun getData(obj: Temperature) {
        println("Температура: ${obj.temperature}")
    }

    fun getData(obj: PrecipitationAmount) {
        println("Среднее кол-во осадков: ${obj.precipitationAmount}")
    }
}

fun main() {
    val temperature: Temperature = Temperature(10)
    val precipitation: PrecipitationAmount = PrecipitationAmount(8)

    WeatherServer().getData(temperature)
    WeatherServer().getData(precipitation)
}