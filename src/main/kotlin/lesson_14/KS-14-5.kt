package lesson_14

open class Message(
    val id: Int, val author: String, val text: String
) {

}

class ChildMessage(id: Int, author: String, text: String, val parentMessageId: Int) : Message(id, author, "\t" + text) {

}

class Chat(
    val name: String,
    val id: Int,
) {
    val listOfMessage: MutableList<Message> = mutableListOf()

    fun addMessage(author: String, text: String) {
        listOfMessage.add(Message(listOfMessage.size + 1, author, text))
    }

    fun addThreadMessage(author: String, text: String, parentMessageId: Int) {
        listOfMessage.add(ChildMessage(listOfMessage.size + 1, author, text, parentMessageId))
    }

    fun printChat() {
        val newList = listOfMessage.groupBy { mes ->
            if (mes is ChildMessage) mes.parentMessageId
            else mes.id
        }

        newList.values.forEach {
            it.forEach { message ->
                if (message is ChildMessage) {
                    println("${message.text} | Author: ${message.author}; Id: ${message.id}; Pid: ${message.parentMessageId}")
                } else println("${message.text} | Author: ${message.author}; Id: ${message.id};")
            }
        }
    }
}

fun main() {
    val cars = Chat("Cars", 1)

    cars.addMessage("Pavel", "Hello! My name is Pavel")
    cars.addMessage("Maxim", "Hello Pavel! My name is Max")

    cars.addThreadMessage("Leon", "Hello Pavel! I`m Leon", 1)

    cars.addMessage("Pavel", "What type of cars do you like?")
    cars.addMessage("Maxim", "My favorite type is Jeep")

    cars.addThreadMessage("Olla", "Hello Pavel! I`m Olla", 1)
    cars.addThreadMessage("Olla", "I`m very like sedan", 4)

    cars.printChat()
}
