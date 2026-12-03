object DayThree {
  def partOne(input: String): Int = {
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
