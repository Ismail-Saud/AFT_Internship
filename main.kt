// fun main () {
    // var name = "Ismail"
    // name = "Saud"
    // println("Hello! " + name)
    // println("Hello, World!")

    // val x = 10
    // val y = 10
    // println("The value of x is: " + x)
    // println(x==y)

    // println("Is x greater than y? ${x>y}")

    // println("Is x greater than y? " + (x>y))

    // println("Is x greater than 5 and less than 15? " + (x>5 && x<15))
    // println("Is x less than 5 or greater than 15? " + (x<5 || x>15)) // priority of && is higher than ||

//     println("Enter a number: ")
//     val number = readln()
//     throw Exception("This is an exception message.")
//     val numberInt = number.toInt()

    // val checkNumber = if (numberInt != null) {
    //     println("You entered: " + numberInt)
    //     if (numberInt % 2 == 0) {
    //         println("The number is even.")
    //     } else {
    //         println("The number is odd.")
    //     }
    // } else {
    //     println("Invalid input. Please enter a valid number.")
    // }    

    // when {
    //     numberInt == null -> println("Invalid input. Please enter a valid number.")
    //     numberInt % 2 == 0 -> println("The number is even.")
    //     else -> println("The number is odd.")
    // }

    // when (numberInt) {
    //     null -> println("Invalid input. Please enter a valid number.")
    //     in 1..10 -> println("The number is between 1 and 10.")
    //     in 11..20 -> println("The number is between 11 and 20.")
    //     else -> println("The number is outside the range of 1 to 20.")
    // }

//     var txt = "Hello my name is Ismail and I am learning Kotlin."
//     var txt2 = "Hello my name is Ramish and I am becoming a doctor"

//     println(txt.compareTo(txt2))

//     println("Length of txt string is : " + txt.length)
//     println("Index of 'Ismail' in txt is : " + txt.indexOf("Ismail"))

//     println(txt.uppercase())
// }

// fun main() {
    // val favNumbers = intArrayOf(3, 7, 9, 15, 21)
    // println(favNumbers.contentToString())
    // for (i in favNumbers) {
    //     println("my favourite number is $i")
    // }

    // var i = 0

    // while (i < favNumbers.size) {
    //     println("my favourite number is ${favNumbers[i]}")
    //     i++
    // }

    // for (i in 0 until favNumbers.size) {
    //     println("my favourite number is ${favNumbers[i]}")
    // }

    // println("Reverse order:")

    // for (i in favNumbers.lastIndex downTo 0) {
    //     println("my favourite number is ${favNumbers[i]}")
    // }

    // var name = "Ismail"

    // var number = 12345

    // println(reversedString("Hello, World!"))
    // println(reversedString(name))

//     println(name.reversed())
//     println(number.reversed())
// }

// fun reversedString (str: String): String {
//     var reversed = ""
//     for (i in str.lastIndex downTo 0) {
//         reversed += str[i]
//     }
//     return reversed
// }

// fun String.reversed(): String {
//     var reversed = ""
//     for (i in this.lastIndex downTo 0) {
//         reversed += this[i]
//     }
//     return reversed
// }

// fun Int.reversed(): Int {
//     return this.toString().reversed().toInt()
// }

import kotlin.math.sqrt
fun main () {
    val Rectangle1 = Rectangle(
        width=3.0f,
        height=4.0f
    )
    println(Rectangle1.width)
    println(Rectangle1.height)
    println(Rectangle1.Area)
    println(Rectangle1.Diagonal)
}

class Rectangle (val width: Float, val height: Float) {
    val Area = width * height
    val Diagonal = sqrt((width * width + height * height))
}