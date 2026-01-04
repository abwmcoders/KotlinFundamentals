fun requestData() {
    val result = InputOutputDevice.getData()

    when (result) {
        is Result.Loading -> UserInterface.showLoadingScreen()
        is Result.Success -> UserInterface.showData(result.data)
        is Result.Error -> UserInterface.showError()
    }
}

sealed class Result{
    object Loading: Result()
    object Error: Result()
    data class Success(val data: String): Result()
}

object InputOutputDevice {
    fun getData(): Result {
        return Result.Success("Oh yeah")
    }
}

object UserInterface{
    fun showLoadingScreen() {}
    fun showData(data: String) {}
    fun showError() {}
}

enum class MathematicalOperator(val op: Char) {
    PLUS('+'),
    MINUS('-'),
    MULTIPLY('*'),
    DIVIDE('/'),
}

fun checkOperator(operator: MathematicalOperator): (Double, Double) -> Double {
    return when (operator) {
        //Lambda expression
        MathematicalOperator.PLUS -> {x, y -> x + y}
        MathematicalOperator.MINUS -> {x, y -> x - y}
        MathematicalOperator.MULTIPLY -> {x, y -> x * y}
        MathematicalOperator.DIVIDE -> {x, y -> x / y}

    }
}

fun main() {
    val mathFunction = checkOperator(MathematicalOperator.PLUS)
    println(mathFunction.invoke(2.0, 8.0))
}