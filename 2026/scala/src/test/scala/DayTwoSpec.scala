import org.scalatest.*
import flatspec.*
import matchers.*

class DayTwoSpec extends AnyFlatSpec with should.Matchers {
    "Day Two Part One" should "return 16 for obbvb" in {
        DayTwo.partOne("obbvb") should be (16)
    }

    it should "return 11 for roygbv" in {
        DayTwo.partOne("roygbv") should be (11)
    }

    it should "return 30 for vbgyor" in {
        DayTwo.partOne("vbgyor") should be (30)
    }

    it should "return 35 for vvvvvv" in {
        DayTwo.partOne("vvvvvv") should be (35)
    }

    "Day Two Part Two" should "return 32 for rybryb" in {
        DayTwo.partTwo("rybryb") should be (32)
    }

   it should "return 32 for vrvbvg" in {
        DayTwo.partTwo("vrvbvg") should be (33)
    }

   it should "return 55 for groovyyoyo" in {
        DayTwo.partTwo("groovyyoyo") should be (55)
    }

    it should "return 103 for roygbvroygbvroygbv" in {
        DayTwo.partTwo("roygbvroygbvroygbv") should be (103)
    }
}
