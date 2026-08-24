fun main () {
    println("The calculattor, enter an expression: ")
    val expression = readLine()!!.split(" ")
    val symbol = expression[1]
    val firstNumber = expression[0].toDouble()
    val secondNumber = expression[2].toDouble()
    var resultCal = 0.0

    if (symbol == "+") {
        resultCal += (firstNumber + secondNumber)
    }
    if (symbol == "-") {
        resultCal += (firstNumber - secondNumber)
    }
    if (symbol == "*") {
        resultCal += (firstNumber * secondNumber)
    }
    if (symbol == "/") {
        resultCal += (firstNumber / secondNumber)
    }

    println("The result of the operation $firstNumber $symbol $secondNumber = $resultCal")
}