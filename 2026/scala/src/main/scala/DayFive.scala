import java.util.Queue
import scala.annotation.tailrec
object DayFive {
  def partOne(input: String): Int = {
    val instructions = input
      .split(" ")
      .filter(s => !s.isEmpty())
      .map(parseInstruction)

    val list = instructions.flatMap { n =>
      val sizeOne = List(n)
      val sizeTwo = instructions.map(m => List(n, m))
      val sizeThree = instructions.flatMap { m =>
        instructions.map(p => List(n, m, p))
      }
      (sizeOne +: (sizeTwo ++ sizeThree))
    }.toList

    return list.map(processInstructions).distinct.sum
  }

  def partTwo(input: String): Int = {
    val instructions = input
      .split(" ")
      .filter(s => !s.isEmpty())
      .map(parseInstruction)

    var seen: List[Int] = List()
    var queue = scala.collection.immutable.Queue[(Int, Instruction)]()
    queue = queue.appendedAll(instructions.map(i => (0, i)))
    while (!queue.isEmpty) {
      val (item, q) = queue.dequeue
      queue = q
      val newStart = processInstruction(item._1, item._2)
      if (!seen.contains(newStart) && newStart.toString().length() <= 4) {
        seen = seen.appended(newStart)
        queue = queue.appendedAll(instructions.map(i => (newStart, i)))
      }
    }

    seen.sum
  }

//   def partTwoFunctional(input: String): Int = {
//     val instructions = input
//       .split(" ")
//       .filter(s => !s.isEmpty())
//       .map(parseInstruction)

//     @tailrec
//     def process(seen: Seq[Int], queue: Seq[(Int, Instruction)]): Seq[Int] = {
//       if (queue.isEmpty) then return seen
//       val item = queue.head
//       val result = processInstruction(item._1, item._2)
//       if (!seen.contains(result) && result.toString().length() <= 4) {
//         return process(
//           seen.appended(result),
//           queue.tail ++ instructions.map(i => (result, i))
//         )
//       } else if (!queue.isEmpty && result.toString().length() <= 4){
//         return process(
//             seen,
//             queue.tail
//         )
//       }
//       return result +: seen
//     }

//     process(Seq(), instructions.map(i => (0, i))).sum
//   }

  private def parseInstruction(part: String): Instruction = {
    val trimmed = part.substring(1, part.length() - 1)
    if (trimmed.contains("->")) then
      val parts = trimmed.split("->")
      Replace(parts(0), parts(1))
    else if (trimmed.contains("*"))
      Multiply(trimmed.substring(1).toInt)
    else if (trimmed.contains("/"))
      Divide(trimmed.substring(1).toInt)
    else if (trimmed == "oct")
      Octal()
    else if (trimmed == "bksp")
      Backspace()
    else
      Append(trimmed.toInt)
  }

  def processInstructions(instructions: Seq[Instruction]): Int = {
    instructions.foldLeft(0)(processInstruction)
  }

  private def processInstruction(start: Int, ins: Instruction): Int = {
    ins match
      case Append(value)     => (start.toString() + value.toString()).toInt
      case Multiply(value)   => start * value
      case Divide(value)     => start / value
      case Replace(from, to) =>
        start.toString().replaceAllLiterally(from, to).toInt
      case Octal()     => start.toOctalString.toInt
      case Backspace() =>
        val str = start.toString()
        str.length() match
          case 1 => 0
          case _ => str.substring(0, str.length() - 1).toInt
  }
}

sealed trait Instruction
case class Append(number: Int) extends Instruction
case class Multiply(number: Int) extends Instruction
case class Divide(number: Int) extends Instruction
case class Replace(from: String, to: String) extends Instruction
case class Octal() extends Instruction
case class Backspace() extends Instruction
