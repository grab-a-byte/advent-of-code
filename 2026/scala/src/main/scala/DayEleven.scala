import scala.collection.immutable.NumericRange


object DayEleven {
  def partOne(input: String) : BigInt = {
    val instructions = parseInput(input)
    instructions.foldLeft[BigInt](2026)(processOperation)
  }

  def partTwo(input: String): BigInt = {
    val instructions = parseInput(input);
    def solve(possibleValues: NumericRange[BigInt], operation: Operation) : NumericRange[BigInt] = {
      operation match
        case Add(number) => Range.BigInt(possibleValues.start-number, possibleValues.end-number, 1).inclusive
        case Subtract(number) => Range.BigInt(number - possibleValues.last, number - possibleValues.start, 1).inclusive
        case GreaterThan(number, op) => solve(possibleValues, op)
        case LessThan(number, op) => solve(possibleValues, op)
    }

    val range = instructions.reverse.foldLeft(Range.BigInt(2026, 2026, 1).inclusive)(solve)

    return range.end - range.start
  }

    def processOperation(start: BigInt, op: Operation) : BigInt = {
        op match
            case Add(number) => start + number
            case Subtract(number) => number - start
            case GreaterThan(number, op) => if start > number then processOperation(start, op) else start
            case LessThan(number, op) => if start < number then processOperation(start, op) else start
    }

  def parseInput(input: String) : List[Operation] = {
    input.linesIterator.map((line) => {
        if (line.contains("if")){
            val parts = line.split("=")(1).split("if").map(p => p.trim())
            val op = parseSimpleOp(parts(0))
            val condition = parts(1).split(" ").map(p => p.trim())
            val number = BigInt(condition(2))
            condition(1) match
                case ">" => GreaterThan(number, op)
                case "<" => LessThan(number, op)
                case _ => throw  new Exception("Unknown op")

        } else {
            parseSimpleOp(line.split("=")(1).trim())
        }
    }).toList
  }

  def parseSimpleOp(input: String): Operation = {
    if (input.contains("+")) {
        val parts = input.split('+').map(p => p.trim())
        return Add(BigInt(parts(1)))
    } else if (input.substring(1).contains('-')){
        val parts = input.split(" \\- ").map(p => p.trim())
        return Subtract(BigInt(parts(0)))
    }

    throw new Exception("Not a simple op")
  }


    // def parseBigInt(input: String): BigInt = {
    //     input(0) match
    //         case '-' => -(BigInt(input.substring(1)))
    //         case _ => BigInt(input)
    // }

}


sealed trait Operation
case class Add(number: BigInt) extends Operation
case class Subtract(number: BigInt) extends Operation
case class GreaterThan(number: BigInt, op: Operation) extends Operation
case class LessThan(number: BigInt, op: Operation) extends Operation
