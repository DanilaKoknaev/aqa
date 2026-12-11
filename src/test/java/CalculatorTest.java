import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {
    private static Calculator calc;

    @BeforeAll
    static void createCalculator(){
        calc = new Calculator();
    }

    @Test
    @DisplayName("Должен сложить 2 числа и вернуть результат")
    void shouldReturnNumberWhenAdd() {
        int result = calc.add(4, 5);

        assertEquals(9, result);
    }


    @Test
    @DisplayName("Должен произвести вычитание и вернуть результат")
    void shouldReturnNumberWhenSubtract() {
        int result = calc.subtract(4, 5);

        assertEquals(-1, result);
    }

    @Test
    @DisplayName("Должен умножить числа и вернуть результат")
    void shouldReturnNumberWhenMultiply() {
        int result = calc.multiply(2, 0);

        assertEquals(0, result);
    }

    @Test
    @DisplayName("Должен разделить 2 числа и вернуть результат")
    void shouldReturnNumberWhenDivide() {
        double result = calc.divide(5, 2);

        assertEquals(2.5, result, 0.001);
    }

    @Test
    @DisplayName("Должен выкинуть исключение при делении на 0")
    void shouldThrowExceptionWhenDivideByZero() {

        assertThrows(ArithmeticException.class, () -> calc.divide(6, 0));
    }
}