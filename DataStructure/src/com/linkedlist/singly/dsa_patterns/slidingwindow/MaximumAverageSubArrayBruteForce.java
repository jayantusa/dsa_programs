package com.linkedlist.singly.dsa_patterns.slidingwindow;

public class MaximumAverageSubArrayBruteForce {

    public static void main(String[] args) {
        int[] nums = {1, 12, -5, -6, 50, 3};
        System.out.println(findMaxAverage(nums, 4));
    }

    public static double findMaxAverage(int[] nums, int k) {
        int n = nums.length;
        int maxSum = Integer.MIN_VALUE;

        for (int i = 0; i < n-k; i++) {
            int sum = 0;
            for (int j = i; j < i + k; j++) {
                sum = sum + nums[j];
            }
            maxSum = Math.max(maxSum, sum);
        }
        return (double) maxSum / k;
    }
}
