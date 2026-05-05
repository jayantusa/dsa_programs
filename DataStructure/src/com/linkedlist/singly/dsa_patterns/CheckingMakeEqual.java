package com.linkedlist.singly.dsa_patterns;

public class CheckingMakeEqual {

    public static boolean canMakeEqual(int[] array) {
        for (int i = 1; i < array.length; i++) {
            if (array[i] != array[0]) {
                return false;
            }
        }
        return true;
    }

    public static int[] buildPrefixSum(int[] arr) {
        int[] prefix = new int[arr.length];
        prefix[0] = arr[0];

        for (int i = 1; i < arr.length; i++) {
            prefix[i] = prefix[i - 1] + arr[i];
        }
        return prefix;
    }

    public static boolean canMakeEqual1(int[] array) {
        int[] prefix = buildPrefixSum(array);
        for (int i = 1; i < array.length; i++) {
            if (prefix[i] - prefix[i - 1] != array[0]) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {

        int[] arr1 = {3, 3, 3, 3, 3};
        System.out.println(canMakeEqual1(arr1));  // Output: true

        //int[] arr2 = {3, 3, 4, 3, 3};
        //System.out.println(canMakeEqual1(arr2));  // Output: false

    }
}
