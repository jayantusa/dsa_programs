package com.linkedlist.singly.cleancode.twosum;

import java.util.Arrays;

public class TwoSum2 {
    public static void main(String[] args) {
        int[] array = {1, 2, 3, 4, 5, 6 ,7, 8};
        TwoSum2 sum2 = new TwoSum2();
        System.out.println(Arrays.toString(sum2.twoSum(array, 6)));
    }

    public int[] twoSum(int[] numbers, int target) {
        for (int i = 0; i < numbers.length; i++) {
            int j = bsearch(numbers, target - numbers[i], i + 1);
            if (j != -1) {
                return new int[]{i + 1, j + 1};
            }
        }
        throw new IllegalArgumentException("No Two Sum");
    }

    private int bsearch(int[] A, int key, int start) {
        int L = start, R = A.length - 1;
        while (L < R) {
            int M = (L + R) / 2;
            if (A[M] < key) {
                L = M + 1;
            } else {
                R = M;
            }
        }
        return L == R && A[L] == key ? L : -1;
    }
}
