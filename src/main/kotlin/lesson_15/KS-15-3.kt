package lesson_15

abstract class Forum(val name: String) {
    abstract fun readForum()
    abstract fun writeForum()
}

class User(name: String)  : Forum(name) {
    override fun readForum() {
        println("Пользователь $name читает форум")
    }

    override fun writeForum() {
        println("Пользователь $name пишет на форум")
    }
}

class Admin(name: String)  : Forum(name) {
    override fun readForum() {
        println("Администратор $name читает форум")
    }

    override fun writeForum() {
        println("Администратор $name пишет на форум")
    }

    fun deleteUser(user: User) {
        println("Администратор: $name удалил пользователя ${user.name}")
    }

    fun deleteMessage() {
        println("Администратор: $name удалил сообщение")
    }
}

fun main() {
    val admin = Admin("Pavel")
    val user = User("Roma")

    admin.readForum()
    admin.writeForum()
    admin.deleteMessage()
    admin.deleteUser(user)
}