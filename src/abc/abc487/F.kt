package abc.abc487
 
//https://suuuuuu1.github.io/atcoderList/#
fun main() {
    // Union-Find (Union-Find (DSU) のページと同じもの)
    class DSU(private val n: Int) {
        // 負なら根で、-値 がグループのサイズ。0 以上なら親の番号
        private val parentOrSize = IntArray(n) { -1 }

        // a と b のグループを合体し、合体後の代表元を返す
        fun merge(a: Int, b: Int): Int {
            require(a in 0 until n && b in 0 until n)
            var x = leader(a)
            var y = leader(b)
            if (x == y) return x
            // 小さい方 (y) を大きい方 (x) の下につける
            if (-parentOrSize[x] < -parentOrSize[y]) { val t = x; x = y; y = t }
            parentOrSize[x] += parentOrSize[y]
            parentOrSize[y] = x
            return x
        }

        fun same(a: Int, b: Int): Boolean {
            require(a in 0 until n && b in 0 until n)
            return leader(a) == leader(b)
        }

        // 代表元を返す (経路圧縮つき。再帰を使わないのでスタックオーバーフローしない)
        fun leader(a: Int): Int {
            require(a in 0 until n)
            var r = a
            while (parentOrSize[r] >= 0) r = parentOrSize[r]
            var x = a
            while (parentOrSize[x] >= 0) {
                val next = parentOrSize[x]
                parentOrSize[x] = r
                x = next
            }
            return r
        }

        fun size(a: Int): Int {
            require(a in 0 until n)
            return -parentOrSize[leader(a)]
        }

        // グループごとに要素を列挙する (各グループ内は番号の昇順)
        fun groups(): List<List<Int>> {
            val result = Array(n) { mutableListOf<Int>() }
            for (i in 0 until n) result[leader(i)].add(i)
            return result.filter { it.isNotEmpty() }
        }
    }

    // クラスカル法。辺 i は u[i] - v[i] (無向)、重み w[i]
// 戻り値: (最小全域木の重みの合計, 使った辺の番号のリスト)
// 使った辺が n - 1 本未満ならグラフは連結でない
    fun kruskal(n: Int, u: IntArray, v: IntArray, w: LongArray): Pair<Long, List<Int>> {
        val m = u.size
        val idx = (0 until m).sortedBy { w[it] } // 辺の番号を重みの小さい順に並べる
        val dsu = DSU(n)
        var total = 0L
        val used = mutableListOf<Int>()
        for (i in idx) {
            if (dsu.same(u[i], v[i])) continue // もうつながっている → 加えるとサイクルになる
            dsu.merge(u[i], v[i])
            total += w[i]
            used.add(i)
        }
        return Pair(total, used)
    }
    val (n,k) = readln().split(" ").map{it.toInt()}
    val u = IntArray(n)
    val v = IntArray(n)

    repeat(n-1) { i ->
        val (a,b) = readln().split(" ").map{it.toInt()}
        u[i] = a
        v[i] = b
    }
    val c: LongArray = readln().split(" ").map{it.toLong()}.toLongArray()
    val (total, used) = kruskal(n,u,v,c)

}