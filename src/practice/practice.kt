package practice

fun main() {
    var op: (Int, Int) -> Int = ::add

    println(op(1,2))

    op = ::mul

    println(op(1,2))
}


fun add(a: Int, b: Int): Int {
    return a + b
}
fun mul(a: Int, b: Int): Int {
    return a * b
}