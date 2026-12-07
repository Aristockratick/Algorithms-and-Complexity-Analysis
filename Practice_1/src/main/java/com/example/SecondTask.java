package com.example;

public class SecondTask {

    /**
     * Рекурсивно находит уровень сигнала на участке n.
     * Формула: signal(0) = first; signal(n) = signal(n-1) + difference для n > 0.
     * По сути это арифметическая прогрессия: signal(n) = first + n * difference.
     */
    public static int signal(int first, int difference, int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Номер участка не может быть отрицательным");
        }
        // Базовый случай: нулевой участок
        if (n == 0) {
            return first;
        }
        // Рекурсивный шаг
        return signal(first, difference, n - 1) + difference;
    }
}