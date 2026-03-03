fun main(){
    try {
        print("Введите длину 1 конверта = ")
        val a: Double = readLine()!!.toDouble()
        if (a < 0)
        {
            println("Значение не может быть отрицательным")
            return
        }
        print("Введите ширину 1 конверта = ")
        val b: Double = readLine()!!.toDouble()
        if (b < 0)
        {
            println("Значение не может быть отрицательным")
            return
        }
        print("Введите длину 2 конверта = ")
        val c: Double = readLine()!!.toDouble()
        if (c < 0)
        {
            println("Значение не может быть отрицательным")
            return
        }
        print("Введите ширину 2 конверта = ")
        val d: Double = readLine()!!.toDouble()
        if (d < 0)
        {
            println("Значение не может быть отрицательным")
            return
        }
        val var1 = (a <= c && b <= d) || (a <= d && b <= c)
        val var2 = (c <= a && d <= b) || (c <= b && d <= a)
        if (var1 || var2) {
            println("Можно вложить 1 конверт в другой")
        }
        else {
            println("Нельзя вложить ни один конверт в другой")
        }
    }
    catch (e:NumberFormatException) {
        println("Вы ввели не число")
    }
}