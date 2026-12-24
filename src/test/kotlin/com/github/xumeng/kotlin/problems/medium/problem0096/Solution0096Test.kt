package com.github.xumeng.kotlin.problems.medium.problem0096

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class Solution0096Test {

    private val solution = Solution0096()

    @Test
    fun test1() {
        val n = 1
        val count = solution.numTrees(n)
        assertEquals(1, count)
    }

    @Test
    fun test2() {
        val n = 2
        val count = solution.numTrees(n)
        assertEquals(2, count)
    }

    @Test
    fun test3() {
        val n = 3
        val count = solution.numTrees(n)
        assertEquals(5, count)
    }

    @Test
    fun test4() {
        val n = 4
        val count = solution.numTrees(n)
        assertEquals(14, count)
    }

    @Test
    fun test5() {
        val n = 5
        val count = solution.numTrees(n)
        assertEquals(42, count)
    }

    @Test
    fun test6() {
        val n = 6
        val count = solution.numTrees(n)
        assertEquals(132, count)
    }

    @Test
    fun test7() {
        val n = 7
        val count = solution.numTrees(n)
        assertEquals(429, count)
    }

    @Test
    fun test8() {
        val n = 8
        val count = solution.numTrees(n)
        assertEquals(1430, count)
    }

    @Test
    fun test9() {
        val n = 19
        val count = solution.numTrees(n)
        assertEquals(1767263190, count)
    }

}