package lesson_22

class MainScreenViewModel() {
    data class MainScreenState(
        val data: String? = null,
        var isLoading: Boolean = false,
    )

    var state: MainScreenState = MainScreenState()

    fun loadData() {
        var localState = "отсутствие данных"
        while (localState != "наличие загруженных данных") {
            when (localState) {
                "отсутствие данных" -> {
                    localState = "загрузка данных"
                    state = state.copy(isLoading = true)
                }

                "загрузка данных" -> {
                    localState = "наличие загруженных данных"
                    state = state.copy(data = "Данные", isLoading = false)
                }

                else -> {
                    localState = "отсутствие данных"
                }
            }
        }
    }
}
