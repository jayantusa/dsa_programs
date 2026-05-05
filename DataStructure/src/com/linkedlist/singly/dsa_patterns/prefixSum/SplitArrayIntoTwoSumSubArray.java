package com.linkedlist.singly.dsa_patterns.prefixSum;

public class SplitArrayIntoTwoSumSubArray {
    public static void main(String[] args) {
        int arr[] = {1, 2, 3, 4, 5, 5};
        System.out.println(split(arr));
    }


    public static boolean split(int[] array) {
        for (int i = 0; i < array.length; i++) {

            int leftSum = 0;
            int rightSum = 0;

            for (int j = 0; j <= i; j++) {
                leftSum = leftSum + array[j];
            }
            for (int j = i + 1; j < array.length; j++) {
                rightSum = rightSum + array[j];
            }

            if (leftSum == rightSum) {
                return true;
            }
        }
        return false;
    }
}
