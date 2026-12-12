package lesson_16

class Order(private val num: Int) {
    private var status: String = "Новый заказ"

    private fun changeStatus(newStatus: String) {
        this.status = newStatus
    }

    fun sendStatus(newStatus: String) {
        if (this.status != newStatus && newStatus.isNotEmpty()) {
            changeStatus(newStatus)
            println("Статус согласован с менеджером. Новый статус: \"$status\"")
        }
    }
}

fun main() {
    val order1 = Order(1)

    order1.sendStatus("В работе")
}