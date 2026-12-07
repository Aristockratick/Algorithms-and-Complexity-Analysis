package com.example;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class SubsetsTest {

    @Test
    void generateSubsets_emptyArray_shouldProduceOneEmptySubset() {
        List<List<Integer>> subsets = Subsets.collectSubsets(new int[]{});
        assertEquals(1, subsets.size());
        assertTrue(subsets.get(0).isEmpty());
    }

    @Test
    void generateSubsets_singleElement_shouldProduceTwoSubsets() {
        List<List<Integer>> subsets = Subsets.collectSubsets(new int[]{1});
        assertEquals(2, subsets.size());
        // Должны быть: {} и {1}
        Set<String> subsetStrings = toSetOfStrings(subsets);
        assertTrue(subsetStrings.contains("[]"));
        assertTrue(subsetStrings.contains("[1]"));
    }

    @Test
    void generateSubsets_twoElements_shouldProduceFourSubsets() {
        List<List<Integer>> subsets = Subsets.collectSubsets(new int[]{1, 2});
        assertEquals(4, subsets.size());
        Set<String> subsetStrings = toSetOfStrings(subsets);
        assertTrue(subsetStrings.contains("[]"));
        assertTrue(subsetStrings.contains("[1]"));
        assertTrue(subsetStrings.contains("[2]"));
        assertTrue(subsetStrings.contains("[1, 2]"));
    }

    @Test
    void generateSubsets_threeElements_shouldProduceEightSubsets() {
        List<List<Integer>> subsets = Subsets.collectSubsets(new int[]{1, 2, 3});
        assertEquals(8, subsets.size());
        Set<String> subsetStrings = toSetOfStrings(subsets);
        assertTrue(subsetStrings.contains("[]"));
        assertTrue(subsetStrings.contains("[1]"));
        assertTrue(subsetStrings.contains("[2]"));
        assertTrue(subsetStrings.contains("[3]"));
        assertTrue(subsetStrings.contains("[1, 2]"));
        assertTrue(subsetStrings.contains("[1, 3]"));
        assertTrue(subsetStrings.contains("[2, 3]"));
        assertTrue(subsetStrings.contains("[1, 2, 3]"));
    }

    @Test
    void generateSubsets_totalCount_shouldBe2PowN() {
        for (int n = 0; n <= 10; n++) {
            int[] values = new int[n];
            for (int i = 0; i < n; i++) values[i] = i + 1;
            List<List<Integer>> subsets = Subsets.collectSubsets(values);
            assertEquals((int) Math.pow(2, n), subsets.size(),
                "Для массива из " + n + " элементов должно быть 2^" + n + " подмножеств");
        }
    }

    /**
     * Превращает список подмножеств в множество строк для удобного сравнения
     * без учёта порядка.
     */
    private Set<String> toSetOfStrings(List<List<Integer>> subsets) {
        Set<String> result = new HashSet<>();
        for (List<Integer> subset : subsets) {
            result.add(subset.toString());
        }
        return result;
    }
}