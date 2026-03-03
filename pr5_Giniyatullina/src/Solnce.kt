fun main(){
    try {
    var x1: Double
    print("Введите 1 число = ")
    x1 = readLine()!!.toDouble()
    val x2: Double
    print("Введите 2 число = ")
    x2 = readLine()!!.toDouble()
    if (x1 > x2)
    {
        println("Первое число = ${x1 + 1}")
        println("Второе число = ${x2}")
    }
        else if (x2 > x1)
    {
        println("Первое число = ${x1}")
        println("Второе число = ${x2 + 1}")
    }
        else if (x2 == x1)
    {
            x1 = Math.pow(x1, 3.00)
        println("Первое число = ${x1}")
        println("Второе число = ${x2}")
    }
        else
    {
        println("Введите число")
    }
}
    catch (e:NumberFormatException) {
        println("Вы ввели не число")
    }
}