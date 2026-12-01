import org.scalatest.*
import flatspec.*
import matchers.*

class DayOneSpec extends AnyFlatSpec with should.Matchers {

  val exampleInput = """57
57
55
57
76
78
57
45
43
78
43
76
43
78
57
45
57
76
43
43
76"""

  "Day One" should "give correct result for part 1" in {
    val result = DayOne.partOne(exampleInput)
    result should be (186276)
  }

  it should "give correct result for part 2" in {
    val result = DayOne.partTwo(exampleInput)
    result should be (193050)
  }
}
