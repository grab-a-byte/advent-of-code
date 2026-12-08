import scala.annotation.tailrec
object DayEight {
  def partOne(input: String): String = {
    val lines = input.linesIterator.toList
    val seed = lines(0).split(": ")(1)
    val start = lines(1).split(": ")(1).toInt
    val length = lines(2).split(": ")(1).toInt

    solve(seed, start, length, 1)
  }

  def partTwo(input: String): String = {
    val lines = input.linesIterator.toList
    val seed = lines(0).split(": ")(1)
    val start = lines(1).split(": ")(1).toInt
    val length = lines(2).split(": ")(1).toInt

    //solve(seed, start + 100000000000000, length, 1)
    ""
  }

  @tailrec
  def solve(input: String, start: Int, length: Int, count: Int): String = {
    if (input.length() > start + length) {
      return input.substring(start - 1, start + length - 1)
    }

    val toAppend = input.substring(count - 1, (count - 1 + count)).reverse
    solve(input.appendedAll(toAppend), start, length, count + 1)
  }
}
