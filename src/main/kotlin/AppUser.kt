// collection of data and instruction with a name
class AppUser(
    val name: String,
    val joinedDate: String,
    val isSubscribed: Boolean
) {
    fun getFirstInitial(): Char {
        return name[0]
    }
}

data class User(val uid: String, val name: String, val profilePicurl: String = "satellite beam")

fun main(args: Array<String>) {
    val aUser = AppUser(
        "Made",
        "Now",
        false
    )

    val user = User("1234567890", "Gen")

    val otherUser = User("1267890", "Bob", "selfie.png")
}

// Cohesion: the degree to which things belong together(in this context, in a class)
// Cohesive class
class DogOne(val age:Int, val weight: Double, val height: Double, val name: String, val owner: User) {
    fun makeNoise() {
        println("BARK !!!")
    }
}
// Not Cohesive class
class DogTwo(val bankAccount:Int, val letterGrade: String, val fluentInGerman: Boolean,) {
    fun measuredGravity() {
        println("BARK !!!")
    }
}


