package com.demo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit Tests for Calculator class.
 * Jenkins will run these automatically during the Test stage.
 */
@DisplayName("Calculator Tests")
public class CalculatorTest {

    private Calculator calc;

    @BeforeEach
    void setUp() {
        calc = new Calculator();
    }

    // ---- ADD ----
    @Test
    @DisplayName("Add: two positive numbers")
    void testAddPositive() {
        assertEquals(8, calc.add(3, 5));
    }

    @Test
    @DisplayName("Add: negative numbers")
    void testAddNegative() {
        assertEquals(-8, calc.add(-3, -5));
    }

    @Test
    @DisplayName("Add: with zero")
    void testAddZero() {
        assertEquals(5, calc.add(0, 5));
    }

    // ---- SUBTRACT ----
    @Test
    @DisplayName("Subtract: basic subtraction")
    void testSubtract() {
        assertEquals(6, calc.subtract(10, 4));
    }

    @Test
    @DisplayName("Subtract: result is negative")
    void testSubtractNegativeResult() {
        assertEquals(-7, calc.subtract(3, 10));
    }

    // ---- MULTIPLY ----
    @Test
    @DisplayName("Multiply: two positive numbers")
    void testMultiply() {
        assertEquals(20, calc.multiply(4, 5));
    }

    @Test
    @DisplayName("Multiply: by zero")
    void testMultiplyByZero() {
        assertEquals(0, calc.multiply(100, 0));
    }

    // ---- DIVIDE ----
    @Test
    @DisplayName("Divide: valid division")
    void testDivide() {
        assertEquals(5.0, calc.divide(20, 4));
    }

    @Test
    @DisplayName("Divide: division by zero throws exception")
    void testDivideByZero() {
        assertThrows(ArithmeticException.class, () -> calc.divide(10, 0));
    }

    // ---- IS EVEN ----
    @Test
    @DisplayName("IsEven: even number returns true")
    void testIsEvenTrue() {
        assertTrue(calc.isEven(8));
    }

    @Test
    @DisplayName("IsEven: odd number returns false")
    void testIsEvenFalse() {
        assertFalse(calc.isEven(7));
    }

    // ---- FACTORIAL ----
    @Test
    @DisplayName("Factorial: of 5")
    void testFactorial() {
        assertEquals(120, calc.factorial(5));
    }

    @Test
    @DisplayName("Factorial: of 0 is 1")
    void testFactorialZero() {
        assertEquals(1, calc.factorial(0));
    }

    @Test
    @DisplayName("Factorial: negative throws exception")
    void testFactorialNegative() {
        assertThrows(IllegalArgumentException.class, () -> calc.factorial(-1));
    }

    // ---- MAX ----
    @Test
    @DisplayName("Max: returns larger number")
    void testMax() {
        assertEquals(15, calc.max(10, 15));
    }

    // ---- IS PRIME ----
    @Test
    @DisplayName("IsPrime: 7 is prime")
    void testIsPrimeTrue() {
        assertTrue(calc.isPrime(7));
    }

    @Test
    @DisplayName("IsPrime: 10 is not prime")
    void testIsPrimeFalse() {
        assertFalse(calc.isPrime(10));
    }

    @Test
    @DisplayName("IsPrime: 1 is not prime")
    void testIsPrimeOne() {
        assertFalse(calc.isPrime(1));
    }
}
