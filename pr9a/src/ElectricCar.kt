class ElectricCar(var brand:String, var power:Int, var cost:Double)
{
    fun info() = println("электрический: $brand, $power л.с. , $cost руб.")
    fun isExpensive() = cost >1_000_000
    fun powerlevel() = if(power<150) "слабый" else "сильный"
}