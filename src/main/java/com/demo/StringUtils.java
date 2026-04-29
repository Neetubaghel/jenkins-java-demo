package com.demo;

/**
 * StringUtils - Utility methods for String operations.
 * Demonstrates another class in the project for a richer Jenkins demo.
 */
public class StringUtils {

    /**
     * Reverses a given string.
     */
    public String reverse(String input) {
        if (input == null) throw new IllegalArgumentException("Input cannot be null");
        return new StringBuilder(input).reverse().toString();
    }

    /**
     * Checks if a string is a palindrome (case-insensitive).
     */
    public boolean isPalindrome(String input) {
        if (input == null) throw new IllegalArgumentException("Input cannot be null");
        String cleaned = input.toLowerCase().replaceAll("[^a-z0-9]", "");
        return cleaned.equals(new StringBuilder(cleaned).reverse().toString());
    }

    /**
     * Counts the number of words in a string.
     */
    public int wordCount(String input) {
        if (input == null || input.trim().isEmpty()) return 0;
        return input.trim().split("\\s+").length;
    }

    /**
     * Converts string to title case.
     */
    public String toTitleCase(String input) {
        if (input == null || input.isEmpty()) return input;
        String[] words = input.toLowerCase().split("\\s+");
        StringBuilder result = new StringBuilder();
        for (String word : words) {
            if (result.length() > 0) result.append(" ");
            result.append(Character.toUpperCase(word.charAt(0))).append(word.substring(1));
        }
        return result.toString();
    }

    /**
     * Checks if a string is null or empty.
     */
    public boolean isNullOrEmpty(String input) {
        return input == null || input.trim().isEmpty();
    }
}
