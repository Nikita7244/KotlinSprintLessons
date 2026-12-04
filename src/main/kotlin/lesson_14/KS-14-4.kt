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
    fun printInfo() : String = "Планета: $name, "
}