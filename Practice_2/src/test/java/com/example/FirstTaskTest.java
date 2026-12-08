package com.example;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class FirstTaskTest {

    @Test
    void intersection_exampleFromTask() {
        int[] list1 = {10, 20, 40};
        int[] list2 = {15, 20, 40};
        List<Integer> result = FirstTask.intersection(list1, list2);
        assertEquals(List.of(20, 40), result);
    }

    @Test
    void intersection_noCommonElements() {
        int[] list1 = {1, 3, 5};
        int[] list2 = {2, 4, 6};
        List<Integer> result = FirstTask.intersection(list1, list2);
        assertTrue(result.isEmpty());
    }

    @Test
    void intersection_identicalLists() {
        int[] list1 = {1, 2, 3};
        int[] list2 = {1, 2, 3};
        List<Integer> result = FirstTask.intersection(list1, list2);
        assertEquals(List.of(1, 2, 3), result);
    }

    @Test
    void intersection_withDuplicates() {
        int[] list1 = {1, 2, 2, 3};
        int[] list2 = {2, 2, 4};
        List<Integer> result = FirstTask.intersection(list1, list2);
        assertEquals(List.of(2), result); // каждый элемент один раз
    }

    @Test
    void intersection_emptyLists() {
        int[] list1 = {};
        int[] list2 = {1, 2, 3};
        List<Integer> result = FirstTask.intersection(list1, list2);
        assertTrue(result.isEmpty());
    }

    @Test
    void intersection_oneElement() {
        int[] list1 = {5};
        int[] list2 = {5};
        List<Integer> result = FirstTask.intersection(list1, list2);
        assertEquals(List.of(5), result);
    }
}