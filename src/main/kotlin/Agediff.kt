import kotlin.reflect.typeOf

fun main() {
    print("how old are you?: ")
    val myAge = readLine()!!.toInt()
    print("how old is he?: ")
    val hisAge = readLine()!!.toInt()
    val diff: Int = myAge - hisAge
    print("the age difference is $diff");

}