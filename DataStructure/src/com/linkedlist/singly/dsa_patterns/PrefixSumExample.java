package com.linkedlist.singly.dsa_patterns;

public class PrefixSumExample {

    public static void main(String[] args) {
        int[] arr = {2, 4, 6, 8, 10};
        //System.out.println(Arrays.toString(buildPrefixSum(arr)));
        int[] prefix = buildPrefixSum(arr);
        System.out.println(rangeSum(prefix, 0, 4));

    }

    //prefix sun array
    public static int[] buildPrefixSum(int[] arr) {
        int[] prefix = new int[arr.length];
        prefix[0] = arr[0];

        for (int i = 1; i < arr.length; i++) {
            prefix[i] = prefix[i - 1] + arr[i];
        }
        return prefix;
    }

    //Range Sum Query
    public static int rangeSum(int[] prefix, int L, int R) {
        if (L == 0) {
            return prefix[R];
        }
        return prefix[R] - prefix[L - 1];
    }



}
