object DayOne {
  def partOne(input: String) : Int = {
    val numbers = input.split("\n").map(x => x.toInt);

    numbers.groupBy(x => x)
      .toSeq.sortBy(x => x._2.length)
      .reverse
      .take(3)
      .map(x => x._1)
      .reduce((a, b) => a * b)
  }

  def partTwo(input: String) : Int = {
    val numbers = input.split("\n").map(x => x.toInt);

    numbers.groupBy(x => x)
      .toSeq.sortBy(x => x._2.length)
      .take(3)
      .map(x => x._1)
      .reduce((a, b) => a * b)
  }
}
