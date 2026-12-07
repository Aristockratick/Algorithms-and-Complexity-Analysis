package com.example;

public class FirstTask {

    /**
     * Рекурсивно находит сумму цифр неотрицательного числа.
     * База: если число однозначное (0..9), возвращаем его.
     * Шаг: последняя цифра (n % 10) + сумма цифр оставшейся части (n / 10).
     */
    public static int sumDigits(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Число должно быть неотрицательным");
        }
        // Базовый случай: однозначное число
        if (n < 10) {
            return n;
        }
        // Рекурсивный шаг
        return (n % 10) + sumDigits(n / 10);
    }
}