package com.github.xumeng.kotlin.problems.medium.problem0081

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class Solution0081Test {

    private val solution = Solution0081()

    @Test
    fun test1() {
        val nums = intArrayOf(2, 5, 6, 0, 0, 1, 2)
        val target = 0
        val existent: Boolean = solution.search(nums, target)
        assertTrue(existent)
    }

    @Test
    fun test2() {
        val nums = intArrayOf(2, 5, 6, 0, 0, 1, 2)
        val target = 3
        val existent: Boolean = solution.search(nums, target)
        assertFalse(existent)
    }

    @Test
    fun test3() {
        val nums = intArrayOf(1)
        val target = 1
        val existent: Boolean = solution.search(nums, target)
        assertTrue(existent)
    }

    @Test
    fun test4() {
        val nums = intArrayOf(1)
        val target = 2
        val existent: Boolean = solution.search(nums, target)
        assertFalse(existent)
    }

    @Test
    fun test5() {
        val nums = intArrayOf(2, 1)
        val target = 1
        val existent: Boolean = solution.search(nums, target)
        assertTrue(existent)
    }

    @Test
    fun test6() {
        val nums = intArrayOf(2, 1)
        val target = 0
        val existent: Boolean = solution.search(nums, target)
        assertFalse(existent)
    }

}