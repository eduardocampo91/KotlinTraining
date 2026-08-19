fun main () {
    val numbers = 0..1000
    val numberstow = 0 until 1000 step 10
//    for (number in numbers) {
//        println(number)
//    }
    for (number in numberstow) {
        //println(number)
    }

    val rangeEven = 0..1000 step 2
    println("Pick a number: ")
    val pickedNumber = readLine()!!.toInt()
    val inNumber = pickedNumber in rangeEven

//    if (pickedNumber % 2 == 0 && rangeEven.contains(pickedNumber)) {
//        println("Ypu picked a number that is even and in range")
//    } else if (pickedNumber % 2 == 0 && !rangeEven.contains(pickedNumber)){
//        println("Ypu picked a number that is even but not in range")
//    } else if (pickedNumber % 2 !== 0 && rangeEven.contains(pickedNumber)){
//        println("Ypu picked a number that is not even but in range")
//    } else {
//        println("number not in range nor even")
//    }

    println(inNumber)

}