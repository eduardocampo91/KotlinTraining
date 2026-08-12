import kotlin.random.Random

fun main() {
    val correctNum = Random.nextInt(100)
    println("Enter a number betwen 0 to 100")
//    val number = readLine()!!.toInt()

//    if(number < correctNum) {
//        println("A little more")
//    } else if (number > correctNum) {
//        println("A little less")
//    } else if (number == correctNum) {
//        println("you guess it!")
//    }
//    else {
//        println("Enter a valid number")
//    }

    // with a while loop
    var win = false
    while(!win) {
        val number = readLine()!!.toInt()
        if(number < correctNum) {
            println("A little more")
        } else if (number > correctNum) {
            println("A little less")
        } else if (number == correctNum) {
            win = true
            println("you guess it!")
        }
        else {
            println("Enter a valid number")
        }
    }
}