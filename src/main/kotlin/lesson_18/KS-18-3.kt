package lesson_18

abstract class Animal(
    val name: String,
    val typeOfEat: String
) {
    open fun eat() {
        println("$name -> ест $typeOfEat")
    }

    open fun sleep() {
        println("$name -> спит")
    }
}

class Fox(
    name: String,
    typeOfEat: String,
) : Animal(name, typeOfEat) {}

class Dog (
    name: String,
    typeOfEat: String,
) : Animal(name, typeOfEat) {}

class Cat (
    name: String,
    typeOfEat: String,
) : Animal(name, typeOfEat) {}

fun main() {
    val fox = Fox("Лиса", "ягоды")
    val dog = Dog("Собака", "кости")
    val cat = Cat("Кошка", "рыбу")

    val animals : List<Animal> = listOf<Animal>(fox, dog, cat)

    for (animal in animals) {
        animal.eat()
    }
}