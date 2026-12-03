import org.scalatest.*
import flatspec.*
import matchers.*

class DayThreeSpec extends AnyFlatSpec with should.Matchers  {
    "Day Three Part One" should "return 1 for example 1" in {
        val exampleOne = """#...#
                           |.....
                           |.....
                           |.....
                           |#...#"""

        DayThree.partOne(exampleOne) should be (1)
    }

    it should "return 1 for example 2" in {

        val exampleTwo = """.#..#
                           |.....
                           |.....
                           |.#..#
                           |....."""

        DayThree.partOne(exampleTwo) should be (1)
    }

    it should "return two for example 3" in {
        val exampleThree = """#..#
.##.
.##.
#..#"""

        DayThree.partOne(exampleThree) should be (2)
    }
}
