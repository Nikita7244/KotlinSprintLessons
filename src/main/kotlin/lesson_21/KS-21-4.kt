package lesson_21

import java.io.File

fun File.writePhrase(phrase: String) {
    if (this.exists()) {
        val oldData = this.readText()
        this.writeText(phrase.lowercase())
        this.appendText("\n" + oldData)
    } else println("File not exists")
}