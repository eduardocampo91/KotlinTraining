fun main() {
    val countOfApples: Float = 10f
    val countOfPeople: Float = 4f
    val result = countOfApples / countOfPeople
    println(result)

    println("Please enter first age number: ")
    val firstAge = readLine()!!.toInt()

    println("Please enter second age number: ")
    val secondAge = readLine()!!.toInt()

    println("Please enter third age number: ")
    val thirdAge = readLine()!!.toInt()
val averageAge: Float = (firstAge + secondAge + thirdAge) / 3f

    println("The average age is: $averageAge")

    println("The calculattor, enter the first number: ")
    val firstNumber = readLine()!!.toInt()
    println("The calculattor, enter the type of operation: ")
    val typeOfOperation = readLine()
    println("The calculattor, enter the second number: ")
    val secondNumber = readLine()!!.toInt()
    var resultCal: Float = 0f

    if (typeOfOperation == "+") {
        resultCal += (firstNumber + secondNumber)
    }
    if (typeOfOperation == "-") {
        resultCal += (firstNumber - secondNumber)
    }
    if (typeOfOperation == "*") {
        resultCal += (firstNumber * secondNumber)
    }
    if (typeOfOperation == "/") {
        resultCal += (firstNumber / secondNumber)
    }
    else {
        println("wrong parameters")
    }

    println("The result of the operation is: $resultCal")
}