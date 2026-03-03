fun main(){
    try {
        print("Введите число = ")
        val x: Double = readLine()!!.toDouble()
            when {
                x >= Double.MIN_VALUE && x <= 7 -> println("x = ${-3*x+9}")
                x > 7 && x <= Double.MAX_VALUE -> println("x = ${1/(x-7)}")
            }
    }
    catch (e:NumberFormatException) {
        println("Вы ввели не число")
    }
}