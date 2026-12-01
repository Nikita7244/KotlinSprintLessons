package lesson_12

import kotlin.random.Random

class Wheather5(
    dayTemp: Int,
    nightTemp: Int,
    isPrecipitation: Boolean,
) {
    val dayT: Int = dayTemp
    val nightT: Int = nightTemp
    val isPrecipitation: Boolean = isPrecipitation
}

fun main() {
    val statistic: MutableList<Wheather5> = mutableListOf()

    for (i in 1..30) {
        val newDay = Wheather5((11..27).random(), (2..15).random(), Random.nextBoolean())
        statistic.add(newDay)
    }

    val dayTemp = statistic.map { it.dayT }
    val nightTemp = statistic.map { it.nightT }
    val precipitationDay = statistic.map { it.isPrecipitation }

    val avgDayTemp = dayTemp.average()
    val avgNightTemp = nightTemp.average()
    val countRainyDay = precipitationDay.count { it }

    println("Средняя температура днем: %.1f, средняя температура ночью: %.1f, количество дождливых дней: $countRainyDay".format(avgDayTemp, avgNightTemp))
}
