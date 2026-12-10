package lesson_15

abstract class Forum {
    abstract fun readForum()
    abstract fun writeForum()
}

class User(val name: String)  : Forum() {
    override fun readForum() {
        println("Пользователь $name читает форум")
    }

    override fun writeForum() {
        println("Пользователь $name пишет на форум")
    }
}

class Admin(val name: String)  : Forum() {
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

    admin.readForum()
    admin.writeForum()
}