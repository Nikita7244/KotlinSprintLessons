package lesson_17

class Folder(
    name: String,
    val numfiles: Int,
    val isSecret: Boolean,
) {
    val name: String = name
        get() {
        if(!isSecret) return "Скрытая папка. Количество файлов: 0"
        else return "Имя: $field. Количество файлов: $numfiles"
        }
}

fun main() {
    val dir1 = Folder("Avc", 7, false)
    val dir2 = Folder("DFR", 9, true)

    println(dir1.name)
    println(dir2.name)
}