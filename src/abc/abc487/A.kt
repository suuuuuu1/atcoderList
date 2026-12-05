package abc.abc487
 
//https://suuuuuu1.github.io/atcoderList/#
fun main() {
    val (a,b) = readln().split(" ").map{it.toInt()}
    val inch = 2.54
    println(if(a * inch > b) 'A' else 'B')
}