fun safeConvertStringToInt(str: String): Int? {
//    return str.toIntOrNull()
    return when (str) {
        "0" -> 0
            "1" -> 1
        "2" -> 2
        "3" -> 3
        "4" -> 4
        "5" -> 5
        "6" -> 6
        "7" -> 7
        "8" -> 8
        "9" -> 9
        "10" -> 10
        else -> null
    }
}

fun main(args: Array<String>) {
    val character: String = "2"
    println(safeConvertStringToInt(character))
}