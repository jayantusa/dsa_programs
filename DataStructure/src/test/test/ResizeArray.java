package test.test;

import java.util.Arrays;

public class ResizeArray {
    public static void main(String[] args) {
        int[] original = {5, 3, 2, 7, 8};
        System.out.println(Arrays.toString(original));
        System.out.println("\n\n");
        System.out.println(Arrays.toString(resize(original,7)));
    }

    public static int[] resize(int[] array, int capacity) {
        int[] temp = new int[capacity];
        for (int i = 0; i < array.length; i++) {
            temp[i] = array[i];
        }
        array = temp;
        return array;
    }
}
