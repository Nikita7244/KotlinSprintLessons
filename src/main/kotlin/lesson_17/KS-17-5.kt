package lesson_17

class User(
    login: String,
    password: String,
) {
    var login: String = login
        set(value) {
            field = value
            println("Логин успешно изменен")
        }

    var password: String = password
        set(value) {
            println("Вы не можете изменить пароль")
        }
        get() = "*".repeat(field.length)
}

fun main() {
    val user = User("John Doe", password = "1234")

    println(user.login)

    user.password = "1111"
    println(user.password)

    user.login = "John"
    println(user.login)
}