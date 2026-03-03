fun main(){
    try {
        var x: Int
        print("Введите возраст = ")
        x = readLine()!!.toInt()
        if (x >= 0 && x <= 150)
        {
            when (x) {
                in 0..2 -> println("младенец")
                in 3..11 -> println("Детство")
                in 12..17 -> println("Подросток")
                in 18..34 -> println("Молодость")
                in 35..59 -> println("Зрелость")
                in 60..74 -> println("Пожилой")
                in 75..150 -> println("Старость")
            }
        }
        else
        {
            println("Возраст выходит за границы")
        }
    }
    catch (e:NumberFormatException) {
        println("Вы ввели не число")
    }
}