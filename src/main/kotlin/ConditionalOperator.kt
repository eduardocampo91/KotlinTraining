fun main() {
    print("Whats the temperature? ")
    val temperature = readLine()!!.toInt()

    if (temperature > 25) {
        println("AC turn on")
    } else  if (temperature < 20) {
        println("AC turn off")
    } else {
        println("AC doing nothing")
    }
//    if (temperature < 25) {
//        print("AC turn off")
//    }

    print("how old person one? ")
    val ageOne = readLine()!!.toInt()
    print("how old person two? ")
    val ageTwo = readLine()!!.toInt()

    if (ageOne > ageTwo) {
        println("Person one is older than person two")
    } else  if (ageOne < ageTwo) {
        println("Person two is older than person one")
    } else {
        println("Same age")
    }

    println("The weather is good? true or false")
    val isGoodWeather = readLine().toBoolean()
    print("what time is it?")
    val time = readLine()!!.toInt()
    val isDay = time < 22 && time > 5

    if (isDay && isGoodWeather) {
        println("go for a walk")
    } else if (isDay && !isGoodWeather) {
        print("read a book")
    } else {
        print("Sleep!!")
    }
}