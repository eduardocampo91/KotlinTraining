fun main() {

    println("Select a number from 1 to 12: ")
    var selectedMonth = readLine()!!.toInt()
    val months = 1..12
    val monthsName = listOf("January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December")

    if (selectedMonth in months){
        val selectedMonthName = monthsName[selectedMonth - 1]
        println("You picked index $selectedMonth which corresponds to $selectedMonthName")
        val monthSeasons = when (selectedMonth) {
            12, 1, 2, 3 -> "Winter"
            4, 5, 6 -> "Spring"
            7 -> "Summer"
            8, 9, 10, 11 -> "Autumn"
            else -> ""
        }
        println("This month corresponds to $monthSeasons season")
    } else {
        println("You selected a number that doesn't correspond to any month")
    }


}