package com.example;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;
import java.util.Random;

public class BenchmarkRunner {

    private static final int[] SIZES = {10, 100, 1_000, 2_000, 4_000, 8_000, 16_000, 32_000, 64_000, 128_000};
    private static final int REPEATS = 5;
    private static final String SEP = ";"; // разделитель для русской локали Excel

    public static void main(String[] args) throws IOException {
        try (PrintWriter out = new PrintWriter(new FileWriter("results.csv"))) {
            Random rnd = new Random(42);

            writeHeader(out, "=== ЗАДАНИЕ 1: O(1) - Доступ по индексу ===");
            measure(out, "Случайный индекс", () -> {
                for (int n : SIZES) {
                    int[] arr = Algorithms.generateRandomArray(n, rnd);
                    Algorithms.accessElement(arr, rnd.nextInt(n));
                }
            });

            writeHeader(out, "=== ЗАДАНИЕ 2: O(log N) - Бинарный поиск ===");
            measure(out, "Поиск первого элемента (target=0)", () -> {
                for (int n : SIZES) Algorithms.binarySearch(Algorithms.generateSortedArray(n), 0);
            });
            measure(out, "Поиск случайного элемента", () -> {
                Random r = new Random(42);
                for (int n : SIZES) { int[] a = Algorithms.generateSortedArray(n); Algorithms.binarySearch(a, a[r.nextInt(n)]); }
            });
            measure(out, "Поиск отсутствующего элемента", () -> {
                for (int n : SIZES) Algorithms.binarySearch(Algorithms.generateSortedArray(n), -1);
            });

            writeHeader(out, "=== ЗАДАНИЕ 3: O(N) - Линейный поиск ===");
            measure(out, "Поиск первого элемента (target=arr[0])", () -> {
                for (int n : SIZES) { int[] a = Algorithms.generateRandomArray(n, rnd); Algorithms.linearSearch(a, a[0]); }
            });
            measure(out, "Поиск случайного элемента", () -> {
                Random r = new Random(42);
                for (int n : SIZES) { int[] a = Algorithms.generateRandomArray(n, r); Algorithms.linearSearch(a, a[r.nextInt(n)]); }
            });
            measure(out, "Поиск отсутствующего элемента (target=-1)", () -> {
                for (int n : SIZES) Algorithms.linearSearch(Algorithms.generateRandomArray(n, rnd), -1);
            });

            writeHeader(out, "=== ЗАДАНИЕ 4: O(N) - Подсчет элементов > target ===");
            measure(out, "Все элементы > target", () -> {
                for (int n : SIZES) Algorithms.countGreaterThan(Algorithms.generateRandomArray(n, rnd), -1);
            });
            measure(out, "Случайное количество соответствий", () -> {
                for (int n : SIZES) Algorithms.countGreaterThan(Algorithms.generateRandomArray(n, rnd), 500_000);
            });
            measure(out, "Ни один элемент не > target", () -> {
                for (int n : SIZES) Algorithms.countGreaterThan(Algorithms.generateRandomArray(n, rnd), 2_000_000);
            });

            writeHeader(out, "=== ЗАДАНИЕ 5: O(N) - Поиск первого четного (Самостоятельное) ===");
            measure(out, "Лучший случай (arr[0] четное)", () -> {
                for (int n : SIZES) { int[] a = Algorithms.generateRandomArray(n, rnd); a[0] = 2; Algorithms.findFirstEven(a); }
            });
            measure(out, "Средний случай (случайный массив)", () -> {
                for (int n : SIZES) Algorithms.findFirstEven(Algorithms.generateRandomArray(n, rnd));
            });
            measure(out, "Худший случай (все нечетные)", () -> {
                for (int n : SIZES) Algorithms.findFirstEven(Algorithms.generateAllOddsArray(n));
            });
        }
        System.out.println("Готово! Файл results.csv создан в корне проекта.");
    }

    private static void writeHeader(PrintWriter out, String title) {
        out.println();
        out.println(title);
    }

    private static void measure(PrintWriter out, String caseName, Runnable action) {
        out.println("Случай: " + caseName);
        out.println(join("N", "Run1", "Run2", "Run3", "Run4", "Run5", "Average"));

        for (int n : SIZES) {
            long[] times = new long[REPEATS];
            // прогрев перед замером
            for (int w = 0; w < 100; w++) action.run();

            long start = System.nanoTime();
            action.run();
            long end = System.nanoTime();
            times[0] = end - start;

            // остальные повторы
            for (int i = 1; i < REPEATS; i++) {
                long s = System.nanoTime();
                action.run();
                long e = System.nanoTime();
                times[i] = e - s;
            }

            long sum = 0;
            String[] cells = new String[REPEATS + 2];
            cells[0] = String.valueOf(n);
            for (int i = 0; i < REPEATS; i++) { cells[i + 1] = String.valueOf(times[i]); sum += times[i]; }
            cells[REPEATS + 1] = String.valueOf(sum / REPEATS);
            out.println(join(cells));
        }
    }

    private static String join(String... parts) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < parts.length; i++) {
            if (i > 0) sb.append(SEP);
            sb.append(parts[i]);
        }
        return sb.toString();
    }
}
