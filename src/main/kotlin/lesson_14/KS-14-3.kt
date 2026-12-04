package lesson_14

const val PI = 3.1415926535

abstract class Figure {
    abstract val color: String

    abstract fun square(): Double
    abstract fun perimeter(): Double
}

class Circle(
    override val color: String,
    val radius: Double,
) : Figure() {
    override fun perimeter(): Double {
        return PI * radius * 2.0
    }

    override fun square(): Double {
        return PI * radius * radius
    }
}

class Rectangle(
    override val color: String,
    val width: Double,
    val height: Double,
) : Figure() {
    override fun perimeter(): Double {
        return (width + height) * 2.0
    }

    override fun square(): Double {
        return width * height
    }
}

fun main() {
    val listOfFigure = listOf<Figure>(
        Circle("Black", 4.0),
        Circle("White", 6.0),
        Circle("Black", 7.0),
        Rectangle("Black", 4.0, 2.0),
        Rectangle("White", 6.0, 8.0),
        Rectangle("White", 8.0, 9.0),
    )

    var sumPerimeterBlack = 0.0
    var sumSquareWhite = 0.0

    for (figure in listOfFigure) {
        if (figure.color.equals("Black")) {
            sumPerimeterBlack += figure.perimeter()
        } else {
            sumSquareWhite += figure.square()
        }
    }

    println("Сумма периметров черных фигур: %.2f".format(sumPerimeterBlack))
    println("Сумма площадей белых фигур: %.2f".format(sumSquareWhite))
}
