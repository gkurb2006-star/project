class Car(
    carName: String, carSpeed:
    int, val brand: String, val horse_power: Int 
): Transport(carName, carSpeed){
    var healthPoint: Int = 3
    fun beep(){
        println("$brand: Бил!")
    }

    override fun start(){
        println("$brand $name:Запуск двигателя $horse_power л.с")
    }

    fun collision(enemy: Enemy){
        if ((this.x==enemy.x) and (this.y== enemy.y))
        healthPoint--
        println("$brand: Столкнулся! Здоровье:100")
        if (healthPoint == 0){
            ptintln("$brand: Унистожен!")
        }
    }
}