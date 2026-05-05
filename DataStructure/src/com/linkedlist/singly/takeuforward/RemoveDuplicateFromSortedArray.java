package com.linkedlist.singly.takeuforward;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class RemoveDuplicateFromSortedArray {
    public static void main(String[] args) {
        int[] array = {1, 1, 2, 2, 2, 3, 3};
        System.out.println(Arrays.toString(removeDuplicate1(array)));
    }

    public static int[] removeDuplicate1(int[] array) {
        int i = 0;
        for (int j = 1; j < array.length; j++) {
            if (array[i] != array[j]) {
                array[i + 1] = array[j];
                i++;
            }
        }
        return Arrays.copyOfRange(array,0,i);
    }

    public static int[] removeDuplicate(int[] array) {
        int[] arr = new int[array.length];
        int index = 0;
        arr[index++] = array[0];

        for (int j = 1; j < array.length; j++) {
            if (array[j] != array[j - 1]) {
                arr[index++] = array[j];
            }
        }
        return Arrays.copyOfRange(arr, 0, index);
    }

    public static Set removeDuplicateBruteForce(int[] array) {
        //Time Complexity N log N + N
        //Space Complexity O(N)
        Set<Integer> set = new HashSet<>();
        for (int i : array) {
            set.add(i);
        }
        return set;
    }
}
