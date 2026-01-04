fun main(args: Array<String>) {
//    solveExpression([10, 12, +])
}

fun getErrorMessage() = "An Error has occurred."

fun solveExpression(args: Array<String>) {
    if (args.size != 3) {
        println(getErrorMessage())
        return
    }
    if (firstAndSecondNotValid(args[0], args[1])) {
        println(getErrorMessage())
        return
    }
    if (thirdIsNotValid(args[2])) {
        println(getErrorMessage())
        return
    }
    println( solve(args[0].toDouble(), args[1].toDouble(), getOperation(args[2])))

}

fun firstAndSecondNotValid(s: String, t: String): Boolean {
    if(s.toDoubleOrNull() == null) return true
    if(t.toDoubleOrNull() == null) return true
    return false
}

fun thirdIsNotValid(s: String): Boolean {
    return when(s) {
        "+" -> false
        "-" -> false
        "*" -> false
        "/" -> false
        else -> true
    }
}

fun getOperation(s: String): (Double, Double) -> String {
    return  when(s) {
        "+" -> {x: Double, z : Double -> (x + z).toString()}
        "-" -> {x: Double, z : Double -> (x - z).toString()}
        "*" -> {x: Double, z : Double -> (x * z).toString()}
        "/" -> {x: Double, z : Double -> (x / z).toString()}
        else -> {x: Double, z: Double -> getErrorMessage() }
    }
}

fun solve(x: Double, y: Double, operation: (Double, Double) -> String) : String = operation.invoke(x, y)

