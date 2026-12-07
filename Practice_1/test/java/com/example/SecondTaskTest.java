package com.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class SecondTaskTest {

    // ===== Базовый случай: n = 0 =====

    @Test
    void signal_baseCase_nIsZero() {
        assertEquals(12, SecondTask.signal(12, -3, 0));
    }

    @Test
    void signal_baseCase_nIsZero_anotherFirst() {
        assertEquals(5, SecondTask.signal(5, 2, 0));
    }

    @Test
    void signal_baseCase_nIsZero_zeroDifference() {
        assertEquals(42, SecondTask.signal(42, 0, 0));
    }

    // ===== Рекурсивные случаи =====

    @ParameterizedTest
    @CsvSource({
        "12, -3, 4, 0",
        "5, 2, 3, 11",
        "10, 1, 5, 15",
        "0, 5, 10, 50",
        "100, -10, 3, 70",
        "1, 0, 100, 1"
    })
    void signal_recursiveCase(int first, int difference, int n, int expected) {
        assertEquals(expected, SecondTask.signal(first, difference, n));
    }

    // ===== Отрицательный участок =====

    @Test
    void signal_negativeN_shouldThrow() {
        assertThrows(IllegalArgumentException.class, () -> SecondTask.signal(10, 1, -1));
    }
}