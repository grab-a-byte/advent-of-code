import scala.annotation.tailrec
object DaySix {
  def partOne(input: String): Int = {
    val connections = input.linesIterator
      .flatMap(l => {
        val parts = l.split('-')
        val firstNum = parts(0).toInt
        val remainder = parts(1).split(',').map(n => n.toInt)
        remainder
          .flatMap(n =>
            Seq((from = firstNum, to = n), (from = n, to = firstNum))
          )
      })
      .distinct
      .toArray

    @tailrec
    def search(seen: List[Int], queue: List[(from: Int, to: Int)]): Int = {
      if (!queue.isEmpty) {
        val from = queue(0).from
        if (queue.forall(p => p.from == from)) {
          return from
        }
      }

      val node = queue.head

      val newNodes =
        connections
          .filter(c =>
            c.from == node.to
              && !seen.contains(c.from)
              && c.to != node.from
          )
          .toList

      search(
        (node.from :: seen).distinct,
        queue.tail ::: newNodes
      )
    }

    val nodeCounts = connections
      .map(c =>
        (from = c.from, count = connections.count(c2 => c2.from == c.from))
      )
      .distinct
      .toList

    val corners = nodeCounts.filter(n => n.count == 2).map(_.from).toList
    search(List(), connections.filter(c => corners.contains(c.from)).toList)
  }
}
