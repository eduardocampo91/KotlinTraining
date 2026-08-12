

fun main() {
//val a = 10
//    val b = 2
//    val result = a / b
//    print(result)

    val seconds = readLine()!!.toInt()
    val hours = seconds / 3600
    val secondforminutes = seconds % 3600
    val minutes = secondforminutes / 60
    val leftSeconds = secondforminutes % 60


    print("$hours: $minutes: $leftSeconds")
}