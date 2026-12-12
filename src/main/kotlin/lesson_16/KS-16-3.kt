package lesson_16

class User (private val login: String, private val password: String) {
    fun checkPassword(inputPassword: String): Boolean {
        if (inputPassword.equals(password)) {
            return true
        } else {
            return false
        }
    }
}

fun main() {
    val user = User("Login", "PaSS")

    if (user.checkPassword("PaSS")) println("Пароль верный")
    else println("Неверный пароль")

}
