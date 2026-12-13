fun main() {
    println(2.myPow(1))
    println(2.myPow(2))
    println(2.myPow(3))
    println(2.myPow(0))

    val pr = {n: Int -> println("Результат вычисления: $n")}
    3.myPow2(3, pr)

    println()

    3.displayTypeInfo()
    "a".displayTypeInfo()
    true.displayTypeInfo()

    println()

    DataType.DoubleType(1.4).displayTypeInfo()
    DataType.UnitType().displayTypeInfo()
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

fun <T> T.displayTypeInfo() {
    when (this) {
        is String -> {
            println("это String")
        }

        is Int -> {
            println("это Int")
        }

        is DataType.DoubleType ->
            println("это DoubleType со значением ${this.value}")

        is DataType.UnitType ->
            println("это Unit")

        else -> {
            println("тип у $this неизвестен")
        }
    }
}