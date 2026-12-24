package com.github.xumeng.java.problems.medium.problem0096;

public class Solution0096 {

    public int numTrees(int n) {
        if (n <= 2) {
            return n;
        }
        int count = 0;
        for (int i = 1; i <= n / 2; i++) {
            count += countDistinctTrees(n, i) * 2;
        }
        if (n % 2 != 0) {
            count += countDistinctTrees(n, (n + 1) / 2);
        }
        return count;
    }

    private int countDistinctTrees(int n, int root) {
        if (n == 1) {
            return 1;
        }
        if (root == 1) {
            return numTrees(n - 1);
        }
        return numTrees(root - 1) * numTrees(n - root);
    }

}
