import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CounterVowelTest {

    private static CounterVowel counterVowel;

    @BeforeAll
    static void setUp(){
        counterVowel = new CounterVowel();
    }

    @Test
    @DisplayName("Метод должен возвращать число, когда строка содержит гласные")
    void shouldReturnNumberWhenStringContainsVowel() {
        String s = "hello";

        int counter = counterVowel.countVowels(s);

        assertEquals(2, counter);
    }

    @Test
    @DisplayName("Метод должен возвращать 0, если строка не содержит гласные")
    void shouldReturnZeroWhenStringDoesntContainsVowel() {
        String s = "xyz";

        int counter = counterVowel.countVowels(s);

        assertEquals(0, counter);
    }

    @Test
    @DisplayName("Метод должен возвращать 0, если строка пустая")
    void shouldReturnZeroWhenStringIsBlank() {
        String s = "";

        int counter = counterVowel.countVowels(s);

        assertEquals(0, counter);
    }

    @Test
    @DisplayName("Метод должен возвращать 0, если строка null")
    void shouldReturnZeroWhenStringIsNull() {
        String s = null;

        int counter = counterVowel.countVowels(s);

        assertEquals(0, counter);
    }

    @Test
    @DisplayName("Метод должен возвращать число, если строка содержит заглавные гласные")
    void shouldReturnZeroWhenStringContainsVowelUpperCase() {
        String s = "AEIOU";

        int counter = counterVowel.countVowels(s);

        assertEquals(5, counter);
    }
}
