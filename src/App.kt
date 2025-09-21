fun main(){
    val number = 10
    println(number)
    println()
    print("Введите первое число: ")
    val number1 = readln().toInt()
    print("Введите второе число: ")
    val number2 = readln().toInt()
    if (number1 > number2) {
        println("Первое число больше")
    } else if (number1 == number2) {
        println("Числа равны")
    } else {
        println("Второе число больше")
    }
    val max = if (number1 > number2) number1 else number2
    println("Максимальное число: $max")
    val age = readln().toInt()
    val status = if (age >= 18) "Совершеннолетний" else "Несовершеннолетний"
    println(status)
    print("Введите урон: ")
    val yron = readln().toInt()
    print("Щит активен? (введите да или нет): ")
    val chit = readln()
    if (chit == "да"){
        println("Полученный урон: ${yron/2}")
    }
    else {
        println("Полученный урон: $yron")
    }
    print("Введите ваш уровень: ")
    val level = readln().toInt()
    print("У вас есть VIP-статус? (true/false): ")
    val hasVIP = readln().toBoolean()
    if ((level >= 30 && hasVIP) || level >= 50){
        println("Доступ разрешен!")
    }
    else {
        println("Доступ запрещен!")
    }
}