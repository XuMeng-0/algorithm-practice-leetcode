package com.github.xumeng.java.problems.medium.problem0090;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class Solution0090Test {

    private final Solution0090 solution = new Solution0090();

    @Test
    public void test1() {
        int[] nums = {0};
        List<List<Integer>> subsets = solution.subsetsWithDup(nums);
        List<Integer> subset1 = List.of();
        List<Integer> subset2 = List.of(0);
        List<List<Integer>> expected = List.of(subset1, subset2);
        assertListEquals(expected, subsets);
    }

    @Test
    public void test2() {
        int[] nums = {1, 2};
        List<List<Integer>> subsets = solution.subsetsWithDup(nums);
        List<Integer> subset1 = List.of();
        List<Integer> subset2 = List.of(1);
        List<Integer> subset3 = List.of(2);
        List<Integer> subset4 = List.of(1, 2);
        List<List<Integer>> expected = List.of(subset1, subset2, subset3, subset4);
        assertListEquals(expected, subsets);
    }

    @Test
    public void test3() {
        int[] nums = {1, 1};
        List<List<Integer>> subsets = solution.subsetsWithDup(nums);
        List<Integer> subset1 = List.of();
        List<Integer> subset2 = List.of(1);
        List<Integer> subset3 = List.of(1, 1);
        List<List<Integer>> expected = List.of(subset1, subset2, subset3);
        assertListEquals(expected, subsets);
    }

    @Test
    public void test4() {
        int[] nums = {1, 2, 3};
        List<List<Integer>> subsets = solution.subsetsWithDup(nums);
        List<Integer> subset1 = List.of();
        List<Integer> subset2 = List.of(1);
        List<Integer> subset3 = List.of(2);
        List<Integer> subset4 = List.of(3);
        List<Integer> subset5 = List.of(1, 2);
        List<Integer> subset6 = List.of(1, 3);
        List<Integer> subset7 = List.of(2, 3);
        List<Integer> subset8 = List.of(1, 2, 3);
        List<List<Integer>> expected = List.of(subset1, subset2, subset3, subset4, subset5, subset6, subset7, subset8);
        assertListEquals(expected, subsets);
    }

    @Test
    public void test5() {
        int[] nums = {1, 2, 2};
        List<List<Integer>> subsets = solution.subsetsWithDup(nums);
        List<Integer> subset1 = List.of();
        List<Integer> subset2 = List.of(1);
        List<Integer> subset3 = List.of(2);
        List<Integer> subset4 = List.of(1, 2);
        List<Integer> subset5 = List.of(2, 2);
        List<Integer> subset6 = List.of(1, 2, 2);
        List<List<Integer>> expected = List.of(subset1, subset2, subset3, subset4, subset5, subset6);
        assertListEquals(expected, subsets);
    }

    @Test
    public void test6() {
        int[] nums = {2, 2, 2};
        List<List<Integer>> subsets = solution.subsetsWithDup(nums);
        List<Integer> subset1 = List.of();
        List<Integer> subset2 = List.of(2);
        List<Integer> subset3 = List.of(2, 2);
        List<Integer> subset4 = List.of(2, 2, 2);
        List<List<Integer>> expected = List.of(subset1, subset2, subset3, subset4);
        assertListEquals(expected, subsets);
    }

    @Test
    public void test7() {
        int[] nums = {4, 4, 4, 1, 4};
        List<List<Integer>> subsets = solution.subsetsWithDup(nums);
        List<List<Integer>> expected = new ArrayList<>();
        expected.add(List.of());
        expected.add(List.of(1));
        expected.add(List.of(4));
        expected.add(List.of(1, 4));
        expected.add(List.of(4, 4));
        expected.add(List.of(1, 4, 4));
        expected.add(List.of(4, 4, 4));
        expected.add(List.of(1, 4, 4, 4));
        expected.add(List.of(4, 4, 4, 4));
        expected.add(List.of(1, 4, 4, 4, 4));
        assertListEquals(expected, subsets);
    }

    private void assertListEquals(List<List<Integer>> expected, List<List<Integer>> subsets) {
        assertEquals(expected.size(), subsets.size());
        Integer[] array = new Integer[0];
        for (int i = 0; i < expected.size(); i++) {
            List<Integer> e1 = expected.get(i);
            List<Integer> s1 = subsets.get(i);
            assertArrayEquals(e1.toArray(array), s1.toArray(array));
        }
    }

}