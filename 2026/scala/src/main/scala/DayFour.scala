object DayFour {
  def partOne(input: String): Int = {
    input.linesIterator
      .map(l => solveLine(l))
      .reduce((acc, value) => acc + value)
  }

  def partTwo(input: String): Int = {
    42
  }

  def solveLine(line: String): Int = {
    val range = 1 to line.length()
    val length = range.find(len => {
      val repeatCount = (line.length() / len)

      val generated = makeGeneratedRepeated(line, len, repeat = repeatCount)
      compare(line, generated)
    })

    length.getOrElse(-42)
  }

  private def makeGenerated(line: String, len: Int): String = {
      line
        .substring(0, len)
        .zipWithIndex
        .map(p => {
          val (c, i) = p
          c match
            case '?' =>
              val steps = (1 to line.length()).filter(n => n % len == 0).map(n => n-1)
              steps.map(i => line.charAt(i)).find(c => c != '?').getOrElse('?')
            case _ => c
        })
        .mkString
  }

  private def makeGeneratedRepeated(line: String, len: Int, repeat: Int) : String = makeGenerated(line, len).repeat(repeat)

  private def compare(barcode: String, generated: String) : Boolean = {
      barcode
        .zip(generated)
        .forall(t => {
          t match
            case (b, g) if b == g   => true
            case (b, g) if b == '?' || g == '?' => true
            case (b, g) if b != g   => false
            case (_, _)             => false
        })
  }
}
