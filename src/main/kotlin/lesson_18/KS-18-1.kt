package lesson_18

class CRM(val num: Int) {
    private val listOfProducts = mutableListOf<String>()

    fun addProduct(product: String) {
        listOfProducts.add(product)
    }

    fun addProduct(product: List<String>) {
        for (item in product) {
            listOfProducts.add(item)
        }
    }

    fun printInfo() {
        if (listOfProducts.size == 1) {
            println("Заказан товар: ${listOfProducts[0]}")
        } else {
            println("Заказаны следующие товары: ${listOfProducts.joinToString(", ")}")
        }

    }
}

fun main() {
    val order1 = CRM(1)
    val order2 = CRM(2)

    order1.addProduct("Milk")
    order2.addProduct(listOf("Milk", "Tea", "Silk"))

    order1.printInfo()
    order2.printInfo()
}
