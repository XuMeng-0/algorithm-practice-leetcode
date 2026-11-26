package com.github.xumeng.java.problems.medium.problem0081;

public class Solution0081 {

    public boolean search(int[] nums, int target) {
        if (nums.length == 1) {
            return nums[0] == target;
        }
        int originalEnd = findEndAtOriginalArray(nums);
        boolean existent = searchOrderedArray(nums, 0, originalEnd, target);
        if (existent) {
            return true;
        }
        return searchOrderedArray(nums, originalEnd + 1, nums.length - 1, target);
    }

    private int findEndAtOriginalArray(int[] nums) {
        for (int i = 1; i < nums.length; i++) {
            if (nums[i - 1] > nums[i]) {
                return i - 1;
            }
        }
        return 0;
    }

    private boolean searchOrderedArray(int[] nums, int start, int end, int target) {
        if (target > nums[end]) {
            return false;
        }
        for (int i = start; i <= end; i++) {
            if (target == nums[i]) {
                return true;
            }
            if (target < nums[i]) {
                return false;
            }
        }
        return false;
    }

}
