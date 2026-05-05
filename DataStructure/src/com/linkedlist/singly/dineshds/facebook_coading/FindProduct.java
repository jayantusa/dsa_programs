package com.linkedlist.singly.dineshds.facebook_coading;

import java.util.Arrays;

public class FindProduct {
    public static void main(String[] args) {
        int[] array = {1, 2, 3, 4};
        System.out.println(Arrays.toString(find(array)));
    }

    public static int[] find(int[] array) {
        int temp = 1;
        int[] result = new int[array.length];
        for (int i = 0; i < array.length; i++) {
            result[i] = temp;
            temp = temp * array[i];
        }
        temp = 1;
        for (int i = array.length - 1; i >= 0; i--) {
            result[i] = result[i] * temp;
            temp = temp * array[i];
        }
        return result;
    }
}
