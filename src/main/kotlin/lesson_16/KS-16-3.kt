package lesson_16

class User (private val login: String, private val password: String) {
    fun checkPassword(inputPassword: String) {

        if (inputPassword.equals(password)) {
            println("Пароль верный")
        } else {
            println("Неверный пароль")
        }
    }
}

fun main() {
    val user = User("Login", "PaSS")

    user.checkPassword("PaSS")
}
