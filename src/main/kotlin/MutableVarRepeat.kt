fun main() {
    print("Whats the temperature? ")
    var temperature = readLine()!!.toInt()
    var acIsOnMutable = false

    repeat(5) {
    if (temperature > 25) {
        acIsOnMutable = true
    } else  if (temperature < 20) {
        acIsOnMutable = false
    } else {
        println("AC doing nothing")
    }
    if (acIsOnMutable) {
        temperature -= 5
    } else {
        temperature += 5
    }
    println("AC is turned on: $acIsOnMutable")
    println("Updated temperature: $temperature")
    }
}