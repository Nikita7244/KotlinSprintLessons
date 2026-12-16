package lesson_18

abstract class Package {
    abstract fun packageSquare(): Int
}

class Parallelepiped (
    val a: Int,
    val b: Int,
    val c: Int,
) : Package() {
    override fun packageSquare(): Int {
        return (a*b + a*c + b*c) * 2
    }
}

class Cube (
    val a: Int,
) : Package() {
    override fun packageSquare(): Int {
        return a * a * 6
    }
}