object DayThree {
  case class Tree(x: Int, y: Int)

  def partOne(input:String): Int = {
    val trees = input.stripMargin.linesIterator.zipWithIndex.flatMap((col) => {
      col._1.toSeq.zipWithIndex.flatMap((row) => if (row._1 == '#') then Some(Tree(row._2, col._2)) else None)
    }).toSet.toVector

    val mario = trees.combinations(2).toArray

    trees.combinations(2).count(p => {
      p match
        case Vector(p1, p2)  =>
          val (topLeft, bottomRight) = if p1.x < p2.x then (p1, p2) else (p2, p1)
          if (math.abs(topLeft.x - bottomRight.x) != (topLeft.y - bottomRight.y)) then false
          else
            val bottomLeft = Tree(p1.x, p2.y)
            val topRight = Tree(p2.x, p1.y)
            trees.contains(bottomLeft) && trees.contains(topRight)
        case _ => false
    })
  }
}


//----------------------------------------------------//


def partOne_old(input: String): Int = {
  val forrest = Forrest(input.stripMargin)
  val row = 0 to forrest.width
  val column = 0 to forrest.height

  var total = 0;
  for r <- row do {
    for c <- column do {
      val current = forrest.getValue(r, c)
      if current == Type.Tree then {
        total = total + forrest.countSquares(r, c)
      }
    }
  }

  total
}

class Forrest(input: String) {
  val values = input.filter(x => x != '\n')
  val width = input.indexOf('\n') - 1
  val height = input.filter(x => x == '\n').length()

  def getValue(x: Int, y: Int): Type = {
    val position = (y * (width + 1)) + x
    if position >= values.length()
    then return Type.End

    values(position) match
      case '#' => Type.Tree
      case '.' => Type.Empty
      case _   => throw new RuntimeException("Found a char that doesn't exist")
  }

  def countSquares(x: Int, y: Int): Int = {
    var squares = 0;
    for r <- (x + 1 to width) do {
      val corner = getValue(r, y)
      if corner == Type.Tree then {
        val distance = r - x
        val bottomLeft = getValue(x, y + distance)
        val bottomRight = getValue(r, y + distance)
        if bottomLeft == Type.Tree && bottomRight == Type.Tree then {
          squares = squares + 1
        }
      }
    }
    squares
  }
}

enum Type:
  case Tree, Empty, End
