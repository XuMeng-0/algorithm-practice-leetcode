package com.github.xumeng.java.problems.medium.problem0096;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Solution0096Test {

    private final Solution0096 solution = new Solution0096();

    @Test
    public void test1() {
        int n = 1;
        int count = solution.numTrees(n);
        assertEquals(1, count);
    }

    @Test
    public void test2() {
        int n = 2;
        int count = solution.numTrees(n);
        assertEquals(2, count);
    }

    @Test
    public void test3() {
        int n = 3;
        int count = solution.numTrees(n);
        assertEquals(5, count);
    }

    @Test
    public void test4() {
        int n = 4;
        int count = solution.numTrees(n);
        assertEquals(14, count);
    }

    @Test
    public void test5() {
        int n = 5;
        int count = solution.numTrees(n);
        assertEquals(42, count);
    }

    @Test
    public void test6() {
        int n = 6;
        int count = solution.numTrees(n);
        assertEquals(132, count);
    }

    @Test
    public void test7() {
        int n = 7;
        int count = solution.numTrees(n);
        assertEquals(429, count);
    }

    @Test
    public void test8() {
        int n = 8;
        int count = solution.numTrees(n);
        assertEquals(1430, count);
    }

    @Test
    public void test9() {
        int n = 19;
        int count = solution.numTrees(n);
        assertEquals(1767263190, count);
    }

}