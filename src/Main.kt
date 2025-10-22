fun main() {
    print("Введите строку: ")
    val input = readLine() ?: ""
    if (input.isEmpty()) {
        println("")
        return
    }
    var result = ""
    var currentChar = input[0]
    var count = 1
    for (i in 1 until input.length) {
        if (input[i] == currentChar) {
            count++
        } else {
            result += if (count > 1) "$currentChar$count" else "$currentChar"
            currentChar = input[i]
            count = 1
        }
    }
    result += if (count > 1) "$currentChar$count" else "$currentChar"
    println("Результат: $result")
}