package com.linkedlist.singly.takeuforward;

import java.util.Arrays;

public class RotateArrayLeftByOnePlace {
    public static void main(String[] args) {
        int[] array = {1, 2, 3, 4, 5};
        System.out.println(Arrays.toString(rotateArray(array)));
    }

    public static int[] rotateArray(int[] array) {
        int temp = array[0];
        int n = array.length;
        for (int i = 1; i < n; i++) {
            array[i - 1] = array[i];
        }
        array[n - 1] = temp;
        return array;
    }
}
