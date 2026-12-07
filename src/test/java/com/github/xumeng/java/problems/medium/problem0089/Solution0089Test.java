package com.github.xumeng.java.problems.medium.problem0089;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class Solution0089Test {

    private final Solution0089 solution = new Solution0089();
    private final Integer[] targetType = new Integer[0];

    @Test
    public void test1() {
        List<Integer> code = solution.grayCode(1);
        List<Integer> expected = List.of(0, 1);
        assertArrayEquals(expected.toArray(targetType), code.toArray(targetType));
    }

    @Test
    public void test2() {
        List<Integer> code = solution.grayCode(2);
        List<Integer> expected = List.of(0, 1, 3, 2);
        assertArrayEquals(expected.toArray(targetType), code.toArray(targetType));
    }

    @Test
    public void test3() {
        List<Integer> code = solution.grayCode(3);
        List<Integer> expected = List.of(0, 1, 3, 2, 6, 7, 5, 4);
        assertArrayEquals(expected.toArray(targetType), code.toArray(targetType));
    }

    @Test
    public void test4() {
        List<Integer> code = solution.grayCode(4);
        List<Integer> expected = List.of(0, 1, 3, 2, 6, 7, 5, 4, 12, 13, 15, 14, 10, 11, 9, 8);
        assertArrayEquals(expected.toArray(targetType), code.toArray(targetType));
    }

}