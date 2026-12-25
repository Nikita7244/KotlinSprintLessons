package lesson_22

data class GalacticGuide(
    val name: String,
    val description: String,
    val date: String,
    val distance: Double,
)

fun main() {
    val galacticGuide = GalacticGuide(
        "Alpha Centauri",
        "Альфа Центавра — ближайшая к Солнечной системе тройная звёздная система, расположенная в созвездии Центавра.",
        "23:00 25.12.2099",
        4.37
    )

    val (galacticName, galacticDescription, galacticDate, galacticDistance) = galacticGuide

    println(galacticName)
    println(galacticDescription)
    println(galacticDate)
    println(galacticDistance)
}
