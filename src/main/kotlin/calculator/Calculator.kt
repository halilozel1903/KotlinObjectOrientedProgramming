package calculator

import java.time.LocalTime
import java.time.format.DateTimeFormatter

/**
 * Lesson: functions working together in a small program.
 *
 * The original example was a menu-driven calculator. The same flow is kept,
 * but input uses [readln], time comes from `java.time`, and the menu options
 * are modeled as an [enum class] — a simple object-oriented type.
 */
fun main() {
    while (true) {
        val choice = showMenu() ?: continue
        if (choice == MenuOption.EXIT) break

        val first = readNumber("Birinci sayıyı giriniz : ")
        val second = readNumber("İkinci sayıyı giriniz : ")

        when (choice) {
            MenuOption.ADD -> println("Sayıların toplamı : ${add(first, second)}")
            MenuOption.SUBTRACT -> println("Sayıların farkı : ${subtract(first, second)}")
            MenuOption.MULTIPLY -> println("Sayıların çarpımı : ${multiply(first, second)}")
            MenuOption.DIVIDE -> divide(first, second)
                ?.let { println("Sayıların bölümü : $it") }
                ?: println("Bölen sayı sıfır olamaz !!")
            MenuOption.EXIT -> Unit
        }
    }
}

enum class MenuOption(val code: Int) {
    ADD(1),
    SUBTRACT(2),
    MULTIPLY(3),
    DIVIDE(4),
    EXIT(5);

    companion object {
        fun from(code: Int): MenuOption? = entries.find { it.code == code }
    }
}

fun add(first: Int, second: Int): Int = first + second

fun subtract(first: Int, second: Int): Int = first - second

fun multiply(first: Int, second: Int): Int = first * second

/** Integer division. Returns `null` when [second] is zero. */
fun divide(first: Int, second: Int): Int? =
    if (second == 0) null else first / second

/** Asks again until the input is a whole number, so a typo does not end the program. */
fun readNumber(prompt: String): Int {
    while (true) {
        print(prompt)
        readln().trim().toIntOrNull()?.let { return it }
        println("Lütfen bir tam sayı giriniz.")
    }
}

fun showMenu(): MenuOption? {
    val time = currentTime()
    println("----------- MENU  $time ------------")
    println("1 - Topla")
    println("2 - Çıkar")
    println("3 - Çarp")
    println("4 - Böl")
    println("5 - Çıkış")
    print("Seçiminiz : ")

    val choice = readln().trim().toIntOrNull()
    val option = choice?.let(MenuOption::from)
    if (option == null) {
        println("Hatalı giriş yaptınız !!!")
    }
    return option
}

private val timeFormatter: DateTimeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss")

fun currentTime(): String = LocalTime.now().format(timeFormatter)
