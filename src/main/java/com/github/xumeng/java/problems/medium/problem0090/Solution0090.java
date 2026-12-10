package com.github.xumeng.java.problems.medium.problem0090;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Solution0090 {

    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> subsets = new ArrayList<>();
        int n = nums.length;
        subsets.add(List.of());
        for (int i = 1; i <= n; i++) {
            subsets.addAll(combine(nums, i));
        }
        return subsets;
    }

    private List<List<Integer>> combine(int[] nums, int k) {
        List<List<Integer>> combinations = new ArrayList<>();
        int n = nums.length;
        if (n == k) {
            List<Integer> combination = new ArrayList<>();
            for (int num : nums) {
                combination.add(num);
            }
            combinations.add(combination);
            return combinations;
        }
        if (k == 1) {
            for (int num : nums) {
                List<Integer> combination = new ArrayList<>();
                combination.add(num);
                if (absent(combinations, combination)) {
                    combinations.add(combination);
                }
            }
            return combinations;
        }
        int[] numsWithoutLast = Arrays.copyOfRange(nums, 0, n - 1);
        List<List<Integer>> part1 = combine(numsWithoutLast, k);
        for (List<Integer> combination : part1) {
            if (absent(combinations, combination)) {
                combinations.add(combination);
            }
        }
        List<List<Integer>> part2 = combine(numsWithoutLast, k - 1);
        for (List<Integer> combination : part2) {
            combination.add(nums[n - 1]);
            if (absent(combinations, combination)) {
                combinations.add(combination);
            }
        }
        return combinations;
    }

    private boolean absent(List<List<Integer>> combinations, List<Integer> target) {
        for (List<Integer> combination : combinations) {
            if (combination.equals(target)) {
                return false;
            }
        }
        return true;
    }

}
