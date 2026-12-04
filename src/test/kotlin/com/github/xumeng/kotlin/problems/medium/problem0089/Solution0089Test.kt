package com.github.xumeng.kotlin.problems.medium.problem0089

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class Solution0089Test {

    private val solution = Solution0089()

    @Test
    fun test1() {
        val code: List<Int> = solution.grayCode(1)
        val expected: List<Int> = listOf(0, 1)
        assertArrayEquals(expected.toTypedArray(), code.toTypedArray())
    }

    @Test
    fun test2() {
        val code: List<Int> = solution.grayCode(2)
        val expected: List<Int> = listOf(0, 1, 3, 2)
        assertArrayEquals(expected.toTypedArray(), code.toTypedArray())
    }

    @Test
    fun test3() {
        val code: List<Int> = solution.grayCode(3)
        val expected: List<Int> = listOf(0, 1, 3, 2, 6, 7, 5, 4)
        assertArrayEquals(expected.toTypedArray(), code.toTypedArray())
    }

    @Test
    fun test4() {
        val code: List<Int> = solution.grayCode(4)
        val expected: List<Int> = listOf(0, 1, 3, 2, 6, 7, 5, 4, 12, 13, 15, 14, 10, 11, 9, 8)
        assertArrayEquals(expected.toTypedArray(), code.toTypedArray())
    }

}