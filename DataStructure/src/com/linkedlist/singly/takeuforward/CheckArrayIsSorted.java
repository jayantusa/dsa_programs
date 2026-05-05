package com.linkedlist.singly.takeuforward;

public class CheckArrayIsSorted {

    public static void main(String[] args) {

        int[] array = {1, 2, 3, 4, 9, 6, 7};
        System.out.println(isSorted(array));
    }

    public static boolean isSorted(int[] array) {
        int count = 0;
        for (int i = 1; i < array.length; i++) {
            if (array[i] >= array[i - 1]) {

            } else {
                return false;
            }
        }
        return true;
    }
}
