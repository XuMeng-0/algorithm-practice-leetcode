package com.github.xumeng.kotlin.problems.medium.problem0096

class Solution0096 {

    fun numTrees(n: Int): Int {
        if (n <= 2) {
            return n
        }
        var count = 0
        for (i in 1..n / 2) {
            count += countDistinctTrees(n, i) * 2
        }
        if (n % 2 != 0) {
            count += countDistinctTrees(n, (n + 1) / 2)
        }
        return count
    }

    private fun countDistinctTrees(n: Int, root: Int): Int {
        if (n == 1) {
            return 1
        }
        if (root == 1) {
            return numTrees(n - 1)
        }
        return numTrees(root - 1) * numTrees(n - root)
    }

}