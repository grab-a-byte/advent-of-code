import org.scalatest.*
import flatspec.*
import matchers.*

class DaySevenSpec extends AnyFlatSpec with should.Matchers {

    val exampleInput = """A is at 10606,13707
                         |B is +17,-161 from A
                         |C is -91,+60 from D
                         |E is at 10379,13888
                         |G is +0,-0 from H
                         |SHOVEL is between F and C
                         |F is at 9960,13817
                         |D is between E and B""".stripMargin;

    "DaySeven Part One" should "give 10185,13797 for exmple input" in {
        DaySeven.partOne(exampleInput) should be ("10185,13797")
    }
}
