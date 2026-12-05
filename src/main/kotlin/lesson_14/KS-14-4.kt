package lesson_14

abstract class CelestialBody {
    abstract val name : String
    abstract val isAtmosphere: Boolean
    abstract val isLanding: Boolean
}

class Satellite (
    override val name: String,
    override val isAtmosphere: Boolean,
    override val isLanding: Boolean,
) : CelestialBody() {}

class Planet (
    override val name: String,
    override val isAtmosphere: Boolean,
    override val isLanding: Boolean,
    val satellites: List<Satellite>,
) : CelestialBody() {
    fun printInfo() {
        println("Планета: $name, Спутники: ${satellites.map {it.name}.joinToString(", ")}")
    }
}

fun main() {
    val mars = Planet(
        name = "Mars",
        isAtmosphere = false,
        isLanding = true,
        satellites = listOf(
            Satellite("Figma",
                isAtmosphere = false,
                isLanding = false,),
            Satellite("Dert",
                isLanding = true,
                isAtmosphere = true)
        )
    )

    mars.printInfo()
}