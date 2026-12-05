import org.scalatest.*
import flatspec.*
import matchers.*

class DayFiveSpec extends AnyFlatSpec with should.Matchers {
    val testInput = "[9] [*9] [/2] [1->9] [oct] [bksp]"

    "Day five part one" should "return 4268 given test input" in {
        DayFive.partOne(testInput) should be (4268)
    }

    "Day five part two" should "return 35332647 given test input" in {
        DayFive.partTwo(testInput) should be (35332647)
    }

    // "Day five part two functional" should "return 35332647 given test input" in {
    //     DayFive.partTwoFunctional(testInput) should be (35332647)
    // }

    "Process Instructions" should "Return value for input" in {
        val instructions = Seq(Append(9), Divide(2), Multiply(9))
        DayFive.processInstructions(instructions) should be (36)

        val instructions2 = Seq(Append(9), Octal(), Append(9))
        DayFive.processInstructions(instructions2) should be (119)
    }
}
