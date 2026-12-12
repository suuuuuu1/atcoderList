package abc.abc488

import java.lang.ProcessBuilder.Redirect.to

//https://suuuuuu1.github.io/atcoderList/#
fun main() {
    val s = readln()
    val t  = readln()
    val u = readln()
    if(s.contains(u[0]) && t.contains(u[1])) {
        println("Yes")
        return
    }
    println("No")
}