fun main() {

    var motorscar = Array(3) { petrolcar("1", 1, 0.0) }
    var elcar = Array(3) { ElectricCar("1", 1, 0.0) }

    for (i in 0..2) {
        println("выбери тип авто ( 1 - бенз, 2 - электро)")
        var type = readln().toInt()
        when (type) {
            1 -> {
                println("\n---Моторные автомобили${i + 1}---")
                print("марка: ")
                motorscar[i].brand = readln()
                print("мощность: ")
                motorscar[i].power = readln()!!.toInt()
                print("стоимость: ")
                motorscar[i].cost = readln()!!.toDouble()
                for (cars in motorscar) {
                    cars?.info()
                    println("дорогой? ${if (cars?.isExpensive() == true) "да" else "нет"} ")
                    println("категория: ${cars?.powerlevel()}")
                }
            }
            2 -> {
                println("\n---Електрические автомобили${i + 1}---")
                print("марка: ")
                elcar[i].brand = readln()
                print("мощность: ")
                elcar[i].power = readln()!!.toInt()
                print("стоимость: ")
                elcar[i].cost = readln()!!.toDouble()
                for (cars in elcar) {
                    cars?.info()
                    println("дорогой? ${if (cars?.isExpensive() == true) "да" else "нет"} ")
                    println("категория: ${cars?.powerlevel()}")
                }
            }
            else -> print("ошибка")
        }
    }
}




