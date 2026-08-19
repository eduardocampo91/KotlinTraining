fun main() {
    val names = listOf<String>("John", "Mike", "Mike", "Helen", "Alex")
    println("Enter name: ")
    val searchName = readLine()
    var nameFound = false
    var index = 0

    while (index < names.size ){
        if(searchName == names[index]) {
            nameFound = true
            break
        }
        index++
    }
    println("Name found: $nameFound")
//    for (name in names) {
//        nameFound = true
//        break
//    }
}