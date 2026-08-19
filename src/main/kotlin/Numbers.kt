fun main() {
    val numbers = listOf(1, 43, 22, 44, 56, 3, 12, 24, 67)

    for(number in numbers) {
        if(number % 2 == 0) {
            println(number)
        }
    }

}