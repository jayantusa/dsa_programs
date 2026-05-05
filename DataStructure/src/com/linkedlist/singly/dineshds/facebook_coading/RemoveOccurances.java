package com.linkedlist.singly.dineshds.facebook_coading;

public class RemoveOccurances {

    public static void main(String[] args) {
        int[] numbers = {0, 1, 3, 0, 4, 0, 4, 2};
        System.out.println(removeElement(numbers, 2));
    }

    public static int removeElement(int[] numbers, int val) {
        int i = 0;
        for (int j = 0; j < numbers.length; j++) {
            if (numbers[j] != val) {
                numbers[i] = numbers[j];
                i++;
            }
        }
        return val;
    }
}
