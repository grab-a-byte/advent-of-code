import org.scalatest.*
import flatspec.*
import matchers.*

class DaySixSpec extends AnyFlatSpec with should.Matchers {
    val testInput = """7-8
                      |6-9,8
                      |1-4,6
                      |5-7,6,2
                      |9-2,4
                      |3-1
                      |8-3""".stripMargin

    "Day Six Part One" should "return 6 for example input" in {
        DaySix.partOne(testInput) should be (6)
    }
}
