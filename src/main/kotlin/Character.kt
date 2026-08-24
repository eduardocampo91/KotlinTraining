fun main () {
//    var a: Char = 'A'
//    a++
//
//    println(a)
//    while(a < a + 10) {
//        println(a++)
//    }
    var letter: Char = 'A'

    repeat(26) {
        println(letter)
        letter++
    }

    val letters = 'A'..'Z'
    for(letter in letters) {
        println(letter)
    }
}