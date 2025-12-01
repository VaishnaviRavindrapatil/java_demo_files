

# ---- Auto-generated tests ----
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class StringUtilTest {

    @Test
    void testIsPalindromeWithValidPalindrome() {
        assertTrue(StringUtil.isPalindrome("madam"), "The string 'madam' should be a palindrome.");
        assertTrue(StringUtil.isPalindrome("racecar"), "The string 'racecar' should be a palindrome.");
        assertTrue(StringUtil.isPalindrome("a"), "A single character string should be a palindrome.");
        assertTrue(StringUtil.isPalindrome(""), "An empty string should be a palindrome.");
    }

    @Test
    void testIsPalindromeWithInvalidPalindrome() {
        assertFalse(StringUtil.isPalindrome("hello"), "The string 'hello' should not be a palindrome.");
        assertFalse(StringUtil.isPalindrome("world"), "The string 'world' should not be a palindrome.");
        assertFalse(StringUtil.isPalindrome("Java"), "The string 'Java' should not be a palindrome.");
    }

    @Test
    void testIsPalindromeWithMixedCase() {
        assertTrue(StringUtil.isPalindrome("Madam"), "The string 'Madam' should be a palindrome (case insensitive).");
        assertTrue(StringUtil.isPalindrome("RaceCar"), "The string 'RaceCar' should be a palindrome (case insensitive).");
        assertFalse(StringUtil.isPalindrome("HelloWorld"), "The string 'HelloWorld' should not be a palindrome.");
    }

    @Test
    void testIsPalindromeWithSpecialCharacters() {
        assertTrue(StringUtil.isPalindrome("A man, a plan, a canal, Panama"), 
            "The string 'A man, a plan, a canal, Panama' should be a palindrome (ignoring spaces and punctuation).");
        assertTrue(StringUtil.isPalindrome("No 'x' in Nixon"), 
            "The string 'No 'x' in Nixon' should be a palindrome (ignoring spaces and punctuation).");
        assertFalse(StringUtil.isPalindrome("This is not a palindrome!"), 
            "The string 'This is not a palindrome!' should not be a palindrome.");
    }

    @Test
    void testIsPalindromeWithNumbers() {
        assertTrue(StringUtil.isPalindrome("12321"), "The string '12321' should be a palindrome.");
        assertFalse(StringUtil.isPalindrome("12345"), "The string '12345' should not be a palindrome.");
    }

    @Test
    void testIsPalindromeWithNull() {
        assertThrows(IllegalArgumentException.class, () -> StringUtil.isPalindrome(null), 
            "Passing null should throw an IllegalArgumentException.");
    }
}
