import org.scalatest.*
import flatspec.*
import matchers.*

class DayFourSpec extends AnyFlatSpec with should.Matchers {
    "Solve line" should "return 3 for rgbrgbrgbr" in {
        DayFour.solveLine("rgbrgbrgbr") should be (3)
    }

    it should "return 2 for ?rv" in {
        DayFour.solveLine("?rv") should be (2)
    }

    it should "return 5 for o??v???y" in {
        DayFour.solveLine("o??v???y") should be (5)
    }

    it should "return 4 for ??bg?v??" in {
        DayFour.solveLine("??bg?v??") should be (4)
    }

    it should "return 1 for ??b?????" in {
        DayFour.solveLine("??b?????") should be (1)
    }

    it should "return 1 for ???" in {
        DayFour.solveLine("???") should be (1)
    }

    "Day Four Part One" should "return 16 for example input" in {
      val input = """rgbrgbrgbr
                    |?rv
                    |o??v???y
                    |??bg?v??
                    |??b?????
                    |???""".stripMargin

        DayFour.partOne(input) should be (16)
    }
}
