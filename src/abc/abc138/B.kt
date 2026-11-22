package abc.abc138

fun main() {
    val n = readln().toInt()
    val a = readln().split(" ").map { it.toInt() }.toIntArray()
    val solver = inverseSumSolver(n, a)
    println(solver.solve())
}
private class inverseSumSolver(
    private val length : Int,
    private val array : IntArray
){
    fun solve() : Double {
        var sum = 0.0
        for (i in 0 until length) {
            sum += 1.0 / array[i]
        }
        return 1.0/sum
    }
}