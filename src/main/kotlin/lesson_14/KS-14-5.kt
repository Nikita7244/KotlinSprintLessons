package lesson_14

open class Message(
    val id: Int, val author: String, val text: String
) {

}

class ChildMessage(id: Int, author: String, text: String, val parentMessageId: Int) : Message(id, author, text) {

}

class Chat(
    val name: String,
    val id: Int,
) {
    val listOfMessage: MutableList<Message> = mutableListOf()

    fun addMessage(text: String, author: String) {
        listOfMessage.add(Message(listOfMessage.size + 1, author, text))
    }

    fun addThreadMessage(text: String, author: String, parentMessageId: Int) {
        if (parentMessageId > listOfMessage.size) {
            println("Ссылка на несуществующее сообщение!")
        }
        else listOfMessage.add(ChildMessage(listOfMessage.size + 1, author, text, parentMessageId))
    }

    fun printChat() {
        val newList = listOfMessage.groupBy { mes ->
            if (mes is ChildMessage) mes.parentMessageId
            else mes.id
        }

        newList.values.forEach {
            it.forEach { message ->
                if (message is ChildMessage) {
                    println("${"\t" + message.text} | Author: ${message.author}; Id: ${message.id}; Pid: ${message.parentMessageId}")
                } else println("${message.text} | Author: ${message.author}; Id: ${message.id};")
            }
        }
    }
}

fun main() {
    val cars = Chat("Cars", 1)

    cars.addMessage( "Hello! My name is Pavel", "Pavel",)
    cars.addMessage( "Hello Pavel! My name is Max", "Maxim")

    cars.addThreadMessage( "Hello Pavel! I`m Leon", "Leon", 1)

    cars.addMessage( "What type of cars do you like?", "Pavel")
    cars.addMessage( "My favorite type is Jeep", "Maxim")

    cars.addThreadMessage( "Hello Pavel! I`m Olla", "Olla",1)
    cars.addThreadMessage( "I`m very like sedan", "Olla",4)

    cars.printChat()
}
