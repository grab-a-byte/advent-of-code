import org.scalatest.*
import flatspec.*
import matchers.*

class DayEightSpec extends AnyFlatSpec with should.Matchers {
    val testInput = """Seed: abcde
                      |Password start: 60
                      |Password length: 8""".stripMargin

    "Day Eight Part One" should "return dceacbed for test input" in {
        DayEight.partOne(testInput) should be ("dceacbed")
    }

    "Day Eight Part Two" should "return edebcaac for test input" in {
        DayEight.partTwo(testInput) should be ("edebcaac")
    }
}
