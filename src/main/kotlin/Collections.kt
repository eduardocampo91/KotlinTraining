fun main() {
    val family = listOf<String>("a", "b", "c", "d")
    val familyA = family[0]
    println(familyA)
    val familyB = family[1]
    println(familyB)

    val dayinamonth = listOf<Int>(31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31)

    val months = listOf<String>("January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December")

    println("what month were you born? ")
    val selectedMonth = readLine()

    if (selectedMonth in months) {
        val days = dayinamonth[months.indexOf(selectedMonth)]
        val index = months.indexOf(selectedMonth)
        println("The selected month hast $days days, It corresponds to the index $index.")
    } else {
        println("Select a valid month")
    }

}