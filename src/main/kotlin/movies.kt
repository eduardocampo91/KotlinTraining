fun main() {
//    println("how old are you?")
//    val age = readLine()!!.toInt()
//
//    if (age < 18) {
//        val yearsleft = 18-age
//        println("wait $yearsleft years")
//    } else {
//        println("you can see the movie")
//    }

//    println("how old are you?")
//
//    var over18 = false
//    while (!over18) {
//        val age = readLine()!!.toInt()
//        if (age < 18 ) {
//            val yearsleft = 18 - age
//            println("wait $yearsleft years")
//            println("how old are you now?")
//        } else {
//            over18 = true
//            println("you can see the movie now")
//        }
//    }

//    println("how old are you?")
//    var age = readLine()!!.toInt()
//
//    while (age < 18) {
//            println("wait another year")
//        age++
//    }
//    println("now you can see the movie")

    println("how old are you?")
    val age = readLine()!!.toInt()

    repeat ( 18 - age) {
        println("wait another year")
    }
    println("now you can see the movie")
}