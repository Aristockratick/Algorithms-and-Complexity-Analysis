package com.example;

import java.util.ArrayList;
import java.util.List;

public class FirstTask {

    /**
     * Находит пересечение двух отсортированных списков.
     * Каждый элемент в результате встречается один раз.
     * Использует метод двух указателей — O(n + m).
     */
    public static List<Integer> intersection(int[] list1, int[] list2) {
        List<Integer> result = new ArrayList<>();
        int i = 0, j = 0;

        while (i < list1.length && j < list2.length) {
            if (list1[i] == list2[j]) {
                // Добавляем только если это не дубликат предыдущего
                if (result.isEmpty() || result.get(result.size() - 1) != list1[i]) {
                    result.add(list1[i]);
                }
                i++;
                j++;
            } else if (list1[i] < list2[j]) {
                i++;
            } else {
                j++;
            }
        }

        return result;
    }
}