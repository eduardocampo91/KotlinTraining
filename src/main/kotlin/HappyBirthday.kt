fun main() {
    println("how old are you?")
    val age = readLine()!!.toInt()

    repeat(age){
        println("Happy birthday")
    }
}