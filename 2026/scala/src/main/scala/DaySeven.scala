import scala.annotation.tailrec
object DaySeven {
  def partOne(input: String): String = {
    val map = getMap(input)
    val shovel = find(map("SHOVEL"), map)
    s"${shovel._1},${shovel._2}"
  }

    //Input specific part for this solution
  def partTwo(input: String): String = {
    // val map = getMap(input)
    //Find keys that aren't described
    ""
  }

  def getMap(input: String): Map[String, Position] = {
    input.linesIterator
      .map(lineToPosition)
      .toMap
  }

  def lineToPosition(line:String): (String, Position) = {
        val parts = line.split(" ");
        val key = parts(0);
        if (parts(parts.length - 2) == "from") {
          val numbers = parts(2).split(",")
          val x = numbers(0).toInt
          val y = numbers(1).toInt
          val from = parts.last.trim()
          (key, From(from, x, y))
        } else if (line.contains("between")) {
          (key, Between(parts(3), parts(5)))
        } else {
          val numbers = parts.last.split(",")
          (key, At(numbers(0).toInt, numbers(1).toInt))
        }
  }

  def find(search: Position, map: Map[String, Position]): (Int, Int) = {
    def getPosition(pos: Position): (Int, Int) = {
      pos match
        case At(x, y)          => (x, y)
        case From(start, x, y) => {
          val p = getPosition(map(start))
          (p._1 + x, p._2 + y)
        }
        case Between(from, to) => {
          val f = getPosition(map(from))
          val t = getPosition(map(to))
          val newX = (f._1 + t._1) / 2
          val newY = (f._2 + t._2) / 2
          (newX, newY)
        }
    }

    getPosition(map("SHOVEL"))
  }
}

sealed trait Position
case class At(x: Int, y: Int) extends Position
case class From(from: String, x: Int, y: Int) extends Position
case class Between(from: String, to: String) extends Position
