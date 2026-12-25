package functions

import java.math.BigInteger

/**
 * Lesson: functions in Kotlin.
 *
 * A function is a reusable block of code. Kotlin prefers expression bodies
 * for short functions, named arguments at call sites, and [readln] for
 * console input instead of the older `readLine()!!` idiom.
 */
fun main() {
    println("Main metodu : ${add(first = 12, second = 34)}")
    println("Merhabalar ${personName("Halil")}")

    print("Faktoriyeli hesaplanacak değeri giriniz : ")
    val number = readln().trim().toIntOrNull()
    if (number == null || number < 0) {
        println("Sıfır ya da pozitif bir tam sayı giriniz.")
    } else {
        println("$number faktoriyeli : ${factorial(number)}")
    }
}

/** Returns the sum of [first] and [second]. */
fun add(first: Int, second: Int): Int {
    val total = first + second
    println("Toplam metodu : $total")
    return total
}

/** Returns the given person name. Short functions can use an expression body. */
fun personName(value: String): String = value

/**
 * Calculates `n!` with an iterative loop.
 *
 * The result is a [BigInteger] because factorials grow fast: `13!` no longer
 * fits in an `Int` and `21!` no longer fits in a `Long`. Those types would
 * overflow and give a wrong number without any error.
 *
 * A more idiomatic alternative is `(1..n).fold(BigInteger.ONE) { acc, value -> acc * value.toBigInteger() }`.
 * The loop is kept here because it is easier to follow while learning.
 *
 * @throws IllegalArgumentException if [n] is negative
 */
fun factorial(n: Int): BigInteger {
    require(n >= 0) { "Factorial is not defined for negative numbers: $n" }

    var result = BigInteger.ONE
    for (counter in 1..n) {
        result *= counter.toBigInteger()
    }
    return result
}
