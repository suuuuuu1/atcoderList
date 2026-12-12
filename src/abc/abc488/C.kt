package abc.abc488
 
//https://suuuuuu1.github.io/atcoderList/#
fun main() {
    val n = readln().toInt()
    val s = readln()
    val oneCount = s.count { it == '1' }
    var zeroTotal = s.take(oneCount).count { it == '0' }
    var ans = zeroTotal
    for(i in oneCount until n){
        if(s[i] == '0')zeroTotal++
        if(s[i - oneCount] == '0')zeroTotal--
        ans = minOf(ans, zeroTotal)
    }
    println(ans)
}