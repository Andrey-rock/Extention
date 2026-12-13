fun main() {
    println(2.myPow(1))
    println(2.myPow(2))
    println(2.myPow(3))
    println(2.myPow(0))
}

fun Int.myPow(pow: Int): Int {
    var res = 1
    repeat(pow) { res *= this }
    return res
}