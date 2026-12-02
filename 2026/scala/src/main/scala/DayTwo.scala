object DayTwo {

  private val pattern = Seq('r', 'o', 'y', 'g', 'b', 'v')

  def partOne(input: String): Int = getDistance(input)


  def partTwo(input: String): Int = {
    val orderedPattern = Array[Char]('r', 'v', 'b', 'g', 'y', 'o')

    val ordered = input.toList
      .map(c => orderedPattern.indexOf(c))
      .sorted
      .map(i => orderedPattern(i))
      .toArray
      .mkString("")

    getDistance(ordered)
  }

  private def getDistance(commands: String): Int = {
    commands.toCharArray.foldLeft(('r', 0))((acc, c) =>{
      val start = pattern.indexOf(acc._1)
      var end = pattern.indexOf(c)
      end = if end <= start then pattern.indexOf(c) + pattern.length else end
      val moveAmount = end-start
      val totalDistance = acc._2 + moveAmount

      (c, totalDistance)
    })._2
  }
}