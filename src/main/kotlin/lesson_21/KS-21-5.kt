package lesson_21

fun Map<String, Int>.maxCategory(): String? {
    return this.entries.maxByOrNull { it.value }?.key
}

fun main() {
    val xp = mapOf("strength" to 10, "agility" to 7, "intellect" to 15, "dexterity" to 15)
    println(xp.maxCategory())
}