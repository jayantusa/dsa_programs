package test.test;

public class FindSecondMaxValueFromArray {
    public static void main(String[] args) {
        int[] array = {5, 3, 8, 9, 1, 2, 3};
        System.out.println(secondMax(array));
    }


    public static int secondMax(int[] array) {
        int SECOND_MAX = Integer.MIN_VALUE;
        int MAX = Integer.MIN_VALUE;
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
}
