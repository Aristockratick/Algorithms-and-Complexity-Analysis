package com.example;

import java.math.BigInteger;

public class Factorial {

    /**
     * Рекурсивный расчёт факториала с результатом типа long.
     * Переполнение происходит при n >= 21, так как 20! = 2 432 902 008 176 640 000
     * (максимальное значение, помещающееся в long).
     */
    public static long factorialLong(long n) {
        if (n < 0) {
            throw new IllegalArgumentException("Факториал не определён для отрицательных чисел");
        }
        // Базовый случай: 0! = 1, 1! = 1
        if (n == 0 || n == 1) {
            return 1;
        }
        // Рекурсивный случай: n! = n * (n-1)!
        return n * factorialLong(n - 1);
    }

    /**
     * Рекурсивный расчёт факториала с результатом типа BigInteger.
     * Переполнения не происходит.
     */
    public static BigInteger factorialBigInteger(long n) {
        if (n < 0) {
            throw new IllegalArgumentException("Факториал не определён для отрицательных чисел");
        }
        // Базовый случай
        if (n == 0 || n == 1) {
            return BigInteger.ONE;
        }
        // Рекурсивный случай: n! = n * (n-1)!
        return BigInteger.valueOf(n).multiply(factorialBigInteger(n - 1));
    }

    /**
     * Находит наименьшее n, при котором factorialLong даёт некорректный результат
     * из-за переполнения long.
     */
    public static long findOverflowPoint() {
        for (long n = 0; n <= 30; n++) {
            long longResult = factorialLong(n);
            BigInteger bigResult = factorialBigInteger(n);
            // Сравниваем: если long-версия не совпадает с BigInteger — переполнение
            if (BigInteger.valueOf(longResult).compareTo(bigResult) != 0) {
                return n;
            }
        }
        return -1; // переполнения не обнаружено (не должно случиться)
    }
}