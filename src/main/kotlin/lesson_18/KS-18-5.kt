package lesson_18

class Screen {
    fun drawRound(x: Int, y: Int) : String {
        return "Нарисован круг в координатах: ($x, $y)"
    }

    fun drawRound(x: Float, y: Float) : String {
        return "Нарисован круг в координатах: (%.1f, %.1f)".format(x, y)
    }

    fun drawSquare(x: Int, y: Int) : String {
        return "Нарисован квадрат в координатах: ($x, $y)"
    }

    fun drawSquare(x: Float, y: Float) : String {
        return "Нарисован квадрат в координатах: (%.1f, %.1f)".format(x, y)
    }

    fun drawPoint(x: Int, y: Int) : String {
        return "Нарисована точка в координатах: ($x, $y)"
    }

    fun drawPoint(x: Float, y: Float) : String {
        return "Нарисована точка в координатах: (%.1f, %.1f)".format(x, y)
    }
}