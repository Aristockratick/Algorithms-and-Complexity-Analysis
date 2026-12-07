package com.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.math.BigInteger;

import static org.junit.jupiter.api.Assertions.*;

class FactorialTest {

    // ===== Базовые случаи =====

    @Test
    void factorialLong_baseCase_zero() {
        assertEquals(1L, Factorial.factorialLong(0));
    }

    @Test
    void factorialLong_baseCase_one() {
        assertEquals(1L, Factorial.factorialLong(1));
    }

    @Test
    void factorialBigInteger_baseCase_zero() {
        assertEquals(BigInteger.ONE, Factorial.factorialBigInteger(0));
    }

    @Test
    void factorialBigInteger_baseCase_one() {
        assertEquals(BigInteger.ONE, Factorial.factorialBigInteger(1));
    }

    // ===== Рекурсивные случаи =====

    @ParameterizedTest
    @CsvSource({
        "2, 2",
        "3, 6",
        "4, 24",
        "5, 120",
        "10, 3628800",
        "15, 1307674368000",
        "20, 2432902008176640000"
    })
    void factorialLong_recursiveCases(long n, long expected) {
        assertEquals(expected, Factorial.factorialLong(n));
    }

    @ParameterizedTest
    @CsvSource({
        "2, 2",
        "3, 6",
        "4, 24",
        "5, 120",
        "10, 3628800",
        "15, 1307674368000",
        "20, 2432902008176640000",
        "25, 15511210043330985984000000",
        "30, 265252859812191058636308480000000"
    })
    void factorialBigInteger_recursiveCases(long n, String expected) {
        assertEquals(new BigInteger(expected), Factorial.factorialBigInteger(n));
    }

    // ===== Сравнение двух версий и поиск переполнения =====

    @Test
    void findOverflowPoint_shouldBe21() {
        // 20! помещается в long, 21! — уже нет
        assertEquals(21L, Factorial.findOverflowPoint());
    }

    @Test
    void factorialLong_vs_BigInteger_upTo20_shouldMatch() {
        for (long n = 0; n <= 20; n++) {
            assertEquals(
                Factorial.factorialBigInteger(n),
                BigInteger.valueOf(Factorial.factorialLong(n)),
                "Результаты должны совпадать для n = " + n
            );
        }
    }

    @Test
    void factorialLong_at21_shouldOverflow() {
        long longResult = Factorial.factorialLong(21);
        BigInteger bigResult = Factorial.factorialBigInteger(21);
        assertNotEquals(
            bigResult,
            BigInteger.valueOf(longResult),
            "На n=21 long-версия должна давать некорректный результат"
        );
    }

    // ===== Отрицательное число =====

    @Test
    void factorialLong_negative_shouldThrow() {
        assertThrows(IllegalArgumentException.class, () -> Factorial.factorialLong(-1));
    }

    @Test
    void factorialBigInteger_negative_shouldThrow() {
        assertThrows(IllegalArgumentException.class, () -> Factorial.factorialBigInteger(-1));
    }
}