package ru.javamentor;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.sql.Struct;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {
    @Test
    @DisplayName("Тест факториала для чисел от 0 до 5")
    public void testFactorialForSmallNumbers() {
        assertEquals(1, Main.factorial(0));
        assertEquals(1, Main.factorial(1));
        assertEquals(2, Main.factorial(2));
        assertEquals(6, Main.factorial(3));
        assertEquals(24, Main.factorial(4));
        assertEquals(120, Main.factorial(5));
    }

    @Test
    @DisplayName("Тест факториала для чисел от 6 до 10")
    public void testFactorialForMediumNumbers() {
        assertEquals(720, Main.factorial(6), "6! должен быть 720");
        assertEquals(5040, Main.factorial(7), "7! должен быть 5040");
        assertEquals(40320, Main.factorial(8), "8! должен быть 40320");
        assertEquals(362880, Main.factorial(9), "9! должен быть 362880");
        assertEquals(3628800L, Main.factorial(10), "10! должен быть 3628800");
    }

    @Test
    @DisplayName("Тест факториала для чисел от 11 до 20")
    public void testFactorialForLargeNumbers() {
        assertEquals(39916800L, Main.factorial(11), "11! должен быть 39916800");
        assertEquals(1307674368000L, Main.factorial(15), "15! должен быть 1307674368000");
        assertEquals(2432902008176640000L, Main.factorial(20), "20! должен быть 2432902008176640000");
        assertEquals(7034535277573963776L, Main.factorial(25), "25! должен быть 7034535277573963776");
    }
    @Test
    @DisplayName("Проверка сообщения об ошибке")
    public void testFactorialExceptionMessage() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {Main.factorial(-1);});

        String actualMessage = exception.getMessage();

        String expectedMessage = "n должно быть >= 0";
        assertTrue(actualMessage.contains(expectedMessage),  "Сообщение должно содержать: '" + expectedMessage + "', но было: '" + actualMessage + "'");


    }
}
