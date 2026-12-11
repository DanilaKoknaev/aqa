

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class StringUtilsTest {

    @ParameterizedTest
    @DisplayName("Должен вернуть true при проверке строки на палиндром")
    @ValueSource(strings = {"level","", "RaceCar"})
    void shouldReturnTrueWhenIsPalindrome(String s) {
        StringUtils su = new StringUtils();

        boolean palindrome = su.isPalindrome(s);

        assertEquals(true, palindrome);

    }

    @ParameterizedTest
    @DisplayName("Должен вернуть false при проверке строки на палиндром")
    @ValueSource(strings = {"hello", "world"})
    void shouldReturnFalseWhenIsPalindrome(String s) {
        StringUtils su = new StringUtils();

        boolean palindrome = su.isPalindrome(s);

        assertEquals(false, palindrome);

    }

    @Test
    @DisplayName("Должен вернуть false при проверке строки на палиндром")
    void shouldReturnFalseWhenIsPalindromeAndStringNull() {
        StringUtils su = new StringUtils();
        String s = null;

        boolean palindrome = su.isPalindrome(s);

        assertEquals(false, palindrome);
    }
}