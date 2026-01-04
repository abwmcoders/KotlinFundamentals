// compile time constant
internal const val ERROR = "Error"
private const val ADD = "+"

// read only reference (it's important that this does not imply that the underlying data can't be changed)
val heightInch: Double = 102.0
val username: String = "Bob"

// the arguments to functions in kotlin are val by default
fun doSomething(argument: String) {
//    argument = "Blah"
}

//---------------------------- Var Reference Type ------------------------------------------
var playerLocationX: Double = 0.0
var playerLocationY: Double = 0.0

fun renderFrame(moveX: Double, moveY: Double) {
    playerLocationY += moveY
    playerLocationX += moveX
}

//---------------------------- Var Reference Type (Concurrency) ------------------------------------------

