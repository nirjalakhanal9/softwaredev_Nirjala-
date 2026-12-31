package com.example.c39b

import org.junit.Assert.assertEquals
import org.junit.Test

class CalculatorUnitTest {
    @Test
    fun addTest() {
        // Given
        val calculator = Calculator()
        // When
        val result = calculator.add(a = 5, b = 5)
        // Then add function should return sum
        assertEquals(10, result)
    }
}