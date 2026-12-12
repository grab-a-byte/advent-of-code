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

  // val source3 = scala.io.Source.fromFile("resources/day_03.txt")
  // val input3 = source3.getLines() mkString "\n"
  // val result5 = DayThree.partOne(input3)
  // // val result6 = DayThree.partTwo(input3)
  // println(s"Day Three Part One: $result5")
  // // println(s"Day Three Part Two: $result6")
  // source3.close()

  // val source5 = scala.io.Source.fromFile("resources/day_05.txt")
  // val input5 = source5.getLines() mkString "\n"
  // val result9 = DayFive.partOne(input5)
  // val result10 = DayFive.partTwo(input5)
  // println(s"Day Five Part One: $result9")
  // println(s"Day Five Part Two: $result10")
  // source5.close()

  // val source6 = scala.io.Source.fromFile("resources/day_06.txt")
  // val input6 = source6.getLines() mkString "\n"
  // val result11 = DaySix.partOne(input6)
  // // val result12 = DaySix.partTwo(input6)
  // println(s"Day Six Part One: $result11")
  // // println(s"Day Six Part Two: $result12")
  // source6.close()

  // val source7 = scala.io.Source.fromFile("resources/day_07.txt")
  // val input7 = source7.getLines() mkString "\n"
  // val result13 = DaySeven.partOne(input7)
  // val result14 = DaySeven.partTwo(input7)
  // println(s"Day Seven Part One: $result13")
  // println(s"Day Seven Part Two: $result14")
  // source7.close()

  // val source8 = scala.io.Source.fromFile("resources/day_08.txt")
  // val input8 = source8.getLines() mkString "\n"
  // val result15 = DayEight.partOne(input8)
  // // val result16 = DayEight.partTwo(input8)
  // println(s"Day Eight Part One: $result15")
  // // println(s"Day Eight Part Two: $result16")
  // source8.close()

  val source11 = scala.io.Source.fromFile("resources/day_11.txt")
  val input11 = source11.getLines() mkString "\n"
  val result11_1 = DayEleven.partOne(input11)
  val result11_2 = DayEleven.partTwo(input11)
  println(s"Day Eleven Part One: $result11_1")
  // println(s"Day Eleven Part Two: $result11_2")
  source11.close()
}

