package com.linkedlist.singly.dsa_patterns.prefixSum;

public class Equilibrium {

    public static void main(String[] args) {
        int[] arr = {-7, 1, 5, 2, -4, 3, 0};
        //int[] arr = {1, 1, 1, 1};
        System.out.println(findEquilibriumPrefixSum(arr));
    }

    public static int findEquilibriumPrefixSum1(int[] array) {
        int n = array.length;
        int[] pref = new int[n];
        int[] suff = new int[n];

        pref[0] = array[0];
        suff[n - 1] = array[n - 1];

        for (int i = 0; i < n; i++) {
            pref[i] = pref[i - 1] + array[i];
        }

        for (int i = n; i >= 0; i--) {
            suff[i] = suff[i + 1] + array[i];
        }

        for (int i = 0; i < n; i++) {
            if (pref[i] == suff[i]) {
                return i;
            }
        }
        return -1;
    }


    public static int findEquilibriumPrefixSum(int[] array) {
        int n = array.length;
        int[] pref = new int[n];
        int[] suff = new int[n];

        //initialized end of the prefix
        pref[0] = array[0];
        suff[n - 1] = array[n - 1];

        //calculate prefix Sum of for all indices
        for (int i = 1; i < n; i++) {
            pref[i] = pref[i - 1] + array[i];
        }

        //calculate suff sum for all indices
        for (int i = n - 2; i >= 0; i--) {
            suff[i] = suff[i + 1] + array[i];
        }

        //checking prefix==suffix
        for (int i = 0; i < n; i++) {
            if (pref[i] == suff[i]) {
                return i;
            }
        }
        return -1;
    }


    //nested loop
    public static int findEquilibrium(int[] array) {
        //Check for indexes one by one until an equilibrium index is found.
        for (int i = 0; i < array.length; ++i) {
            //get left sum
            int leftSum = 0;
            for (int j = 0; j < i; j++) {
                leftSum = leftSum + array[j];
            }

            //get right sum
            int rightSum = 0;
            for (int j = i + 1; j < array.length; j++) {
                rightSum = rightSum + array[j];
            }
            //check condition
            if (leftSum == rightSum) {
                return i;
            }
        }
        return -1;
    }
}
