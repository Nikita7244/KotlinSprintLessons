package lesson_18

class CRM(
    val num: Int,
) {

//    fun addProduct(product: String) {
//        listOfProducts.add(product)
//    }
//
//    fun addProduct(product: List<String>) {
//        for (item in product) {
//            listOfProducts.add(item)
//        }
//    }

    fun printInfo(product: String) {
        println("Заказан товар: $product")
    }

    fun printInfo(products: List<String>) {
        println("Заказаны следующие товары: ${products.joinToString(", ")}")
    }
}

fun main() {
    val order1 = CRM(1)
    val order2 = CRM(2)

    order1.printInfo("Milk")
    order2.printInfo(listOf("Milk", "Tea", "Bread"))
}
