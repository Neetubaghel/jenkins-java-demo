package com.demo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit Tests for StringUtils class.
 */
@DisplayName("StringUtils Tests")
public class StringUtilsTest {

    private StringUtils utils;

    @BeforeEach
    void setUp() {
        utils = new StringUtils();
    }

    @Test
    @DisplayName("Reverse: basic string")
    void testReverse() {
        assertEquals("olleH", utils.reverse("Hello"));
    }

    @Test
    @DisplayName("Reverse: null throws exception")
    void testReverseNull() {
        assertThrows(IllegalArgumentException.class, () -> utils.reverse(null));
    }

    @Test
    @DisplayName("IsPalindrome: 'racecar' is palindrome")
    void testIsPalindromeTrue() {
        assertTrue(utils.isPalindrome("racecar"));
    }

    @Test
    @DisplayName("IsPalindrome: 'A man a plan a canal Panama'")
    void testIsPalindromeWithSpaces() {
        assertTrue(utils.isPalindrome("A man a plan a canal Panama"));
    }

    @Test
    @DisplayName("IsPalindrome: 'hello' is not palindrome")
    void testIsPalindromeFalse() {
        assertFalse(utils.isPalindrome("hello"));
    }

    @Test
    @DisplayName("WordCount: counts correctly")
    void testWordCount() {
        assertEquals(4, utils.wordCount("Jenkins is really cool"));
    }

    @Test
    @DisplayName("WordCount: empty string returns 0")
    void testWordCountEmpty() {
        assertEquals(0, utils.wordCount(""));
    }

    @Test
    @DisplayName("ToTitleCase: converts correctly")
    void testTitleCase() {
        assertEquals("Hello World Jenkins", utils.toTitleCase("hello world jenkins"));
    }

    @Test
    @DisplayName("IsNullOrEmpty: null returns true")
    void testIsNullOrEmptyNull() {
        assertTrue(utils.isNullOrEmpty(null));
    }

    @Test
    @DisplayName("IsNullOrEmpty: non-empty returns false")
    void testIsNullOrEmptyFalse() {
        assertFalse(utils.isNullOrEmpty("Jenkins"));
    }
}
