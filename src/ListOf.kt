fun main() {
    val months = listOf("Python","Kotlin","C#","C++","Java")
    println(months[0])
    println(months.size)
    println("Kotlin" in months)
    val daysInMonth = listOf(31,28,31,30,31,30,31,31,30,31,30,31)
    print("Введите номер месяца (1-12): ")
    val input = readln().toInt()
    if (input in 1..12){
        val days = daysInMonth[input-1]
        println("В этом месяце $days дней.")
    }
    else {
        println("Некорректный номер месяца.")
    }
    val lowerCaseLetter: Char ='a'
    val upperCaseLetter: Char = 'Q'
    val number: Char = '1'
    val spacr: Char = ' '
    val dollar: Char = '$'
    val ch = '\u0040'
    println(ch)
    var ch1 = 'A'
    println(ch1.code)
    val num = 97
    println(num.toChar())
    val ch2: Char = readln().first()
    val ch3 = 'b'
    val ch4 = ch2 + 1
    val ch5 = ch4 - 2
    ch1+=10
    println(ch1)
    println(++ch1)
    println(++ch1)
    println(--ch1)
    println('a' < 'c')
    println('x' >= 'z')
    println('D' == 'D')
    println('Q' != 'q')
    println('A' < 'a')
    val one = '1'
    val isDigit = one.isDigit()
    val isLetter = one.isLetter()
    val capital = 'A'
    val small = 'e'
    val isLetterOrDigit = capital.isLetterOrDigit()
    val isUpperCase = capital.isUpperCase()
    val isLowerCase = capital.isLowerCase()
    val capitalEString = small.uppercase()
    val capitalE = small.uppercaseChar()
}