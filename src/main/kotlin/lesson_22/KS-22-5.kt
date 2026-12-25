package lesson_22

data class GalacticGuide(
    val name: String,
    val description: String,
    val date: String,
    val distance: Double,
)

fun main() {
    val galacticGuide = GalacticGuide(
        "Андромеда", "Моя галактика", "25.12.2099", 1.55
    )

    val (galacticName, galacticDescription, galacticDate, galacticDistance) = galacticGuide

    println(galacticName)
    println(galacticDescription)
    println(galacticDate)
    println(galacticDistance)
}