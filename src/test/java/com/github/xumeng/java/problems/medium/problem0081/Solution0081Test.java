package com.github.xumeng.java.problems.medium.problem0081;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Solution0081Test {

    private final Solution0081 solution = new Solution0081();

    @Test
    public void test1() {
        int[] nums = {2, 5, 6, 0, 0, 1, 2};
        int target = 0;
        boolean existent = solution.search(nums, target);
        assertTrue(existent);
    }

    @Test
    public void test2() {
        int[] nums = {2, 5, 6, 0, 0, 1, 2};
        int target = 3;
        boolean existent = solution.search(nums, target);
        assertFalse(existent);
    }

    @Test
    public void test3() {
        int[] nums = {1};
        int target = 1;
        boolean existent = solution.search(nums, target);
        assertTrue(existent);
    }

    @Test
    public void test4() {
        int[] nums = {1};
        int target = 2;
        boolean existent = solution.search(nums, target);
        assertFalse(existent);
    }

    @Test
    public void test5() {
        int[] nums = {2, 1};
        int target = 1;
        boolean existent = solution.search(nums, target);
        assertTrue(existent);
    }

    @Test
    public void test6() {
        int[] nums = {2, 1};
        int target = 0;
        boolean existent = solution.search(nums, target);
        assertFalse(existent);
    }

}