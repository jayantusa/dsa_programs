package com.linkedlist.singly.cleancode.twosum;

import java.util.Arrays;

public class TwoSumEx {
    public static void main(String[] args) {
        int[] array = {1, 2, 3, 4, 5, 6, 7, 8, 9};
        TwoSumEx twoSumEx = new TwoSumEx();
        System.out.println(Arrays.toString(twoSumEx.twoSum(array, 6)));
    }

    public int[] twoSum(int[] numbers, int target) {
        int i = 0;
        int j = numbers.length - 1;
        while (i < j) {
            int sum = numbers[i] + numbers[j];
            if (sum < target) {
                i++;
            } else if (sum > target) {
                j--;
            } else {
                return new int[]{i + 1, j + 1};
            }
        }
        throw new IllegalArgumentException("No Two Sum Solution");
    }
}
