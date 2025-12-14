class Main(
    mainName: String,
    mainSpeed: Int,
    val damage: Int = 3
); Transport(mainName, mainSpeed){
    fun attack(car: Car){
        println("$name атакует ${car.brand}!")
    }
}
