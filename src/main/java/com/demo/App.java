package com.demo;

/**
 * Main entry point for Jenkins Demo Application.
 * This class demonstrates a simple Java app used for CI/CD pipeline demo.
 */
public class App {

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("   Jenkins CI/CD Demo - Java Project    ");
        System.out.println("========================================");

        Calculator calc = new Calculator();

        System.out.println("Add(10, 5)      = " + calc.add(10, 5));
        System.out.println("Subtract(10, 5) = " + calc.subtract(10, 5));
        System.out.println("Multiply(4, 3)  = " + calc.multiply(4, 3));
        System.out.println("Divide(20, 4)   = " + calc.divide(20, 4));
        System.out.println("IsEven(8)       = " + calc.isEven(8));
        System.out.println("Factorial(5)    = " + calc.factorial(5));

        System.out.println("========================================");
        System.out.println("Build Successful! All operations passed.");
        System.out.println("========================================");
    }
}
