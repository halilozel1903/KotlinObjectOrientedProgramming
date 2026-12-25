package functions

import java.math.BigInteger
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class FunctionsTest {
    @Test
    fun `add returns the sum of two integers`() {
        assertEquals(46, add(12, 34))
    }

    @Test
    fun `personName returns the given value`() {
        assertEquals("Alex", personName("Alex"))
    }

    @Test
    fun `factorial of zero is one`() {
        assertEquals(BigInteger.ONE, factorial(0))
    }

    @Test
    fun `factorial of five is 120`() {
        assertEquals(120.toBigInteger(), factorial(5))
    }

    @Test
    fun `large factorials do not overflow`() {
        assertEquals(6_227_020_800.toBigInteger(), factorial(13))
        assertEquals("51090942171709440000".toBigInteger(), factorial(21))
    }

    @Test
    fun `factorial rejects negative numbers`() {
        assertFailsWith<IllegalArgumentException> {
            factorial(-1)
        }
    }
}
