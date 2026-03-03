fun main(){
    try {
        print("Введите трёхзначное число = ")
        val x: Int = readLine()!!.toInt()
        if (x < 100 || x > 999)
        {
            println("Число не трёхзначное")
        }
        val one = x / 100
        val two = (x / 10) % 10
        val three = x % 10
        if (one == three)
        {
            println("Число является палиндромом")
        }
        else
        {
            println("Число НЕ является палиндромом")
        }
    }
    catch (e:NumberFormatException) {
        println("Вы ввели не число")
    }
}