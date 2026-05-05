package com.linkedlist.singly.dineshds.facebook_coading;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class TwoSumValues {


    public static void main(String[] args) {
        //int[] input = new int[]{11, 2, 0, 10, 7, 6};
        int[] input = new int[]{2, 11, 5, 10, 7, 8};
        int[] result = twoSumI(input, 9);
        System.out.println("result " + result[0] + "  " + result[1]);
    }

    private static int[] twoSumI(int[] input, int target) {
        int[] result = new int[2];
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < input.length; i++) {
            if (!map.containsKey(target - input[i])) {
                map.put(input[i], i);
            } else {
                result[1] = i;
                result[0] = map.get(target - input[i]);
                return result;
            }
        }
        throw new IllegalArgumentException("Not Found");
    }

    private static int[] twoSumII(int[] input, int target) {
        Arrays.sort(input);
        int left = 0;
        int right = input.length - 1;
        int[] result = new int[2];
        while (left < right) {
            int sum = input[left] + input[right];
            if (sum == target) {
                result[0] = input[left];
                result[1] = input[right];
                return result;
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }
        return new int[0];
    }
}
