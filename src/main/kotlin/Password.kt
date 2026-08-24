fun main() {
    println("enter password")
    val password = readLine()!!.toCharArray()
//    val rangeLetters = '!'..'~'
//    var hasSpChar = false
//
//    for (letter in rangeLetters){
//        if (password.contains(letter)) {
//            hasSpChar = false
//        }
//    }
//
//    if(password.size in 2..7 && hasSpChar){
//    println("Your password is valid")
//    } else {
//        println("Your password is invalid")
//    }
    var containsLetter = false
    var containsDigit = false
    var containsSpChar = false
    for (symbol in password) {
        if (symbol.isLetter()) {
            containsLetter = true
        }
        if (symbol.isDigit()) {
            containsDigit = true
        }
        if (!symbol.isLetterOrDigit()){
            containsSpChar = true
        }
    }
    if (containsLetter && containsDigit && containsSpChar && password.size >= 8) {
        println("your password is valid")
    } else {
        println("your password is not valid")
    }
}