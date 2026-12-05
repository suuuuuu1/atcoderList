package abc.abc487
 
//https://suuuuuu1.github.io/atcoderList/#
fun main() {
    val (n, m) = readln().split(" ").map { it.toInt() }

    val comparator = compareBy<Pair<Int, Int>> { it.first }
        .thenBy { it.second }

    val s = List(n) {
        val (r, c) = readln().split(" ").map { it.toInt() }
        r to c
    }.sortedWith(comparator)

    val t = List(m) {
        val (r, c) = readln().split(" ").map { it.toInt() }
        r to c
    }.sortedWith(comparator)

    val k1r = t.first().first - s.first().first
    val k1c = t.first().second - s.first().second

    val k2r = t.last().first - s.last().first
    val k2c = t.last().second - s.last().second

    val result = HashSet<Pair<Int, Int>>()

    for ((r, c) in s) {
        result.add((r + k1r) to (c + k1c))
        result.add((r + k2r) to (c + k2c))
    }

    if (result == t.toHashSet()) {
        println(2)
        println("$k1r $k1c")
        println("$k2r $k2c")
    } else {
        println(-1)
    }
}