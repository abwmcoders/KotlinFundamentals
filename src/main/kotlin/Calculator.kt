
fun main(args: Array<String>) {
    val operatorSign = ""

    start(operatorSign)
}

fun start(operatorSign: String) {
    if (checkArguments(operatorSign)) {
        showResult(evaluateBinomial(testOperationOne, testOperationTwo, operatorSign))

        } else {
            showResult(ERROR_MESSAGE)
    }
}

fun checkArguments(sign: String): Boolean {
    return when (sign) {
        // equals
        Add -> true
        Sub -> true
        Mul -> true
        Div -> true
        // otherwise
        else -> false
    }
}

fun evaluateBinomial(testOperationOne: Double, testOperationTwo: Double, operatorSign: String): String {
   return when (operatorSign) {
        // equals
        Add -> (testOperationOne + testOperationTwo).toString()
        Sub -> (testOperationOne - testOperationTwo).toString()
        Mul -> (testOperationOne * testOperationTwo).toString()
        Div -> (testOperationOne / testOperationTwo).toString()
        // otherwise
        else -> ERROR_MESSAGE
    }
}

fun showResult(result: String) = println(result)

val Add: String = "+"
val Sub: String = "-"
val Mul: String = "*"
val Div: String = "/"

val ERROR_MESSAGE = "An error has occurred."

val testOperationOne: Double = 5.0
val testOperationTwo: Double = 4.0

