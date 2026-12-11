package lesson_15

interface Movement {
    val vehicle: String

    fun startEngine() {
        println("Запуск двигателя $vehicle...")
        println("$vehicle. Двигатель запущен")
    }

    fun stopEngine() {
        println("$vehicle. Двигатель остановлен")
    }

    fun startMove() {
        println("$vehicle. Начато движение")
    }

    fun stopMove() {
        println("$vehicle. Движение закончено")
    }
}

interface TransportPass {
    var inCar: Int
    val maxInCar: Int

    fun boardPass(newPass: Int) {
        if (newPass + inCar > maxInCar) {
            println("В машине нет мест для посадки новых пассажиров")
        } else if (newPass == 1) {
            println("Посадка пассажира")
            inCar++
        } else {
            println("Посадка $newPass пассажиров")
            inCar += newPass
        }
    }

    fun leavePass(pass: Int) {
        if (inCar - pass < 0) {
            println("Покидают авто больше чем есть пассажиров")
        } else {
            inCar -= pass
            println("Высадка $pass пассажиров. Осталось $inCar пассажиров")
        }
    }
}

interface TransportCargo {
    var cargoInTruck: Double
    val maxCargo: Double

    fun boardCargo(newCargo: Double) {
        if (cargoInTruck + newCargo > maxCargo) {
            println("Нет места для нового груза")
        } else {
            println("Загружено %.1f т. груза".format(newCargo))
            cargoInTruck += newCargo
        }
    }

    fun leaveCargo(cargo: Double) {
        if (cargoInTruck - cargo < 0) {
            println("Нельзя выгрузить больше, чем есть груза")
        } else {
            cargoInTruck -= cargo
            println("Выгружено %.1f т. груза. Осталось %.1f".format(cargo, cargoInTruck))
        }
    }
}

class PassengerCar : Movement, TransportPass {
    override val vehicle: String = "Легковое авто"
    override var inCar: Int = 0
    override var maxInCar: Int = 3
}

class TruckCar : Movement, TransportCargo, TransportPass {
    override val vehicle: String = "Грузовое авто"
    override var cargoInTruck: Double = 0.0
    override var inCar: Int = 0
    override val maxInCar: Int = 1
    override val maxCargo: Double = 2.0
}

fun main() {
    val car = PassengerCar()
    val truck = TruckCar()

    car.startEngine()
    car.boardPass(6)
    car.boardPass(2)
    car.startMove()
    car.stopMove()
    car.leavePass(4)
    car.leavePass(2)
    car.boardPass(3)
    car.startMove()
    car.stopMove()
    car.leavePass(3)
    car.stopEngine()

    println()

    truck.startEngine()
    truck.boardCargo(1.5)
    truck.boardCargo(1.0)
    truck.boardCargo(0.5)
    truck.boardPass(2)
    truck.boardPass(1)
    truck.startMove()
    truck.stopMove()
    truck.leavePass(1)
    truck.leaveCargo(3.0)
    truck.leaveCargo(2.0)
    truck.stopEngine()
}