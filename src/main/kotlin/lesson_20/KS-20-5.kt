package lesson_20

class Robot {
    private val phraseArray: Array<String> =
        arrayOf("Привет! Я макс", "Так тик поп", "Лови маслину", "Тебя то я и ждал", "И-хой!")
    private var isModifier = false
    private var modify: (String) -> String = {""}

    fun say() {
        if (isModifier) {
            println(modify(phraseArray.random()))
        } else {
            println(phraseArray.random())
        }
    }

    fun setModifier(lam: (String) -> String) {
        isModifier = true
        modify = lam
    }
}

fun main() {
    val robot = Robot()

    robot.say()
    robot.setModifier({it: String -> it.reversed()})
    robot.say()
}
