import kotlin.test.*
import org.junit.Test


class StringChecker{
    fun checkString(string: String, predicate: Char): Int {
        var occurrences = 0
        string.forEach{
            if(it == predicate) occurrences++
        }
        return occurrences
    }
}

class StringCheckerTest{
    // "Potato" "z"
    @Test
    fun `No occurences` () {
        // create our test data
        val testString = "Potato"
        val testChar = 'z'

        //create the real thing to test
        val checker = StringChecker()

        val result = checker.checkString(testString, testChar)

        // make assertions on the behaviour
        assertEquals(result, 0)
    }

    // "Blin" "i"
    @Test
    fun `One occurences` () {
        // create our test data
        val testString = "Blin"
        val testChar = 'i'

        //create the real thing to test
        val checker = StringChecker()

        val result = checker.checkString(testString, testChar)

        // make assertions on the behaviour
        assertEquals(result, 1)
    }

    // "Antidisestablishmentarianist" "i"
    @Test
    fun `Many occurences` () {
        // create our test data
        val testString = "Antidisestablishmentarianist"
        val testChar = 'i'

        //create the real thing to test
        val checker = StringChecker()

        val result = checker.checkString(testString, testChar)

        // make assertions on the behaviour
        assertEquals(result, 5)
    }
}
