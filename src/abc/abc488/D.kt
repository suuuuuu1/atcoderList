package abc.abc488

import practice.lambda.q1

//https://suuuuuu1.github.io/atcoderList/#
fun main() {
    val a = readln().toLong()
    var p = readln().split(" ").map{it.toInt()-1}.toIntArray()
    class Doubling(next: IntArray, maxK: Long) {
        private val n = next.size
        private val log: Int
        private val table: Array<IntArray> // table[j][x] = x から 2^j 回進んだ先

        init {
            require(maxK >= 0)
            var lg = 1
            while (lg < 63 && (1L shl lg) <= maxK) lg++ // 2^lg > maxK となる最小の lg
            log = lg
            table = Array(log) { IntArray(n) }
            for (x in 0 until n) table[0][x] = next[x]
            for (j in 1 until log) {
                val prev = table[j - 1]
                val cur = table[j]
                for (x in 0 until n) cur[x] = prev[prev[x]]
            }
        }

        // x から k 回進んだ先
        fun jump(x: Int, k: Long): Int {
            require(k >= 0 && (k shr log) == 0L)
            var cur = x
            for (j in 0 until log) {
                if ((k shr j) and 1L == 1L) cur = table[j][cur]
            }
            return cur
        }
    }
    val count = LongArray(a.toInt())
    val db = Doubling(p,a)
    for(i in 0 until a.toInt()){
        val t = db.jump(i,a)
        count[t]++
    }
    var ans: Long = 0
    for(i in count ){
        ans += i* (i-1)/2
    }
    println(ans)
}