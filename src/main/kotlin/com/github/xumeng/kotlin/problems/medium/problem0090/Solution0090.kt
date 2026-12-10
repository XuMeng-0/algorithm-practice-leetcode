package com.github.xumeng.kotlin.problems.medium.problem0090

class Solution0090 {

    fun subsetsWithDup(nums: IntArray): List<List<Int>> {
        nums.sort()
        val subsets: MutableList<List<Int>> = mutableListOf()
        subsets.add(listOf())
        for (i in 1..nums.size) {
            subsets.addAll(combine(nums, i))
        }
        return subsets
    }

    private fun combine(nums: IntArray, k: Int): List<List<Int>> {
        val combinations: MutableList<List<Int>> = mutableListOf()
        val n = nums.size
        if (n == k) {
            val combination: MutableList<Int> = mutableListOf()
            for (num: Int in nums) {
                combination.add(num)
            }
            combinations.add(combination)
            return combinations
        }
        if (k == 1) {
            for (num: Int in nums) {
                val combination: MutableList<Int> = mutableListOf()
                combination.add(num)
                if (absent(combinations, combination)) {
                    combinations.add(combination)
                }
            }
            return combinations
        }
        val numsWithoutLast: IntArray = nums.copyOfRange(0, n - 1)
        val part1: List<List<Int>> = combine(numsWithoutLast, k)
        for (combination: List<Int> in part1) {
            if (absent(combinations, combination)) {
                combinations.add(combination)
            }
        }
        val part2: List<List<Int>> = combine(numsWithoutLast, k - 1)
        for (combination: List<Int> in part2) {
            val mutableCombination = combination.toMutableList()
            mutableCombination.add(nums[n - 1])
            if (absent(combinations, mutableCombination)) {
                combinations.add(mutableCombination)
            }
        }
        return combinations
    }

    private fun absent(combinations: List<List<Int>>, target: List<Int>): Boolean {
        for (combination: List<Int> in combinations) {
            if (combination == target) {
                return false
            }
        }
        return true
    }

}