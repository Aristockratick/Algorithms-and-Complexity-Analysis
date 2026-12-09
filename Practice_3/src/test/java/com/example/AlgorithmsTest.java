package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AlgorithmsTest {

    @Test
    void testAccessElement() {
        int[] arr = {10, 20, 30};
        assertEquals(20, Algorithms.accessElement(arr, 1));
    }

    @Test
    void testBinarySearch() {
        int[] arr = {2, 4, 6, 8, 10};
        assertEquals(2, Algorithms.binarySearch(arr, 6));
        assertEquals(-1, Algorithms.binarySearch(arr, 5));
    }

    @Test
    void testLinearSearch() {
        int[] arr = {5, 3, 9, 1};
        assertEquals(2, Algorithms.linearSearch(arr, 9));
        assertEquals(-1, Algorithms.linearSearch(arr, 7));
    }

    @Test
    void testCountGreaterThan() {
        int[] arr = {1, 5, 3, 8, 2};
        assertEquals(2, Algorithms.countGreaterThan(arr, 4)); // 5 и 8
    }

    @Test
    void testFindFirstEven() {
        assertEquals(2, Algorithms.findFirstEven(new int[]{1, 3, 2, 4}));
        assertEquals(-1, Algorithms.findFirstEven(new int[]{1, 3, 5}));
        assertEquals(4, Algorithms.findFirstEven(new int[]{4, 1, 3}));
    }
}