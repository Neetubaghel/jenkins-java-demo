package com.demo;

/**
 * Calculator - Core business logic class.
 * Provides basic arithmetic and utility operations.
 */
public class Calculator {

    /**
     * Adds two integers.
     */
    public int add(int a, int b) {
        return a + b;
    }

    /**
     * Subtracts b from a.
     */
    public int subtract(int a, int b) {
        return a - b;
    }

    /**
     * Multiplies two integers.
     */
    public int multiply(int a, int b) {
        return a * b;
    }

    /**
     * Divides a by b.
     * @throws ArithmeticException if b is zero.
     */
    public double divide(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Division by zero is not allowed!");
        }
        return (double) a / b;
    }

    /**
     * Returns true if n is even.
     */
    public boolean isEven(int n) {
        return n % 2 == 0;
    }

    /**
     * Returns factorial of n.
     * @throws IllegalArgumentException for negative input.
     */
    public long factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Factorial undefined for negative numbers.");
        }
        if (n == 0 || n == 1) return 1;
        return n * factorial(n - 1);
    }

    /**
     * Returns the larger of two numbers.
     */
    public int max(int a, int b) {
        return (a >= b) ? a : b;
    }

    /**
     * Returns true if a number is prime.
     */
    public boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    }
}
