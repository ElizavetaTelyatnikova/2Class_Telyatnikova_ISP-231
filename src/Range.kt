fun main(){
    val numbers = 1..100
    val symbol = 'a'..'z'
    print("Введите ваш уровень: ")
    val level = readln().toInt()
    if (level in 1..50){
        println("Уровень $level соответсвует требованиям! Вы можете зайти в данж!")
    }
    else{
        println("Высокий уровень! Вход запрещён!")
    }
    val m = 'z' downTo 'a'
    val m1 = 5 until 11
    val m3 = 10..50 step 3

}