package abc.abc487

import java.math.BigDecimal

//https://suuuuuu1.github.io/atcoderList/#
fun main() {
    val (a,b) = readln().split(" ").map{it.toDouble()}
    var div = a
    var ans = 0.0
    var num = 0
    var check = false
    for(i in 0 until 50){
        if(ans >= b){
            check = true
            break
        }
        ans += div
        div /= 2

        num++

    }

    if(check) println(num)
    else println(-1)
}