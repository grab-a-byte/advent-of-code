import scala.io.Source
import scala.util.Using

@main def hello(): Unit = {
  // val source1 = scala.io.Source.fromFile("resources/day_01.txt")
  // val input1 = source1.getLines() mkString "\n"
  // val result = DayOne.partOne(input1)
  // val result2 = DayOne.partTwo(input1)
  // println(s"Day One Part One: $result")
  // println(s"Day One Part Two: $result2")
  // source1.close()

  // val source2 = scala.io.Source.fromFile("resources/day_02.txt")
  // val input2 = source2.getLines() mkString "\n"
  // val result3 = DayTwo.partOne(input2)
  // val result4 = DayTwo.partTwo(input2)
  // println(s"Day Two Part One: $result3")
  // println(s"Day Two Part Two: $result4")
  // source2.close()

  val source3 = scala.io.Source.fromFile("resources/day_03.txt")
  val input3 = source3.getLines() mkString "\n"
  val result5 = DayThree.partOne(input3)
  // val result6 = DayThree.partTwo(input3)
  println(s"Day Three Part One: $result5")
  // println(s"Day Three Part Two: $result6")
  source3.close()
}

