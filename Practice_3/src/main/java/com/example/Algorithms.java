package com.example;

import java.util.Arrays;
import java.util.Random;

public class Algorithms {

    // ===== Задание 1: O(1) =====
    public static int accessElement(int[] arr, int index) {
        return arr[index];
    }

    // ===== Задание 2: O(log N) - Бинарный поиск =====
    public static int binarySearch(int[] sortedArr, int target) {
        int left = 0, right = sortedArr.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (sortedArr[mid] == target) return mid;
            if (sortedArr[mid] < target) left = mid + 1;
            else right = mid - 1;
        }
        return -1;
    }

    // ===== Задание 3: O(N) - Линейный поиск =====
    public static int linearSearch(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) return i;
        }
        return -1;
    }

    // ===== Задание 4: O(N) - Подсчет элементов > target =====
    public static int countGreaterThan(int[] arr, int target) {
        int count = 0;
        for (int x : arr) {
            if (x > target) count++;
        }
        return count;
    }

    // ===== Задание 5: O(N) - Поиск первого четного числа (Самостоятельное) =====
    public static int findFirstEven(int[] arr) {
        for (int x : arr) {
            if (x % 2 == 0) return x;
        }
        return -1;
    }

    // ===== Вспомогательные методы генерации массивов =====
    public static int[] generateRandomArray(int n, Random rnd) {
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = rnd.nextInt(1_000_000);
        return arr;
    }

    public static int[] generateSortedArray(int n) {
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = i * 2; // Четные числа: 0, 2, 4...
        return arr;
    }

    public static int[] generateAllOddsArray(int n) {
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = i * 2 + 1; // Нечетные: 1, 3, 5...
        return arr;
    }
}