fun main(){
    val numbers = 0..1_000_000_000L
    var sum: Long = 0

    for (number in numbers) {
        sum += number
    }
    println(sum)
    println(numbers.sum())

//    val a: Byte = 127 // -128..127 1 bit
//    println(a)
//
//    val b: Short = 32000 // -32000..32000 2 bits
//    println(b)
//
//    val c: Int = 2 // -2billion...2billion 4 bits
//
//    val d: Long = 2 // 8 bits

    println("type an amount of years: ")
    val years = readLine()!!.toLong()
    val result = 365 * 24 * 60 * 60 * years
    println(result)


}