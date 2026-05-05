package com.linkedlist.singly.dineshds.facebook_coading;

public class MaximumSum {
    public static void main(String[] args) {
        int[] array = {2, 7, 3, 5, 8, 1};
        System.out.println(maxSum(array, 3));
    }

    public static int maxSum(int[] array, int k) {
        int maximumSum = 0;
        int windowSum = 0;
        int start = 0;
        for (int end = 0; end < array.length; end++) {
            windowSum = windowSum + array[end];
            if (end >= k - 1) {
                maximumSum = Math.max(maximumSum, windowSum);
                windowSum = windowSum - array[start];
                start++;
            }
        }
        return maximumSum;
    }
}