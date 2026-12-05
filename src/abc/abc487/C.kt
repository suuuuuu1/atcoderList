package abc.abc487
 
//https://suuuuuu1.github.io/atcoderList/#
fun main() {
    val n = readln().toInt()
    val grid = Array(n){ readln().split(" ").map{it.toInt()}.toIntArray() }

    fun gridBfs(grid: Array<IntArray>, sr: Int, sc: Int): Array<IntArray> {
        val h = grid.size
        val w = grid[0].size
        val dr = intArrayOf(-1, 1, 0, 0)
        val dc = intArrayOf(0, 0, -1, 1)
        val dist = Array(h) { IntArray(w) { -1 } }
        val queue = ArrayDeque<Int>()
        dist[sr][sc] = 0
        queue.addLast(sr * w + sc)
        while (queue.isNotEmpty()) {
            val cur = queue.removeFirst()
            val r = cur / w
            val c = cur % w

            for (k in 0 until 4) {
                val nr = r + dr[k]
                val nc = c + dc[k]
                if (nr !in 0 until h || nc !in 0 until w) continue // 外に出る
                if (dist[nr][nc] != -1) continue // 壁 or 訪問済み
                if(dist[r][c] %2 == 0){
                    if( grid[r][c] <= grid[nr][nc])continue
                }else{
                    if( grid[r][c] >= grid[nr][nc])continue
                }
                dist[nr][nc] = dist[r][c] + 1
                queue.addLast(nr * w + nc)
            }
        }
        return dist
    }
    val dist = gridBfs(grid,0,0)
    val ans = dist[n-1][n-1]
    println(if(ans != -1) ans+1 else -1)
}