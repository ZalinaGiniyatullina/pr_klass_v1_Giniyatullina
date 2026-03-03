fun main(){
    try {
        var x: Int
        print("Введите число = ")
        x = readLine()!!.toInt()
        if (x >= 0 && x <= 9)
        {
            when (x) {
                0 -> println("Ноль")
                1 -> println("Один")
                2 -> println("Два")
                3 -> println("Три")
                4 -> println("Четыре")
                5 -> println("Пять")
                6 -> println("Шесть")
                7 -> println("Семь")
                8 -> println("Восемь")
                9 -> println("Девять")
            }
        }
        else
        {
            println("Введите число от 0 до 9")
        }
    }
    catch (e:NumberFormatException) {
        println("Вы ввели не число")
    }
}