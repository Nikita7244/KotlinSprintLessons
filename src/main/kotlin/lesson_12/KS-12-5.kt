package lesson_12

import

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
    val statistic: MutableList<Wheather5>

    for (i in 1..30) {
        if (random(i))
        statistic.add((11..27).random(), (2..15).random(), )


    }
}
