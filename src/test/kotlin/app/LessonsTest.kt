package app

import java.io.ByteArrayOutputStream
import java.io.PrintStream
import kotlin.test.Test
import kotlin.test.assertContains

/** Runs whole lessons, the interactive ones with typed input, and checks the console output. */
class LessonsTest {

    @Test
    fun `calculator adds, survives a typo and refuses to divide by zero`() {
        val output = run("calculator.CalculatorKt", "1", "12", "abc", "30", "4", "8", "0", "9", "5")
        assertContains(output, "Lütfen bir tam sayı giriniz.")
        assertContains(output, "Sayıların toplamı : 42")
        assertContains(output, "Bölen sayı sıfır olamaz !!")
        assertContains(output, "Hatalı giriş yaptınız !!!")
    }

    @Test
    fun `functions lesson calculates a factorial`() {
        assertContains(run("functions.FunctionsKt", "20"), "20 faktoriyeli : 2432902008176640000")
        assertContains(run("functions.FunctionsKt", "x"), "pozitif bir tam sayı")
        assertContains(run("functions.FunctionsKt", "-1"), "pozitif bir tam sayı")
    }

    @Test
    fun `overloading picks a function by its arguments`() {
        val output = run("overloading.MethodOverloadingKt")
        listOf("toplamları : 46", "toplamları : 8", "toplamları : 30", "Toplamlar : 21", "toplamları : 4.6", "Toplamı : 55")
            .forEach { assertContains(output, it) }
    }

    @Test
    fun `remaining lessons run to the end`() {
        assertContains(run("classes.ClassesAndObjectsKt"), "Surname: Lee")
        assertContains(run("inheritance.InheritanceAndInterfacesKt"), "Balance: 120.0")
        assertContains(run("modern.DataAndSealedClassesKt"), "Error: Division by zero")
        assertContains(run("scope.ScopeFunctionsKt"), "Label: Alex, blank email: null")
        assertContains(run("delegation.DelegationKt"), "Lazy property reused: Report for 2 tasks")
        assertContains(run("nested.NestedClassesKt"), "Cart total for Alex: 14.5")
    }

    @Test
    fun `lesson index lists every lesson`() {
        val output = run("app.ExamplesKt")
        listOf("Functions", "Calculator", "Overloading", "Classes", "Inheritance", "DataClasses", "ScopeFunctions", "Delegation", "NestedClasses")
            .forEach { assertContains(output, "./gradlew run$it") }
    }

    private fun run(className: String, vararg input: String): String {
        val captured = ByteArrayOutputStream()
        val originalOut = System.out
        val originalIn = System.`in`
        System.setOut(PrintStream(captured, true, Charsets.UTF_8))
        System.setIn(input.joinToString("\n", postfix = "\n").byteInputStream())
        try {
            Class.forName(className).getMethod("main").invoke(null)
        } finally {
            System.setOut(originalOut)
            System.setIn(originalIn)
        }
        return captured.toString(Charsets.UTF_8)
    }
}
