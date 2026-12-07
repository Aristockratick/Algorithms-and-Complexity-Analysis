package com.example;

import java.util.ArrayList;
import java.util.List;

public class Subsets {

    /**
     * Выводит все подмножества массива (включая пустое и полное).
     * Для каждого элемента есть два варианта: включить или не включить.
     */
    public static void generateSubsets(int[] values, int index, int[] current, int currentSize) {
        // Базовый случай: все элементы рассмотрены — выводим текущее подмножество
        if (index == values.length) {
            System.out.print("{");
            for (int i = 0; i < currentSize; i++) {
                if (i > 0) System.out.print(", ");
                System.out.print(current[i]);
            }
            System.out.println("}");
            return;
        }

        // Вариант 1: не включаем values[index] в подмножество
        generateSubsets(values, index + 1, current, currentSize);

        // Вариант 2: включаем values[index] в подмножество
        current[currentSize] = values[index];
        generateSubsets(values, index + 1, current, currentSize + 1);
    }

    /**
     * Вспомогательный метод для сбора подмножеств в список (удобно для тестирования).
     */
    public static List<List<Integer>> collectSubsets(int[] values) {
        List<List<Integer>> result = new ArrayList<>();
        int[] current = new int[values.length];
        collectSubsetsHelper(values, 0, current, 0, result);
        return result;
    }

    private static void collectSubsetsHelper(int[] values, int index,
                                             int[] current, int currentSize,
                                             List<List<Integer>> result) {
        if (index == values.length) {
            List<Integer> subset = new ArrayList<>();
            for (int i = 0; i < currentSize; i++) {
                subset.add(current[i]);
            }
            result.add(subset);
            return;
        }
        // Не включаем
        collectSubsetsHelper(values, index + 1, current, currentSize, result);
        // Включаем
        current[currentSize] = values[index];
        collectSubsetsHelper(values, index + 1, current, currentSize + 1, result);
    }
}