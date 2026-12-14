package lesson_17

class Folder(
    name: String,
    numfiles: Int,
    val isSecret: Boolean,
) {
    private var _numfiles: Int = numfiles
    val numfiles: Int
        get() {
            if (isSecret) return 0
            else return _numfiles
        }

    val name: String = name
        get() {
            if (isSecret) return "Скрытая папка"
            else return "Имя: $field"
        }
}

fun main() {
    val dir1 = Folder("Avc", 7, false)
    val dir2 = Folder("DFR", 9, true)

    println("${dir1.name}. Количество файлов: ${dir1.numfiles}")
    println("${dir2.name}. Количество файлов: ${dir2.numfiles}")
}