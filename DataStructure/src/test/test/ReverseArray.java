package test.test;

import java.util.Arrays;

public class ReverseArray {
    public static void main(String[] args) {

        int[] array = {5, 4, 3, 2, 1};
        System.out.println(Arrays.toString(reverse(array, 0, array.length - 1)));
    }

    public static int[] reverse(int[] array, int start, int end) {
        while (start < end) {
            int temp = array[start];
            array[start] = array[end];
            array[end] = temp;
            start++;
            end--;
        }
        return array;
    }
}
