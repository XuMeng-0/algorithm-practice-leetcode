package com.github.xumeng.kotlin.problems.medium.problem0081

class Solution0081 {

    fun search(nums: IntArray, target: Int): Boolean {
        if (nums.size == 1) {
            return nums[0] == target
        }
        val originalEnd: Int = findEndAtOriginalArray(nums)
        val existent: Boolean = searchOrderedArray(nums, 0, originalEnd, target)
        if (existent) {
            return true
        }
        return searchOrderedArray(nums, originalEnd + 1, nums.size - 1, target)
    }

    private fun findEndAtOriginalArray(nums: IntArray): Int {
        for (i in 1..<nums.size) {
            if (nums[i - 1] > nums[i]) {
                return i - 1
            }
        }
        return 0
    }

    private fun searchOrderedArray(nums: IntArray, start: Int, end: Int, target: Int): Boolean {
        if (target > nums[end]) {
            return false
        }
        for (i in start..end) {
            if (target == nums[i]) {
                return true
            }
            if (target < nums[i]) {
                return false
            }
        }
        return false
    }

}