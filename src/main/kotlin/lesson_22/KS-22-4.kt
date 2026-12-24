package lesson_22

data class MainScreenViewModel(
    var data: String? = null,
    var isLoading: Boolean = false,
) {
    fun loadData(): MainScreenViewModel {
        when (this.data) {
            "отсутствие данных" -> {
                this.data = "загрузка данных"
                this.isLoading = true
                return MainScreenViewModel("отсутствие данных", isLoading = false)
            }

            "загрузка данных" -> {
                this.data = "наличие загруженных данных"
                this.isLoading = false
                return MainScreenViewModel("загрузка данных", isLoading = true)
            }

            else -> {
                this.data = "отсутствие данных"
                return MainScreenViewModel(null, false)
            }
        }
    }
}

fun main() {
    val screen = MainScreenViewModel()

    println(screen.loadData())
    println(screen)

    println(screen.loadData())
    println(screen)

    println(screen.loadData())
    println(screen)
}
