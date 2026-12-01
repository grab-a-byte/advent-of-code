import scala.io.Source
import scala.util.Using

@main def hello(): Unit = {
  val source1 = scala.io.Source.fromFile("resources/day_01.txt")
  val input1 = source1.getLines() mkString "\n"
  val result = DayOne.partOne(input1)
  val result2 = DayOne.partTwo(input1)
  println(s"Day One Part One: $result")
  println(s"Day One Part Two: $result2")
  source1.close()
}

