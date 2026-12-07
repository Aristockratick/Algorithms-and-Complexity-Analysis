package com.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class FirstTaskTest {

    // ===== Базовые случаи (однозначные числа) =====

    @ParameterizedTest
    @CsvSource({
        "0, 0",
        "1, 1",
        "7, 7",
        "9, 9"
    })
    void sumDigits_baseCase(int n, int expected) {
        assertEquals(expected, FirstTask.sumDigits(n));
    }

    // ===== Рекурсивные случаи =====

    @ParameterizedTest
    @CsvSource({
        "10, 1",
        "12, 3",
        "99, 18",
        "100, 1",
        "572, 14",
        "1005, 6",
        "9999, 36",
        "12345, 15"
    })
    void sumDigits_recursiveCase(int n, int expected) {
        assertEquals(expected, FirstTask.sumDigits(n));
    }

    // ===== Отрицательное число =====

    @Test
    void sumDigits_negative_shouldThrow() {
        assertThrows(IllegalArgumentException.class, () -> FirstTask.sumDigits(-5));
    }
}