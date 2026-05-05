package test.test;

import java.util.Arrays;

public class MoveZeroEndOfArray {

    public static void main(String[] args) {
        int[] array = {0, 1, 0, 2, 0, 3, 4};
        System.out.println(Arrays.toString(moveZeroRightSide(array)));
    }

    public static int[] moveZero1(int[] array) {
        int j = 0;
        for (int i = 0; i < array.length; i++) {
            if (array[i] != 0 && array[j] == 0) {
                int temp = array[i];
                array[i] = array[j];
                array[j] = temp;
            }
            if (array[j] != 0) {
                j++;
            }
        }
        return array;
    }

    public static int[] moveZero(int[] array) {
        int[] result = new int[array.length];
        int frontIndex = 0;
        int rearIndex = array.length - 1;
        for (int i = 0; i < array.length; i++) {
            if (array[i] != 0) {
                result[frontIndex] = array[i];
                frontIndex++;
            } else {

                result[rearIndex] = array[i];
                rearIndex--;
            }
        }
        return result;
    }

    public static int[] moveZeroRightSide(int[] array) {
        int j = 0;
        for (int i = 0; i < array.length; i++) {
            if (array[i] != 0 && array[j] == 0) {
                int temp = array[i];
                array[i] = array[j];
                array[j] = temp;
            }
            if (array[j] != 0) {
                j++;
            }
        }
        return array;
    }
}

