fun main() {
    println(2.myPow(1))
    println(2.myPow(2))
    println(2.myPow(3))
    println(2.myPow(0))

    val pr = {n: Int -> println("Результат вычисления: $n")}
    3.myPow2(3, pr)
}

fun Int.myPow(pow: Int): Int {
    var res = 1
    repeat(pow) { res *= this }
    return res
}

fun Int.myPow2(pow: Int, l: (Int) -> Unit) {
    var res = 1
    repeat(pow) { res *= this }
    l(res)
}