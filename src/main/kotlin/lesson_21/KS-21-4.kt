package lesson_21

import java.io.File

fun File.writePhrase(phrase: String) {
    val oldData = this.readText()
    this.writeText(phrase)
    this.appendText(oldData)
}