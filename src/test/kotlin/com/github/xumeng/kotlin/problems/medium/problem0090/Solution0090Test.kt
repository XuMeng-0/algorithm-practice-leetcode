package com.github.xumeng.kotlin.problems.medium.problem0090

import org.junit.jupiter.api.Assertions.assertArrayEquals
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class Solution0090Test {

    private val solution = Solution0090()

    @Test
    fun test1() {
        val nums = intArrayOf(0)
        val subsets: List<List<Int>> = solution.subsetsWithDup(nums)
        val subset1: List<Int> = listOf()
        val subset2: List<Int> = listOf(0)
        val expected: List<List<Int>> = listOf(subset1, subset2)
        assertListEquals(expected, subsets)
    }

    @Test
    fun test2() {
        val nums = intArrayOf(1, 2)
        val subsets: List<List<Int>> = solution.subsetsWithDup(nums)
        val subset1: List<Int> = listOf()
        val subset2: List<Int> = listOf(1)
        val subset3: List<Int> = listOf(2)
        val subset4: List<Int> = listOf(1, 2)
        val expected: List<List<Int>> = listOf(subset1, subset2, subset3, subset4)
        assertListEquals(expected, subsets)
    }

    @Test
    fun test3() {
        val nums = intArrayOf(1, 1)
        val subsets: List<List<Int>> = solution.subsetsWithDup(nums)
        val subset1: List<Int> = listOf()
        val subset2: List<Int> = listOf(1)
        val subset3: List<Int> = listOf(1, 1)
        val expected: List<List<Int>> = listOf(subset1, subset2, subset3)
        assertListEquals(expected, subsets)
    }

    @Test
    fun test4() {
        val nums = intArrayOf(1, 2, 3)
        val subsets: List<List<Int>> = solution.subsetsWithDup(nums)
        val subset1: List<Int> = listOf()
        val subset2: List<Int> = listOf(1)
        val subset3: List<Int> = listOf(2)
        val subset4: List<Int> = listOf(3)
        val subset5: List<Int> = listOf(1, 2)
        val subset6: List<Int> = listOf(1, 3)
        val subset7: List<Int> = listOf(2, 3)
        val subset8: List<Int> = listOf(1, 2, 3)
        val expected: List<List<Int>> = listOf(subset1, subset2, subset3, subset4, subset5, subset6, subset7, subset8)
        assertListEquals(expected, subsets)
    }

    @Test
    fun test5() {
        val nums = intArrayOf(1, 2, 2)
        val subsets: List<List<Int>> = solution.subsetsWithDup(nums)
        val subset1: List<Int> = listOf()
        val subset2: List<Int> = listOf(1)
        val subset3: List<Int> = listOf(2)
        val subset4: List<Int> = listOf(1, 2)
        val subset5: List<Int> = listOf(2, 2)
        val subset6: List<Int> = listOf(1, 2, 2)
        val expected: List<List<Int>> = listOf(subset1, subset2, subset3, subset4, subset5, subset6)
        assertListEquals(expected, subsets)
    }

    @Test
    fun test6() {
        val nums = intArrayOf(2, 2, 2)
        val subsets: List<List<Int>> = solution.subsetsWithDup(nums)
        val subset1: List<Int> = listOf()
        val subset2: List<Int> = listOf(2)
        val subset3: List<Int> = listOf(2, 2)
        val subset4: List<Int> = listOf(2, 2, 2)
        val expected: List<List<Int>> = listOf(subset1, subset2, subset3, subset4)
        assertListEquals(expected, subsets)
    }

    @Test
    fun test7() {
        val nums = intArrayOf(4, 4, 4, 1, 4)
        val subsets: List<List<Int>> = solution.subsetsWithDup(nums)
        val expected: MutableList<List<Int>> = mutableListOf()
        expected.add(listOf())
        expected.add(listOf(1))
        expected.add(listOf(4))
        expected.add(listOf(1, 4))
        expected.add(listOf(4, 4))
        expected.add(listOf(1, 4, 4))
        expected.add(listOf(4, 4, 4))
        expected.add(listOf(1, 4, 4, 4))
        expected.add(listOf(4, 4, 4, 4))
        expected.add(listOf(1, 4, 4, 4, 4))
        assertListEquals(expected, subsets)
    }

    private fun assertListEquals(expected: List<List<Int>>, subsets: List<List<Int>>) {
        assertEquals(expected.size, subsets.size)
        for (i in expected.indices) {
            val e = expected[i]
            val s = subsets[i]
            assertArrayEquals(e.toTypedArray(), s.toTypedArray())
        }
    }

}