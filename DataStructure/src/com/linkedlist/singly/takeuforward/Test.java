package com.linkedlist.singly.takeuforward;

import java.util.Arrays;

public class Test {
    public static void main(String[] args) {

        int[] array = {3, 2, 1, 5, 2, 6};
        int[] array1 = {1, 2, 4, 7, 7, 5};
        System.out.println(Arrays.toString(findSecondLargestAndSmallestNos(array1)));
    }

    public static int[] findSecondLargestAndSmallestNos(int[] array) {
        return new int[]{secondLargest(array), secondSmallest(array)};
    }

    public static int secondLargest(int[] array) {
        int MAX = Integer.MIN_VALUE;
        int SECOND_MAX = Integer.MIN_VALUE;
        for (int i = 0; i < array.length; i++) {
            if (array[i] > MAX) {
                SECOND_MAX = MAX;
                MAX = array[i];
            } else if (array[i] > SECOND_MAX && array[i] != MAX) {
                SECOND_MAX = array[i];
            }
        }
        return SECOND_MAX;
    }

    public static int secondSmallest(int[] array) {
        int MIN = Integer.MAX_VALUE;
        int SECOND_MIN = Integer.MAX_VALUE;
        for (int i = 0; i < array.length; i++) {
            if (array[i] < MIN) {
                SECOND_MIN = MIN;
                MIN = array[i];
            } else if (array[i] < SECOND_MIN && array[i] != MIN) {
                SECOND_MIN = array[i];
            }
        }
        return SECOND_MIN;
    }

    public static int secondLargestBruteForce(int[] arr) {
        Arrays.sort(arr);
        int n = arr.length;
        int largest = Integer.MIN_VALUE;
        int secondLarge = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            if (arr[i] > largest) {
                largest = arr[i];
            }
        }

        for (int i = 0; i < n; i++) {
            if (arr[i] > secondLarge && arr[i] != largest) {
                secondLarge = arr[i];
            }
        }
        return secondLarge;
    }

    public static int largestElement(int[] arr) {

        int largest = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (largest < arr[i]) {
                largest = arr[i];
            }
        }
        return largest;
    }
}
