fun main(){
    val daysOfWeekAsString = "Mon, Tues, Wed, Thur, Fry, Sat, Sun"
    val daysOfWeek = daysOfWeekAsString.split(", ")
    println(daysOfWeek)

    for (day in daysOfWeek) {
        println(day)
    }
}